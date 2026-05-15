# Grama-Waste Tracker - Smart Waste Collection Tracking

A modern Android application that enables real-time garbage collection tractor tracking, waste blackspot reporting, and educational waste segregation guidance for villages and communities.

## 🎯 Features

### Core Functionality

- **Live Tractor Tracking** - Real-time GPS tracking of garbage collection tractors on Google Maps
- **Blackspot Reporting** - Users can report garbage accumulation spots with photos and location
- **Admin Dashboard** - Centralized view of all reports with map visualization
- **Waste Segregation Guide** - Educational content about dry and wet waste with Kannada support
- **AI Waste Classification** - Uses Google Gemini API to classify waste types from photos
- **User Authentication** - Secure Firebase email/password authentication
- **Push Notifications** - Firebase Cloud Messaging for nearby tractor alerts

### Technology Stack

- **Language**: Kotlin
- **UI Framework**: Material Design 3, XML Layouts
- **Backend**: Firebase (Realtime Database, Storage, Authentication)
- **Maps**: Google Maps SDK
- **Image Loading**: Glide
- **Async**: Kotlin Coroutines
- **AI**: Google Gemini API
- **Build System**: Gradle

## 📱 Project Structure

```
app/
├── src/main/
│   ├── java/com/grama/waste/
│   │   ├── activities/          # 8 Android Activities
│   │   ├── adapters/            # RecyclerView & ViewPager Adapters
│   │   ├── models/              # Data classes (User, Tractor, Report, etc)
│   │   ├── firebase/            # Firebase integration & repositories
│   │   ├── utils/               # Utilities (Location, Notifications, Permissions)
│   │   ├── services/            # Background services & FCM handler
│   │   └── MyApplication.kt     # App initialization
│   ├── res/
│   │   ├── layout/              # XML layouts for all screens
│   │   ├── drawable/            # Vector drawables & icons
│   │   └── values/              # Strings, colors, themes
│   └── AndroidManifest.xml      # App permissions & activities
├── build.gradle                 # Dependencies & build config
└── proguard-rules.pro           # ProGuard rules
```

## 🏗️ Architecture

### Clean Separation of Concerns

- **Activities**: UI layer handling user interactions
- **Repositories**: Data layer managing Firebase operations
- **Models**: Domain layer with data structures
- **Utils**: Reusable utility classes

### Key Classes

#### Activities (8 Total)

1. **SplashActivity** - Splash screen with auto-navigation
2. **LoginActivity** - Firebase authentication
3. **MainActivity** - Main hub with 5 feature cards
4. **TractorTrackingActivity** - Real-time map with tractor location
5. **BlackspotReportActivity** - Photo + location + form submission
6. **AdminDashboardActivity** - Map + list view of all reports
7. **WasteGuideActivity** - Tabbed dry/wet waste education
8. **AIClassificationActivity** - AI-powered waste type detection

#### Firebase Integration

- **FirebaseManager**: Centralized Firebase initialization
- **TractorRepository**: Real-time tractor location streaming
- **BlackspotRepository**: CRUD operations for reports
- **StorageManager**: Image upload/download handling

#### Utilities

- **LocationUtils**: Distance calculation, coordinate formatting
- **NotificationManager**: Local & FCM notification handling
- **PermissionHelper**: Runtime permission checks
- **ImageUtils**: Glide-based image loading

## 📋 Setup Instructions

### Prerequisites

- Android Studio Flamingo or later
- Gradle 8.0+
- Android SDK 34
- Java 8+

### Step 1: Clone & Open Project

```bash
git clone https://github.com/yourusername/grama-waste-tracker.git
cd grama-waste-tracker
```

### Step 2: Configure Android SDK

1. Open Android Studio
2. Go to **File → Project Structure → SDK Location**
3. Update SDK path if needed
4. Click **OK** to sync

### Step 3: Firebase Setup (REQUIRED)

Follow the detailed guide in `FIREBASE_SETUP.md`:

- Create Firebase Project
- Add Android app to Firebase Console
- Download `google-services.json`
- Place in `app/` directory

### Step 4: Google Maps Setup (REQUIRED)

Follow the detailed guide in `MAPS_SETUP.md`:

- Get Google Maps API key
- Add to `local.properties`

### Step 5: Gemini API Setup (OPTIONAL)

For AI waste classification:

1. Visit https://ai.google.dev/
2. Create API key
3. Add to `local.properties`

### Step 6: Build & Run

```bash
# Sync Gradle
./gradlew sync

# Build APK
./gradlew assembleDebug

# Run on emulator/device
./gradlew installDebug
```

## 🔑 Configuration

### local.properties (DO NOT COMMIT)

