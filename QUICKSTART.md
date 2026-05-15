# Quick Start Guide

**⏱️ 5-minute setup to get Grama-Waste Tracker running**

## What You Need

- Android Studio (latest version)
- Android SDK 34+
- Java 8+
- Firebase account (free)
- Google Cloud account (free tier)

## 1️⃣ Clone & Open (1 min)

```bash
# Clone the project
git clone https://github.com/yourusername/grama-waste-tracker.git

# Open in Android Studio
# File → Open → Select cloned folder
```

## 2️⃣ Firebase Setup (2 min)

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. **Create Project** → Name: `Grama-Waste-Tracker`
3. Add Android app → Package: `com.grama.waste`
4. **Download** `google-services.json`
5. **Copy** to `app/` folder
6. Go to **Realtime Database** → **Create** → **Test Mode** → **Enable**

**Done!** Firebase is ready.

## 3️⃣ Google Maps Setup (1 min)

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create new project
3. **APIs & Services → Library** → Search `Maps SDK for Android`
4. Click **Enable**
5. Go to **Credentials** → **Create API Key**
6. Add to `AndroidManifest.xml`:

```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_API_KEY_HERE" />
```

**Done!** Maps API configured.

## 4️⃣ Build & Run (1 min)

```bash
# Sync Gradle
./gradlew sync

# Build debug APK
./gradlew assembleDebug

# Run on emulator/device
./gradlew installDebug
```

**Or in Android Studio:**

- Click ▶️ **Run** button
- Select emulator or connected device
- App launches!

## 5️⃣ First Login (Sign-up)

App opens with **Login Screen**

1. Click **Create Account**
2. Enter email: `test@example.com`
3. Enter password: `Test@123456` (6+ chars)
4. Click **Register**
5. ✅ Logged in! See **Main Hub** with 5 cards

## What Each Screen Does

| Screen                  | Feature                               |
| ----------------------- | ------------------------------------- |
| 📍 **Live Tracking**    | Real-time tractor on map              |
| 📸 **Report Blackspot** | Upload garbage photo + location       |
| ♻️ **Waste Guide**      | Learn dry/wet waste with Kannada      |
| 🤖 **AI Classify**      | Upload photo → AI predicts waste type |
| 📊 **Admin Dashboard**  | View all reports on map               |

## Firebase Test Data

To see live tracking in action, manually add tractor data:

1. Open **Firebase Console** → **Realtime Database**
2. Click **Import JSON**
3. Paste:

```json
{
  "tractors": {
    "tractor_1": {
      "latitude": 13.0827,
      "longitude": 80.2707,
      "heading": 0,
      "speed": 25,
      "status": "active",
      "timestamp": 1234567890
    }
  }
}
```

4. Click **Import**
5. Open **Live Tracking** in app → See marker on map!

## Common Issues

### ❌ "google_services.json not found"

→ Copy `google-services.json` to `app/` folder

### ❌ "Maps not showing"

→ Add API key to `AndroidManifest.xml` under `<meta-data>`

### ❌ "Login fails"

→ Go to Firebase Console → Auth → Enable Email/Password

### ❌ "Gradle sync fails"

→ Update Android SDK in Android Studio settings

## Project Tour

```
📦 grama-waste-tracker/
 ├── 📄 README.md           ← Start here!
 ├── 📄 FIREBASE_SETUP.md   ← Firebase guide
 ├── 📄 MAPS_SETUP.md       ← Maps guide
 ├── 📄 DEVELOPER_GUIDE.md  ← Architecture
 ├── 📱 app/
 │   ├── 📂 src/main/java/com/grama/waste/
 │   │   ├── 📂 activities/      ← 8 screens
 │   │   ├── 📂 models/          ← Data classes
 │   │   ├── 📂 firebase/        ← Backend logic
 │   │   ├── 📂 utils/           ← Helpers
 │   │   └── 📂 services/        ← Background tasks
 │   ├── 📂 res/
 │   │   ├── 📂 layout/          ← XML screens
 │   │   ├── 📂 drawable/        ← Icons
 │   │   └── 📂 values/          ← Colors, strings
 │   ├── 📄 build.gradle         ← Dependencies
 │   └── 📄 AndroidManifest.xml  ← Permissions
 └── 📄 build.gradle             ← Root config
```

## Learning Path

### Phase 1: Understand Structure (30 min)

- Read `README.md`
- Explore `app/src/main/java/` folder
- Understand: Activity → Layout → Data

### Phase 2: Run & Test (30 min)

- Build and run app
- Test all 5 features
- Check Firebase Console for data

### Phase 3: Customize (1-2 hours)

- Change colors in `colors.xml`
- Edit strings in `strings.xml`
- Modify UI in `layout/` folder
- Add more waste items in `WasteGuideActivity.kt`

### Phase 4: Add Features (2-4 hours)

- Add new screen (Activity)
- Add new data (Model)
- Add Firebase operations (Repository)
- Create UI (Layout XML)

## Key Files to Know

| File                 | Purpose            |
| -------------------- | ------------------ |
| `MyApplication.kt`   | App initialization |
| `FirebaseManager.kt` | Firebase setup     |
| `MainActivity.kt`    | Navigation hub     |
| `Constants.kt`       | App-wide constants |
| `activity_main.xml`  | Main screen layout |
| `colors.xml`         | Color theme        |
| `strings.xml`        | Text labels        |

## Testing Features

### Test Blackspot Report

1. Click "Report Blackspot"
2. Click "Select Image" → Pick any image
3. Enter description
4. Click "Submit"
5. Check Firebase Console → blackspots folder

### Test Admin Dashboard

1. Click "Admin Dashboard"
2. See all reports on map
3. Reports appear as markers

### Test Waste Guide

1. Click "Waste Guide"
2. Swipe between Dry/Wet tabs
3. See items with Kannada names

## Performance Tips

✅ **DO**

- Use emulator with 2GB+ RAM
- Close other apps while testing
- Clear app cache periodically
- Test on real device before submission

❌ **DON'T**

- Don't commit `google-services.json`
- Don't hardcode API keys
- Don't disable ProGuard for production
- Don't commit `local.properties`

## Next Steps

1. ✅ Setup complete!
2. Read `DEVELOPER_GUIDE.md` for architecture
3. Modify colors/strings for your branding
4. Add more waste items to guide
5. Deploy to Play Store!

## Getting Help

- 📚 See `README.md` for full docs
- 🔧 See `DEVELOPER_GUIDE.md` for architecture
- 🔥 See `FIREBASE_SETUP.md` for Firebase issues
- 🗺️ See `MAPS_SETUP.md` for Maps issues
- 🌐 Google "Android + Firebase + [issue]"

---

**You're all set! 🚀 Happy coding!**

💡 **Tip**: Join Android developers community on Reddit/Stack Overflow for help!
