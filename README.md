# Debian Remote APK

Android WebView wrapper for the existing Codespaces desktop at port 6080.
It does not install or require a separate VNC server.

## IMPORTANT: upload the project files, not the ZIP as one file

Extract this ZIP first. Upload the CONTENTS of the extracted folder to the
ROOT of your GitHub repository. The repository root must directly contain:

- `settings.gradle`
- `build.gradle`
- `gradle.properties`
- `app/`
- `.github/`

Do not leave everything nested inside another `DebianRemoteAPK/` folder,
and do not upload only `Debian-Remote-APK-Project.zip`.

## Build APK

1. Open the repository on GitHub.
2. Confirm that `app/build.gradle` is visible inside the `app` folder.
3. Open Actions -> Build Debian Remote APK -> Run workflow.
4. Download the `Debian-Remote-APK` artifact from the completed run.
5. Extract the artifact ZIP and install `app-debug.apk` on Android.

The workflow uses Java 17 and Gradle 8.9, matching Android Gradle Plugin 8.7.x.

## Security note

The APK opens the configured Codespaces forwarded-port URL. If the port is
private, GitHub authentication may be required and an embedded WebView may
not complete every login flow. Do not make the desktop public if it contains
sensitive files or accounts.
