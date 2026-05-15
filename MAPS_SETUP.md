# Google Maps Setup Guide

## Step 1: Get API Key

### Create a Google Cloud Project

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Click **"Select a Project"** → **"NEW PROJECT"**
3. Project name: `Grama-Waste-Maps`
4. Click **"CREATE"**
5. Wait for project creation

### Enable Maps API

1. In Cloud Console, go to **APIs & Services → Library**
2. Search for `Maps SDK for Android`
3. Click on it and select **"ENABLE"**
4. Go back and search for `Maps JavaScript API` (for web display)
5. Enable that too

### Create API Key

1. Go to **APIs & Services → Credentials**
2. Click **"+ CREATE CREDENTIALS"** → **"API Key"**
3. Copy the generated API key
4. Click **"EDIT"** to restrict the key

### Restrict API Key (Security)

1. Click **"Restrict and Rename"**
2. Under **"Key restrictions"**, choose **"Android apps"**
3. Click **"+ Add an Android app"**
4. You need your app's **SHA-1 fingerprint** (see Step 2)

## Step 2: Get SHA-1 Fingerprint

### For Debug Builds

```bash
# On Windows
./gradlew signingReport

# On Mac/Linux
./gradlew signingReport
```

Look for output like:

```
Task :app:signingReport
Variant: debugAndroidTest
Config: debug
...
SHA1: AB:CD:EF:01:23:45:67:89:AB:CD:EF:01:23:45:67:89:AB:CD:EF:01
```

### OR Manual Method

```bash
# Using keytool (Windows)
keytool -list -v -keystore C:\Users\%USERNAME%\.android\debug.keystore -alias androiddebugkey -storepass android -keypass android

# Using keytool (Mac/Linux)
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

## Step 3: Add API Key to Manifest

### Add to AndroidManifest.xml

The manifest already has a placeholder. Update it:

```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_API_KEY_HERE" />
```

Replace `YOUR_API_KEY_HERE` with your actual API key.

### OR Add to Gradle (Better Practice)

In `build.gradle` (app level):

```gradle
android {
    ...
    buildTypes {
        debug {
            resValue "string", "google_maps_api_key", "YOUR_DEBUG_API_KEY"
        }
        release {
            resValue "string", "google_maps_api_key", "YOUR_RELEASE_API_KEY"
        }
    }
}
```

Then in `strings.xml`:

```xml
<string name="google_maps_api_key">@string/google_maps_api_key</string>
```

### OR Add to local.properties (Recommended)

In `local.properties`:

```properties
GOOGLE_MAPS_API_KEY=YOUR_API_KEY_HERE
```

In `build.gradle` (app level):

```gradle
android {
    defaultConfig {
        manifestPlaceholders = [
            GOOGLE_MAPS_API_KEY: project.properties.getOrDefault('GOOGLE_MAPS_API_KEY', 'PLACEHOLDER')
        ]
    }
}
```

In `AndroidManifest.xml`:

```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="${GOOGLE_MAPS_API_KEY}" />
```

## Step 4: Test Maps Integration

### Run the App

1. Build and run: `./gradlew installDebug`
2. Open **Live Tracking** screen
3. Maps should load with Bangalore default location

### Verify in Logcat

```
// Successful
I/Google Maps Android API: Google Play services version is [XXXXXX]

// Error - Check API key
E/Google Maps Android API: Failed to initialize Google Maps
```

## Step 5: Configure Maps Settings

### In TractorTrackingActivity.kt

```kotlin
override fun onMapReady(map: GoogleMap) {
    googleMap = map

    // Settings
    googleMap.uiSettings.apply {
        isZoomControlsEnabled = true
        isCompassEnabled = true
        isMyLocationButtonEnabled = true
    }

    // Default location
    googleMap.moveCamera(
        CameraUpdateFactory.newLatLngZoom(defaultLocation, 15f)
    )
}
```

## Step 6: API Key Security

### DO NOT commit API key to git

1. Add to `.gitignore`:

```
local.properties
*.keystore
```

2. Store sensitive keys in:
   - `local.properties` (local development)
   - Environment variables (CI/CD)
   - Secret management service (production)

### Restrict API Key to Prevent Abuse

1. Go to **Credentials → Your API Key**
2. Under **"Application restrictions"**:
   - Select **"Android apps"**
   - Add your package name and SHA-1
3. Under **"API restrictions"**:
   - Select **"Maps SDK for Android"** only
4. Click **"SAVE"**

## Step 7: Cost Management

### Set up Billing Alert

1. Go to **Billing → Budgets and alerts**
2. Click **"Create Budget"**
3. Set monthly budget limit
4. Google will alert when approaching limit

### Monitor Usage

1. Go to **APIs & Services → Dashboard**
2. Check **"Maps SDK for Android"** usage
3. Daily request quota shown

### Quota Limits (Default)

- 25,000 map loads/day (free tier)
- After that: $7 per 1000 loads
- Set up alerts to monitor usage

## Troubleshooting

### Maps Not Showing

**Problem**: Blank gray screen

**Solutions**:

1. Check API key in manifest
2. Verify package name matches Cloud Console
3. Check SHA-1 fingerprint matches
4. Ensure Maps API is enabled in Cloud Console
5. Check Logcat for specific error

### "Authorization failure" Error

**Problem**: Maps display "Authorization failure"

**Solutions**:

1. API key not added to manifest
2. Package name mismatch
3. SHA-1 fingerprint incorrect
4. API key restrictions too strict
5. Maps API not enabled

### Can't Get SHA-1 Fingerprint

```bash
# Alternative method
keytool -exportcert -list -v -alias androiddebugkey \
-keystore ~/.android/debug.keystore -storepass android -keypass android
```

### High API Usage

1. Check if maps are being rendered unnecessarily
2. Use map caching
3. Reduce map update frequency
4. Implement proper zoom levels

## Production API Key

### Generate Release Key

1. Create release keystore
2. Get SHA-1 of release key
3. Create release API key in Cloud Console
4. Build release APK with release key
5. Use release API key in build config

```bash
# Generate release keystore
keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-key
```

## Advanced Features

### Custom Map Styling

```kotlin
val style = MapStyleOptions(getResourceString(R.raw.map_style))
googleMap.setMapStyle(style)
```

### Marker Clustering

For many markers, use MarkerClusterManager:

```gradle
implementation 'com.google.maps.android:maps-ktx:5.0.0'
implementation 'com.google.maps.android:maps-compose:4.0.0'
```

### Heatmaps

Visualize blackspot density:

```gradle
implementation 'com.google.maps.android:maps-android-utils:2.5.0'
```

## Additional Resources

- [Google Maps Android Documentation](https://developers.google.com/maps/documentation/android-sdk)
- [Maps API Setup Guide](https://developers.google.com/maps/documentation/android-sdk/get-api-key)
- [Cloud Console](https://console.cloud.google.com/)
- [Stack Overflow - google-maps-android-api-2](https://stackoverflow.com/questions/tagged/google-maps-android-api-2)

---

**Note**: Always use Android restricted API keys for production apps.
