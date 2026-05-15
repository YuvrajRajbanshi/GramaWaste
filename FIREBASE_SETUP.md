# Firebase Setup Guide

## Step 1: Create Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click **"Create a project"**
3. Enter project name: `Grama-Waste-Tracker`
4. Accept terms and click **"Continue"**
5. Enable/disable Google Analytics (optional for demo)
6. Click **"Create project"**
7. Wait for setup to complete

## Step 2: Add Android App to Firebase

1. In Firebase Console, click **"Add app"** → **"Android"**
2. Enter package name: `com.grama.waste`
3. Enter app nickname: `Grama-Waste Tracker`
4. Leave SHA-1 empty for now (optional for testing)
5. Click **"Register app"**

## Step 3: Download google-services.json

1. Download the `google-services.json` file
2. Copy to: `app/google-services.json`
3. **IMPORTANT**: Add to `.gitignore` (already done)

```
app/
├── google-services.json  ← Place here
├── src/
└── build.gradle
```

## Step 4: Enable Firebase Services

### Realtime Database

1. Go to **Realtime Database** in Firebase Console
2. Click **"Create Database"**
3. Choose region (closest to your location)
4. Start in **"Test mode"** for development
5. Click **"Enable"**

**WARNING**: Test mode allows anyone to read/write. For production, implement proper security rules.

### Cloud Storage

1. Go to **Storage** in Firebase Console
2. Click **"Get Started"**
3. Choose region same as Database
4. Start in **"Test mode"**
5. Click **"Done"**

### Authentication

1. Go to **Authentication** in Firebase Console
2. Click **"Get started"**
3. Choose **"Email/Password"** provider
4. Enable it and click **"Save"**

### Cloud Messaging

1. Go to **Cloud Messaging** in Firebase Console
2. API key will be generated automatically
3. Save your **Server Key** for backend notifications

## Step 5: Database Schema Setup

### Create Database Structure

In Firebase Console → Realtime Database, create the following structure:

```json
{
  "tractors": {
    "tractor_1": {
      "latitude": 13.0827,
      "longitude": 80.2707,
      "heading": 0,
      "speed": 0,
      "status": "active",
      "timestamp": 1234567890
    }
  },
  "blackspots": {},
  "users": {},
  "waste_items": {}
}
```

### Paste this JSON in Database

1. Click **"Import JSON"** button
2. Paste the above structure
3. Click **"Import"**

## Step 6: Firebase Security Rules (for testing)

Go to **Database → Rules** and update:

```json
{
  "rules": {
    ".read": "auth != null",
    ".write": "auth != null",
    "tractors": {
      ".read": true
    }
  }
}
```

**Note**: This allows authenticated users to read/write. Strengthen for production.

## Step 7: Storage Security Rules

Go to **Storage → Rules** and update:

```
rules_version = '2';
service firebase.storage {
  match /b/{bucket}/o {
    match /blackspot_reports/{userId}/{allPaths=**} {
      allow read, write: if request.auth != null;
    }
    match /profiles/{userId}/profile.jpg {
      allow read, write: if request.auth != null;
    }
  }
}
```

## Step 8: Enable Anonymous Sign-in (Optional)

For demo purposes, you can optionally allow anonymous login:

1. Go to **Authentication → Sign-in method**
2. Enable **"Anonymous"**
3. Click **"Save"**

## Step 9: Create Test User (Optional)

1. Go to **Authentication → Users**
2. Click **"Add user"**
3. Email: `demo@gramaWaste.com`
4. Password: `Demo@123456`
5. Click **"Add user"**

## Step 10: Verify Setup

### Test Firebase Connection

1. Build and run the app
2. Login with Firebase credentials
3. Open Logcat → Search for "Firebase"
4. Should see connection logs

### Check in Firebase Console

1. Go to **Realtime Database**
2. After first login, should see `users/{uid}` created
3. Go to **Authentication → Users**
4. Should see logged-in user

## Troubleshooting

### "Permission denied" Error

- Database is in Realtime mode but rules are too restrictive
- Go to **Database → Rules** and temporarily allow all reads
- After testing, restrict access properly

### "google_services.json not found"

- Ensure file is in `app/` directory
- Run **File → Sync Now** in Android Studio
- Clean and rebuild project

### FCM Token Not Registered

- Go to **Cloud Messaging**
- Check "Server Key" is available
- Device must have Google Play Services installed

### Authentication Fails

- Verify Email/Password is enabled in **Authentication → Sign-in method**
- Check email is valid format
- Password must be 6+ characters

## Local.properties Setup

Add to `local.properties`:

```properties
# Firebase credentials (optional)
# Add service account key details if using server-side operations
FIREBASE_PROJECT_ID=grama-waste-tracker

# Keep sensitive data in local.properties
# Never commit this file
```

## Security Best Practices

✅ DO:

- Keep `google-services.json` in .gitignore
- Enable authentication before going to production
- Implement proper Firebase security rules
- Use environment variables for API keys
- Enable HTTPS for all communications

❌ DON'T:

- Commit API keys to git
- Leave database in "Test mode" for production
- Hardcode Firebase credentials
- Expose security rules with weak permissions
- Store sensitive user data unencrypted

## Production Checklist

Before releasing on Play Store:

- [ ] Replace Test mode rules with production rules
- [ ] Enable App Signing
- [ ] Add SHA-1 fingerprint in Firebase Console
- [ ] Implement proper error handling
- [ ] Test with real device
- [ ] Review Firebase quotas
- [ ] Setup billing account (if needed)
- [ ] Enable Firebase Remote Config
- [ ] Setup Analytics

## Getting Help

- [Firebase Documentation](https://firebase.google.com/docs)
- [Firebase Console](https://console.firebase.google.com/)
- [Firebase Community](https://firebase.community/)
- Stack Overflow tag: `firebase`

---

**Note**: This setup is for development/testing. Adjust security rules for production use.
