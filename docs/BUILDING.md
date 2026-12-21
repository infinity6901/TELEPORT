# Building TELEPORT

## Android

Prerequisites: JDK 17, Android SDK 36, and Gradle 8.13.

From the repository root:

    cd android
    gradle :app:assembleDebug

The debug APK is produced under android/app/build/outputs/apk/debug/.

CI installs Gradle 8.13 explicitly. A Gradle Wrapper should be added before asking contributors to build without a local Gradle installation.

## Windows

Prerequisites: Windows 11 and the .NET 10 SDK.

From the repository root:

    dotnet restore windows/Teleport.sln
    dotnet build windows/Teleport.sln --configuration Release

The host is currently a development scaffold. The health endpoint is not yet the authenticated TELEPORT protocol endpoint. The WPF project is a companion UI shell, not yet a tray-resident application or Windows Service installer.

Build outputs are local artifacts and must not be committed.
