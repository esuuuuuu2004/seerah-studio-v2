SEERAH STUDIO FOR ANDROID

OPTION A: build in the cloud (no Android Studio)
1. Make a free account at github.com and create a new empty repository.
2. On a computer, upload everything in this folder: package.json, capacitor.config.json, the www folder and the .github folder.
   If .github is skipped, use Add file > Create new file, name it .github/workflows/android.yml and paste the contents of that file.
3. Open the Actions tab, pick Build APK, press Run workflow. It takes about 5 minutes.
4. Open the finished run, download the seerah-studio-apk artifact, unzip it and send app-debug.apk to your phone.
5. On the phone, open the APK and allow Install unknown apps when asked.

OPTION B: Android Studio on a computer
npm install
copy node_modules/mp4-muxer/build/mp4-muxer.js into www
npx cap add android
npx cap sync android
npx cap open android   (then Build > Build APK)

Notes
- Exports open the share sheet: save to Files or Drive, or send straight to Facebook.
- Fonts load from the internet the first time. The app still works offline with plain fonts.
- This is a debug APK for your own phone. A Play Store release needs signing.

UPDATING AN EXISTING PROJECT (v3: saves to Downloads)
1. Copy www\index.html over your old www\index.html.
2. Copy both files from android-native into android\app\src\main\java\com\seerah\studio\ (replace MainActivity.java).
3. npx cap sync android
4. cd android ; .\gradlew assembleDebug
Exports now save straight to Downloads. On Android 9 or older they open the share sheet instead.
