# Debian Remote APK

Android WebView wrapper for your existing Codespaces desktop on port 6080.
No VNC service is added; it opens the existing web desktop URL.

## Build
1. Create a GitHub repository and upload these project files.
2. Open Actions -> Build Debian Remote APK -> Run workflow.
3. Open the completed workflow run and download the `Debian-Remote-APK` artifact.
4. Extract the ZIP and install `app-debug.apk` on Android.

If the Codespaces forwarded port requires GitHub sign-in, change port 6080 visibility to Public
only if you understand that anyone with the URL may be able to reach the desktop. Keep sensitive
files and accounts out of that desktop. The app uses the URL configured in MainActivity.java.