```properties
# Copy from local.properties.template
sdk.dir=/path/to/android/sdk
GEMINI_API_KEY=your_key_here
```

### Firebase Realtime Database Schema

```
realtime-database/
├── tractors/
│   └── tractor_1/
│       ├── latitude: Double
│       ├── longitude: Double
│       ├── heading: Float
│       ├── speed: Float
│       ├── status: String (active/inactive)
│       └── timestamp: Long
├── blackspots/
│   └── {reportId}/
│       ├── userId: String
│       ├── latitude: Double
│       ├── longitude: Double
│       ├── description: String
│       ├── photoUrl: String
│       ├── severity: String (low/medium/high)
│       ├── status: String (open/assigned/resolved)
│       └── timestamp: Long
└── users/
    └── {userId}/
        ├── name: String
        ├── email: String
        ├── isAdmin: Boolean
        └── notificationsEnabled: Boolean
```

## 🚀 Running the App

### First Time

1. App launches with **SplashActivity**
2. Redirects to **LoginActivity** (no existing login)
3. Create account or login with Firebase credentials
4. Access **MainActivity** with 5 feature cards

### Live Tracking

- Real-time updates from Firebase
- Default location: Bangalore, India
- Simulated tractor movement in demo mode

### Reporting Blackspot

- Select photo from gallery
- Auto-fetches GPS location
- Submit with severity level
- Updates visible on Admin Dashboard

### Waste Education

- Swipe between Dry/Wet tabs
- Items shown with Kannada labels
- Disposal tips and recyclability info

### Admin Dashboard

- View all blackspot reports
- Map with markers for each report
- Status: open/assigned/resolved

## 🧪 Testing

### Manual Testing

```bash
# Build debug APK
./gradlew assembleDebug

# Run on device
./gradlew installDebugAndroidTest

# Run UI tests
./gradlew connectedAndroidTest
```

### Demo Data

Tractor location updates simulated from Firebase:

- Default: Bangalore Central (13.0827, 80.2707)
- Updates every 10 seconds
- Uses mock coordinates for demo

## 📦 Dependencies

| Library                 | Purpose           |
| ----------------------- | ----------------- |
| Firebase BOM 32.7.1     | Backend services  |
| Google Maps SDK 18.2    | Map display       |
| Material Design 3       | UI components     |
| Glide 4.16.0            | Image loading     |
| Kotlin Coroutines 1.7.3 | Async operations  |
| Gemini API 0.1.2        | AI classification |
| WorkManager 2.8.1       | Background tasks  |

## ⚙️ Permissions

### Required

- `INTERNET` - Firebase & Maps
- `ACCESS_FINE_LOCATION` - GPS tracking
- `CAMERA` - Photo capture for reports
- `READ_EXTERNAL_STORAGE` - Image selection
- `POST_NOTIFICATIONS` - Push notifications

### Permission Handling

Uses Android runtime permissions (API 23+) with `PermissionHelper` utility.

## 🔐 Security Notes

- API keys in `local.properties` (git-ignored)
- Firebase rules protect unauthorized access
- Images stored in Firebase Storage
- No hardcoded credentials in source

## 📚 File Count & Structure

- **8 Activities** - Full feature set
- **2 Adapters** - RecyclerView & ViewPager
- **4 Models** - Clean data structures
- **4 Firebase Classes** - Repositories & managers
- **5 Utilities** - Reusable components
- **2 Services** - Location tracking & FCM
- **10+ XML Layouts** - Modern Material Design
- **5 Resource Files** - Strings, colors, themes

**Total: 40+ Kotlin & XML files (college-level project volume)**

## 🎨 UI/UX

- Material Design 3 compliant
- Green color scheme (eco-friendly)
- Clean, intuitive navigation
- Responsive layouts
- Accessible components

## 🚧 Future Enhancements

1. **Real-time Route Optimization** - Better tractor routing
2. **Community Challenges** - Gamification for waste segregation
3. **Analytics Dashboard** - Collection statistics
4. **Offline Support** - Local caching with Room DB
5. **Multi-language Support** - Beyond Kannada
6. **IoT Integration** - Smart bins with sensors
7. **Advanced AI** - Computer vision for waste sorting
8. **Social Sharing** - Share achievements

## 📝 License

College Project - Open for educational use

## 👥 Contributors

- Grama-Waste Team
- Built with Kotlin & Firebase

## 📞 Support

- Check Firebase console for database/auth issues
- Verify API keys in local.properties
- Enable Debug Logging in Logcat
- See FIREBASE_SETUP.md for detailed troubleshooting

---

**Ready to Deploy**: This project is structured for easy GitHub evaluation and can be deployed to Play Store with minimal changes.
