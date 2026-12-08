# Broker King (Android) - decompiled overview

Package: com.orangeleaf.orange_leaf, version 1.00.34 (code 10034). Built with Flutter.

## What is here
- `AndroidManifest.xml`: decoded manifest (permissions, activities, services). Razorpay payment and Google Play licence (pairip) entries are removed.
- `strings.xml`: Android string resources.
- `app_java_code.md`: readable Java for the app's own Android classes (BrokerKingApplication, MainActivity, MyFirebaseMessagingService) and small plugin glue (file open, share, JNI).
- `flutter_assets_list.txt`: list of Flutter asset files bundled in the app (names only).

## What is NOT here, on purpose
- Payment gateway (Razorpay) code and keys: removed for safety.
- `.env` files (backend URL settings): removed.
- Security / licence code: removed.
- Third-party library code (Flutter engine, Firebase, Google Play services, androidx): not useful for understanding the app.

## Important limit
The APK given was a split APK base with no native libraries (`libapp.so`). The real Flutter/Dart screens and business logic live in that file, so they are not in this repo. To get more, a full APK (or the arm64 split) is needed, and even then Dart code can only be partly recovered (names and structure, not original source).
