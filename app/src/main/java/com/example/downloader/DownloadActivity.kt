package com.example.downloader

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.downloader.databinding.ActivityDownloadBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream

@AndroidEntryPoint
class DownloadActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDownloadBinding
    private var isDownloading = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDownloadBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val url = intent.getStringExtra("url") ?: ""
        setupUI(url)
    }

    private fun setupUI(url: String) {
        binding.tvUrl.text = url

        binding.btnStartDownload.setOnClickListener {
            if (!isDownloading) {
                downloadFile(url)
            }
        }

        binding.btnCancel.setOnClickListener {
            isDownloading = false
            binding.progressBar.progress = 0
            binding.tvProgress.text = "0%"
            Toast.makeText(this, R.string.download_cancelled, Toast.LENGTH_SHORT).show()
        }
    }

    private fun downloadFile(url: String) {
        isDownloading = true
        binding.btnStartDownload.isEnabled = false

        GlobalScope.launch(Dispatchers.Main) {
            try {
                val client = OkHttpClient()
                val request = Request.Builder().url(url).build()
                val response = client.newCall(request).execute()

                if (!response.isSuccessful) {
                    throw Exception("HTTP error code: ${response.code}")
                }

                val contentLength = response.body?.contentLength() ?: -1L
                val inputStream = response.body?.byteStream() ?: throw Exception("Empty response")

                val fileName = url.substring(url.lastIndexOf('/') + 1)
                    .takeIf { it.isNotEmpty() } ?: "download_${System.currentTimeMillis()}"
                val file = File(
                    getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS),
                    fileName
                )

                val outputStream = FileOutputStream(file)
                val buffer = ByteArray(8192)
                var bytesRead: Int
                var totalBytesRead = 0L

                while (inputStream.read(buffer).also { bytesRead = it } != -1) {
                    if (!isDownloading) break
                    outputStream.write(buffer, 0, bytesRead)
                    totalBytesRead += bytesRead

                    if (contentLength > 0) {
                        val progress = (totalBytesRead * 100 / contentLength).toInt()
                        binding.progressBar.progress = progress
                        binding.tvProgress.text = "$progress%"
                    }
                }

                outputStream.close()
                inputStream.close()

                if (isDownloading) {
                    binding.progressBar.progress = 100
                    binding.tvProgress.text = "100%"
                    binding.tvStatus.text = getString(R.string.download_complete)
                    Toast.makeText(this@DownloadActivity, R.string.download_complete, Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                binding.tvStatus.text = getString(R.string.download_failed)
                Toast.makeText(
                    this@DownloadActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                isDownloading = false
                binding.btnStartDownload.isEnabled = true
            }
        }
    }
}
