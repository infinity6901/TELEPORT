# TELEPORT

**A secure Android-to-Windows command center.**

TELEPORT connects an Android phone to a Windows PC for secure remote monitoring and control. The project is designed around a Kotlin Android application, a .NET Windows host, and a versioned communication protocol shared by both platforms.

## Project status

**Current milestone:** Phase 1 — Foundation and secure connectivity  
**Current version:** 0.1.0 (pre-release)

The initial release focuses on secure device pairing, LAN and Tailscale connectivity, host status, and read-only system telemetry. Remote input, file operations, process management, and terminal access are planned for later phases and are not considered available until implemented and tested.

## Architecture at a glance

- **Android:** Kotlin, Jetpack Compose, Coroutines/Flow, Ktor Client, Room, Android Keystore.
- **Windows host:** C# / .NET 10, ASP.NET Core Kestrel, Worker Service.
- **Windows companion UI:** WPF tray application, communicating with the host through secured local IPC.
- **Transport:** WebSocket over TLS 1.3.
- **Discovery:** mDNS on the local network; manual Tailscale hostname/IP entry initially.
- **Protocol:** Versioned UTF-8 JSON messages.
- **Persistence:** Room on Android; SQLite on Windows.
- **Default port:** TCP 47821 (configurable).

See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), [docs/PROTOCOL.md](docs/PROTOCOL.md), and [docs/SECURITY.md](docs/SECURITY.md).

## Repository layout

```text
android/       Android application and shared Kotlin modules
windows/      Windows host, tray UI, and .NET modules
protocol/     Protocol specification and schemas
docs/         Architecture, security, development, and roadmap
scripts/      Local build and test helpers
.github/      CI workflows
```

## Development principles

1. Security boundaries are designed before remote-control capabilities.
2. Every milestone must build and have automated tests.
3. The host exposes explicit capabilities; clients must not assume unsupported features exist.
4. LAN and Tailscale use the same application protocol and device authentication.
5. Remote terminal and administrator operations remain disabled until separately designed and reviewed.
6. Secrets, private keys, pairing tokens, and user data must never be committed.

## Current Phase 1 scope

- Repository and build infrastructure
- Windows background host and tray companion foundations
- Secure WebSocket transport
- LAN discovery and Tailscale endpoint support
- Explicit device pairing and revocation
- Android onboarding, connection, dashboard, and settings
- Read-only CPU, memory, and host telemetry
- Protocol, security, and reconnection tests

## Hardware development baseline

Primary Windows development host: Lenovo LOQ 15ARP9, Windows 11, AMD Ryzen 5 7235HS, NVIDIA GeForce RTX 3050A (4 GB VRAM), and 16 GB DDR5 RAM (8 GB + 8 GB).

Primary Android test device: OnePlus Nord 3 (CPH2491), Android 16, MediaTek Dimensity 9000, 8 GB RAM.

Hardware telemetry must be queried from the host at runtime. The specifications above are development context, not hardcoded telemetry values.

## License

License selection is pending. Do not assume this project is open source under a particular license until a license file is added.
