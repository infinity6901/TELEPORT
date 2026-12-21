# Building TELEPORT

## Android

Prerequisites: JDK 17, Android SDK 36, and Gradle 8.13.

From the repository root:

    cd android
    gradle :app:assembleDebug

The debug APK is produced under android/app/build/outputs/apk/debug/.

CI builds a debug APK on every run. On non-pull-request runs, it also builds a signed release APK when the repository signing secrets are available.

### Persistent release signing

Configure these repository Actions secrets:

- `KEYSTORE_B64`: Base64-encoded contents of the persistent Java keystore.
- `KEYSTORE_PASSWORD`: Keystore password.
- `KEY_ALIAS`: Optional when the keystore contains exactly one private-key entry. If omitted, CI detects that single alias.
- `KEYSTORE_KEY_PASSWORD`: Optional key password. If omitted, CI uses `KEYSTORE_PASSWORD`.

The keystore must contain a private-key entry suitable for Android APK signing. Keep a secure offline backup of the original keystore and its passwords. Losing the keystore means future APKs cannot update installations signed with it.

CI decodes the keystore into the runner's temporary directory, never commits it, and removes the temporary file after the job. Signing secrets are passed through environment variables and are not intentionally printed.

Release builds use the same application ID and persistent signing identity. The debug build has the separate `.debug` application ID suffix, so it can coexist with the release app but cannot be updated in-place by it.

The CI release version code uses the GitHub Actions run number. Local builds default to version code 1 unless `TELEPORT_VERSION_CODE` is supplied as a Gradle project property.

A Gradle Wrapper should be added before asking contributors to build without a local Gradle installation.

## Windows

Prerequisites: Windows 11 and the .NET 10 SDK.

From the repository root:

    dotnet restore windows/Teleport.sln
    dotnet build windows/Teleport.sln --configuration Release

The host is currently a development scaffold. The health endpoint is not yet the authenticated TELEPORT protocol endpoint. The WPF project is a companion UI shell, not yet a tray-resident application or Windows Service installer.

Build outputs are local artifacts and must not be committed.
