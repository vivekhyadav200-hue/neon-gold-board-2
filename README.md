# Chawa Astha

Chawa Astha is an original four-colour coin strategy board game for local play on one Android device.

## Android project
- Source: `android/app/src/main/assets/index.html`
- Native wrapper: Android WebView / Kotlin
- Package ID: `com.neongoldboard2.app` (kept stable for update compatibility)
- Display name: `Chawa Astha`
- Current app version: `1.0.0` (versionCode 1)

## Gameplay scope
- Local 2, 3 and 4 player modes.
- 2-player pairs: Blue + Orange or Green + Red.
- Four-colour custom 5×5 board and coin toss.
- Safe boxes, capture rules, inner-route unlock, home returns and centre finish.
- Local settings for sound, music and motion.

## Build
The GitHub Actions workflow `.github/workflows/android-apk.yml` validates the inline game JavaScript and builds:
- Installable debug APK for device testing.
- Release Android App Bundle (AAB). It is unsigned unless the publisher configures the release keystore secrets.

## Play Store release requirements
Before production release, the publisher must:
1. Test the APK on supported physical Android devices and record real gameplay screenshots.
2. Provide the Play upload keystore through protected GitHub Actions secrets.
3. Publish a full privacy policy and provide a support email.
4. Complete Play Console content rating, Data safety, target audience, app access and testing declarations.
5. Upload and test the signed AAB through Play Console.

Do not treat a successful CI build as proof of complete gameplay correctness or Play Store approval.
