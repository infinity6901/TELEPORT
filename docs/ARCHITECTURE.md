# TELEPORT Architecture

## 1. Goals

TELEPORT provides a secure, direct connection between an Android device and a Windows PC. The architecture must support local Wi-Fi and remote Tailscale connectivity without changing the application protocol.

The first release is read-only apart from pairing and connection management. Remote input, file access, process control, and terminal execution are later capabilities.

## 2. Logical components

### Android application

- Kotlin and Jetpack Compose.
- MVVM with clear domain/data/presentation boundaries.
- Ktor WebSocket client.
- Kotlin Serialization for protocol messages.
- Room for paired-host metadata and preferences.
- Android Keystore for device private keys.
- A single connection/session manager shared by features.

### Windows host

- .NET 10 Worker Service.
- ASP.NET Core Kestrel for HTTPS/WebSocket endpoints.
- Dedicated protocol, security, networking, monitoring, and persistence modules.
- SQLite for trusted-device records and host configuration.
- Structured logs with secret redaction.

### Windows tray companion

- WPF desktop application.
- Displays host status and pairing approval requests.
- Communicates with the service over secured named pipes.
- Does not own the network listener or core host lifecycle.

The Windows service runs in Session 0. Interactive desktop operations must later be delegated to a separately secured per-user agent rather than attempted directly from the service.

## 3. Network paths

### Local network

1. Host advertises a TELEPORT service using mDNS.
2. Android discovers and displays the host.
3. User selects the host and scans its pairing QR code.
4. Android validates the host identity and establishes TLS.
5. The user approves pairing through the Windows tray UI.
6. Subsequent sessions authenticate the paired Android public key.

### Tailscale

- Both devices must be connected to the user's authorized tailnet.
- Initial remote setup supports manual Tailscale IP or MagicDNS hostname entry.
- The same TLS identity validation and TELEPORT device authentication apply.
- TELEPORT does not create a public relay or require router port forwarding.
- Tailscale network membership is not a replacement for TELEPORT application authentication.

## 4. Windows process boundaries

The host service owns Kestrel, authentication, authorization, protocol routing, persistence, and read-only monitoring.

The tray process owns interactive pairing approval and user-facing host settings. Its IPC endpoint must have restrictive Windows ACLs and validate the caller.

Future mouse/keyboard injection and screen capture must run in the interactive user session through a narrowly scoped agent. Do not attempt to bridge Session 0 to the desktop with broad privileges.

## 5. Module boundaries

### Android

- `core/common`: shared primitives and result types.
- `core/network`: discovery, WebSocket transport, reconnect policy.
- `core/security`: key management, certificate pinning, signatures.
- `core/database`: Room entities and DAOs.
- `core/designsystem`: dark theme and reusable components.
- `feature/onboarding`: first-run experience.
- `feature/connection`: discovery, pairing, host management.
- `feature/dashboard`: host and telemetry presentation.
- `feature/settings`: security and connection preferences.

### Windows

- `Teleport.Host`: Worker Service entry point and dependency injection.
- `Teleport.Tray`: WPF tray companion.
- `Teleport.Core`: domain contracts and application services.
- `Teleport.Protocol`: envelope models, serialization, validation.
- `Teleport.Security`: certificate lifecycle, pairing, authentication, authorization.
- `Teleport.Network`: Kestrel, WebSocket lifecycle, mDNS.
- `Teleport.Monitoring`: CPU, memory, OS, and optional GPU providers.
- `Teleport.Persistence`: trusted devices and host settings.
- `Teleport.Ipc`: secured service-to-tray named-pipe contracts.

## 6. Protocol and compatibility

The protocol is versioned independently from app release versions. Every message carries a protocol version and correlation ID. Clients must negotiate host capabilities and gracefully handle unsupported actions.

See [PROTOCOL.md](PROTOCOL.md).

## 7. Performance principles

- Do not poll expensive hardware sensors when no client is subscribed.
- Use bounded queues and backpressure for telemetry.
- Limit message sizes and concurrent sessions.
- Keep UI state reactive and avoid unnecessary Android allocations.
- Treat GPU metrics as optional provider data.
- Make reconnect behavior bounded, observable, and cancellation-aware.

## 8. Architecture decision records

Material changes to transport, identity, permissions, process boundaries, or protocol compatibility should be recorded in `docs/adr/` with context, decision, alternatives, and consequences.
