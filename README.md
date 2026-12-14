# APTEC TOOL

An independent Android starter project for APTEC. It includes a black/blue interface and basic device information. KG/Knox status is shown as **Not verified**; no lock bypass is implemented.

## Build from an Android phone (no Android Studio)

This project includes a GitHub Actions workflow at `.github/workflows/android-build.yml`.

1. Extract this ZIP on your phone.
2. Sign in to GitHub in your phone browser and create a **public or private repository** named `APTEC-TOOL`.
3. Upload the extracted project files and folders to the repository, keeping their folder structure. The `.github/workflows/android-build.yml` file must be included.
4. Open the repository's **Actions** tab.
5. Select **Build APTEC TOOL APK** and tap **Run workflow**.
6. When the run finishes successfully, open that run and download the **APTEC-TOOL-debug-apk** artifact.
7. Extract the downloaded artifact ZIP and install `app-debug.apk`. Android may ask you to allow installation from your browser or file manager.

The first build may take a few minutes. GitHub may require email verification or workflow permissions. The generated debug APK is for testing, not a Play Store release.

## Project details
- Application ID: `com.aptec.tool`
- App name: `APTEC TOOL`
- Minimum Android version: Android 11 (API 30)
- Compile/target SDK: 35
- Kotlin / Android Gradle Plugin: 2.0.21 / 8.7.3

This project does not copy proprietary Vanguard/CellTool code, private server APIs, license/vault modules, or bypass functionality. Add only APIs and services you own or are authorized to use. Never put private API keys in an APK or public repository.

APTEC TOOL - Build Test

Project Name: APTEC TOOL
Version: 1.0
Brand: APTECFIRMWARE.COM

Mobile Build Test Started.

