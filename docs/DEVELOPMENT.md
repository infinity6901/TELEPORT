# TELEPORT Development Guide

## Prerequisites

### Windows

- Windows 11.
- .NET 10 SDK.
- Visual Studio 2022 or a compatible editor with .NET tooling.
- Git.
- Windows SDK components required by the selected WPF and Windows Service targets.

### Android

- Android Studio.
- JDK version supported by the selected Android Gradle Plugin.
- Android SDK and platform tools.
- Kotlin and Gradle versions pinned by the project.

### Test device

Primary device: OnePlus Nord 3 (CPH2491), Android 16.

## Repository layout

- `android/`: Android application and Kotlin modules.
- `windows/`: .NET host and WPF tray application.
- `protocol/`: shared protocol schemas and examples.
- `docs/`: engineering documentation.
- `scripts/`: build and test scripts.

## Development rules

1. Keep protocol contracts platform-neutral.
2. Add tests with every behavior change.
3. Keep secrets and generated certificates out of Git.
4. Do not commit local IDE files, build outputs, or signing material.
5. Pin toolchain and dependency versions.
6. Use structured logs with sensitive-data redaction.
7. Update protocol and architecture docs when contracts change.
8. Keep every milestone buildable.

## Hardware baseline

Primary PC: Lenovo LOQ 15ARP9, AMD Ryzen 5 7235HS, NVIDIA GeForce RTX 3050A with 4 GB VRAM, 16 GB DDR5 RAM (8 GB + 8 GB), Windows 11.

Primary phone: OnePlus Nord 3, MediaTek Dimensity 9000, 8 GB RAM, Android 16.

Do not hardcode these specifications into telemetry. Query the host at runtime.

## Build instructions

Build commands will be added once the Android and .NET project skeletons and their toolchain versions are committed.
