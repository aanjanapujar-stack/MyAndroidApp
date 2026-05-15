# ಮನೆ-ಕೆಲಸ (Mane-Kelsa)

Kannada-first Android app for a hyperlocal worker hiring platform. Residents can find nearby workers, call them, message on WhatsApp, rate them, and workers can register their service profile.

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- MVVM + Repository pattern
- Hilt dependency injection
- Firebase Authentication
- Firebase Firestore
- Firebase Realtime Database
- Firebase Storage
- Coroutines + StateFlow

## Open In Android Studio

1. Extract `ManeKelsa.zip`.
2. Open Android Studio.
3. Choose `Open`.
4. Select the extracted `ManeKelsa` folder.
5. Let Gradle sync finish.

## Firebase Setup

1. Open [Firebase Console](https://console.firebase.google.com/).
2. Create a project named `ManeKelsa`.
3. Add an Android app with package name:

```text
com.manekelsa
```

4. Download your real `google-services.json`.
5. Replace this demo file:

```text
app/google-services.json
```

6. Enable these Firebase products:
   - Authentication: Phone provider
   - Firestore Database
   - Realtime Database
   - Storage

7. Paste these rule files in Firebase Console:
   - `firestore.rules`
   - `realtime-database-rules.json`
   - `storage.rules`

## Test Phone Login

For beginner testing, add a Firebase Authentication test phone number:

```text
+919999999999
OTP: 123456
```

Then use that number in the app.

## Main Screens

- Splash screen
- Phone OTP login
- Onboarding
- Home with search and skill filters
- Worker registration
- Worker details
- Call and WhatsApp actions
- Rating
- Profile
- Admin panel

## Kannada Labels Used

- ಮನೆ-ಕೆಲಸ
- ಇಂದು ಲಭ್ಯ
- ಲಭ್ಯವಿಲ್ಲ
- ಕೆಲಸಗಾರರು
- ಕರೆ ಮಾಡಿ
- ಪ್ರೊಫೈಲ್
- ಸೇವೆಗಳು
- ದಿನದ ಕೂಲಿ
- ಪ್ರದೇಶ

## Notes

The included `google-services.json` is only a placeholder so the project structure is complete. Replace it with your Firebase file before running the app against real Firebase services.
