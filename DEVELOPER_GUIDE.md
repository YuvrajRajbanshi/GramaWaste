# Developer Guide

## Architecture Overview

Grama-Waste Tracker follows a **Clean Architecture** pattern with clear separation of concerns:

```
┌─────────────────────────────────────────┐
│      Activities (UI Layer)              │
│  SplashActivity, LoginActivity, etc.    │
└─────────────────────────────────────────┘
           ↓
┌─────────────────────────────────────────┐
│    Adapters & ViewHolders               │
│  BlackspotAdapter, WasteGuideAdapter    │
└─────────────────────────────────────────┘
           ↓
┌─────────────────────────────────────────┐
│   Repositories (Data Layer)             │
│  TractorRepository, BlackspotRepository │
└─────────────────────────────────────────┘
           ↓
┌─────────────────────────────────────────┐
│   Firebase Services (Remote Data)       │
│  Realtime DB, Storage, Authentication   │
└─────────────────────────────────────────┘
```

## Key Design Patterns

### 1. Repository Pattern

Abstracts data sources (Firebase) from business logic.

```kotlin
// Activity uses repository
val repository = TractorRepository(firebaseManager)
repository.getTractorLocationUpdates(tractorId)
```

### 2. Flow & Coroutines

Reactive data streaming with Kotlin Flow.

```kotlin
lifecycleScope.launch {
    repository.getAllBlackspots().collect { reports ->
        adapter.updateData(reports)
    }
}
```

### 3. Result Type

Sealed class for handling success/failure.

```kotlin
val result = repository.addBlackspotReport(report)
if (result.isSuccess) {
    // Handle success
} else {
    // Handle error
}
```

### 4. Dependency Injection (Manual)

Simple manual DI through constructors.

```kotlin
class BlackspotRepository(private val firebaseManager: FirebaseManager)
```

## Folder Structure Explained

### `/activities`

- **SplashActivity**: App entry point, redirects based on auth state
- **LoginActivity**: Authentication UI
- **MainActivity**: Navigation hub
- **TractorTrackingActivity**: Maps integration
- **BlackspotReportActivity**: Report creation
- **AdminDashboardActivity**: Analytics view
- **WasteGuideActivity**: Educational content
- **AIClassificationActivity**: ML integration

### `/adapters`

- **BlackspotAdapter**: RecyclerView for reports list
- **WasteGuideAdapter**: ViewPager2 for waste tabs

### `/models`

Data classes with serialization for Firebase:

- **User**: User profile
- **TractorLocation**: GPS location + metadata
- **BlackspotReport**: Report data
- **WasteItem**: Waste type information

### `/firebase`

- **FirebaseManager**: Singleton for Firebase initialization
- **TractorRepository**: Tractor data operations
- **BlackspotRepository**: Report data operations
- **StorageManager**: File upload/download

### `/utils`

- **Constants**: App-wide constants
- **LocationUtils**: Geolocation helpers
- **NotificationManager**: Push notifications
- **ImageUtils**: Glide integration
- **PermissionHelper**: Runtime permissions

### `/services`

- **LocationTrackingService**: Background location updates
- **GramaMessagingService**: FCM message handler

## Development Workflow

### Adding a New Feature

1. **Create Data Model** (`models/`)

   ```kotlin
   data class NewFeature(val id: String, val data: String)
   ```

2. **Create Repository** (`firebase/`)

   ```kotlin
   class NewFeatureRepository(private val firebaseManager: FirebaseManager) {
       fun getNewFeatures(): Flow<List<NewFeature>>
   }
   ```

3. **Create Activity** (`activities/`)

   ```kotlin
   class NewFeatureActivity : AppCompatActivity()
   ```

4. **Create Layout** (`res/layout/`)

   ```xml
   <?xml version="1.0" encoding="utf-8"?>
   <LinearLayout ...>
   ```

5. **Create Adapter** if needed (`adapters/`)

   ```kotlin
   class NewFeatureAdapter(items: List<NewFeature>)
   ```

6. **Add to Manifest**
   ```xml
   <activity android:name=".activities.NewFeatureActivity" />
   ```

### Testing Locally

```bash
# Build debug APK
./gradlew assembleDebug

# Install on emulator
./gradlew installDebug

# View logs
./gradlew logcat
```

## Firebase Best Practices

### Authentication

```kotlin
// Always check current user
if (firebaseManager.isUserLoggedIn()) {
    // Show main content
} else {
    // Redirect to login
}
```

### Database Reads

```kotlin
// Use Flow for real-time updates
repository.getTractorLocationUpdates(id).collect { location ->
    // Update UI reactively
}
```

### Storage Upload

```kotlin
// Always handle failures
val result = storageManager.uploadBlackspotImage(uri, reportId)
if (result.isSuccess) {
    val imageUrl = result.getOrNull()
}
```

## Performance Optimization

### Image Loading

```kotlin
// Glide automatically caches
ImageUtils.loadImage(context, imageView, url)
```

### Database Queries

```kotlin
// Use specific paths, not root
.child("blackspots").orderByChild("userId").equalTo(userId)
```

### Coroutines

```kotlin
// Use appropriate scope
lifecycleScope.launch { // Cancels with activity
    // Long-running operation
}
```

## Debugging

### Enable Verbose Logging

```kotlin
// In MyApplication.kt
FirebaseDatabase.getInstance().setLoggingEnabled(BuildConfig.DEBUG)
```

### Check Firebase Console

1. Go to Realtime Database
2. View live data updates
3. Check security rule violations

### Logcat Filters

```bash
./gradlew logcat | grep -i "grama\|firebase\|maps"
```

## Common Issues & Solutions

### 1. "Cannot access Firebase"

**Solution**: Check internet permission in manifest and `local.properties`

### 2. "Maps showing gray screen"

**Solution**: Verify API key in `AndroidManifest.xml`

### 3. "Image not loading"

**Solution**: Check Firebase Storage rules and image URL

### 4. "Permission denied"

**Solution**: Check Firebase security rules in console

## Code Style Guidelines

### Kotlin Conventions

```kotlin
// ✅ DO: Use val by default
val name = "value"

// ✅ DO: Use data classes for models
data class User(val id: String, val name: String)

// ✅ DO: Use extension functions
fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

// ✅ DO: Use scope functions
user?.apply {
    name = "New Name"
    email = "new@email.com"
}

// ❌ DON'T: Hardcode strings
binding.textView.text = "Hello"

// ❌ DON'T: Use nested callbacks (use Flow instead)
```

### Naming Conventions

```kotlin
// Activities: FeatureActivity
class TractorTrackingActivity

// Repositories: FeatureRepository
class BlackspotRepository

// Utils: FeatureUtils (object)
object LocationUtils

// Constants: CONSTANT_NAME
const val DEFAULT_ZOOM = 15f

// Variables: camelCase
val isLoading = true
```

## Resources for Learning

- [Android Official Docs](https://developer.android.com/)
- [Kotlin Coroutines Guide](https://kotlinlang.org/docs/coroutines-overview.html)
- [Firebase Documentation](https://firebase.google.com/docs)
- [Material Design 3](https://m3.material.io/)

## Contributing Guidelines

1. Follow code style guidelines above
2. Add meaningful commit messages
3. Test on real device before PR
4. Update README if adding features
5. Keep methods under 20 lines
6. Use appropriate architecture patterns

---

**Happy Coding!** 🚀
