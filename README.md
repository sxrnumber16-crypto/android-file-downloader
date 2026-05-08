# Android File Downloader

A powerful Android application for downloading files from any URL to your device. Download images, videos, documents, and more with ease.

## Features

✅ Download files from any URL  
✅ Multiple file format support (images, videos, documents, audio, etc.)  
✅ Download progress tracking with percentage  
✅ Resume interrupted downloads  
✅ Notification system for download status  
✅ File manager integration  
✅ Download history  
✅ Dark and Light theme support  
✅ Pause/Resume downloads  
✅ Cancel downloads  

## Requirements

- Android SDK 24 (Android 7.0) or higher
- Minimum API Level: 24
- Target API Level: 35
- Java 11 or higher
- Gradle 8.0+

## Installation

### Prerequisites

1. Install Android Studio: https://developer.android.com/studio
2. Install Java Development Kit (JDK) 11+
3. Clone this repository

### Build & Run

```bash
# Clone the repository
git clone https://github.com/sxrnumber16-crypto/android-file-downloader.git
cd android-file-downloader

# Build the project
./gradlew build

# Run on emulator or connected device
./gradlew installDebug
```

## Project Structure

```
android-file-downloader/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/downloader/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── DownloadActivity.kt
│   │   │   │   ├── HistoryActivity.kt
│   │   │   │   ├── models/
│   │   │   │   ├── services/
│   │   │   │   ├── adapters/
│   │   │   │   ├── utils/
│   │   │   │   └── database/
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── drawable/
│   │   │   │   ├── values/
│   │   │   │   └── menu/
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── .gitignore
```

## Permissions Required

- `android.permission.INTERNET` - Download files from the internet
- `android.permission.WRITE_EXTERNAL_STORAGE` - Save files to device storage
- `android.permission.READ_EXTERNAL_STORAGE` - Access downloaded files
- `android.permission.POST_NOTIFICATIONS` - Send download notifications

## Usage

1. Open the app
2. Tap the "+" button or paste URL in the input field
3. Enter the file URL you want to download
4. Choose the save location
5. Tap "Download"
6. Monitor download progress
7. Access your files from the history or file manager

## Architecture

This app follows the MVVM (Model-View-ViewModel) architecture pattern:

- **Model**: Data classes and database entities
- **View**: Activities and Fragments
- **ViewModel**: Business logic and state management
- **Repository**: Data access layer

## Technologies Used

- **Language**: Kotlin
- **Architecture**: MVVM with LiveData
- **Database**: Room Database
- **Networking**: Retrofit + OkHttp
- **UI**: Material Design 3
- **Coroutines**: For asynchronous operations
- **Dependency Injection**: Hilt

## License

MIT License - see LICENSE file for details

## Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## Support

If you encounter any issues, please open an issue on GitHub or contact the maintainer.

## Author

sxrnumber16-crypto
