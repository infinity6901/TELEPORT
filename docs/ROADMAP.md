# TELEPORT Roadmap

## Phase 1 — Foundation and secure connectivity

- [ ] Repository and CI infrastructure
- [ ] .NET Worker Service foundation
- [ ] WPF tray companion and secured IPC
- [ ] Kestrel WebSocket endpoint
- [ ] TLS certificate identity and pinning
- [ ] mDNS LAN discovery
- [ ] Manual Tailscale endpoint support
- [ ] QR-based pairing and explicit host approval
- [ ] ECDSA device authentication
- [ ] Trusted-device persistence and revocation
- [ ] Kotlin/Compose application foundation
- [ ] Dark dashboard and settings
- [ ] Host identity and connection status
- [ ] CPU, memory, OS, uptime telemetry
- [ ] Optional NVIDIA GPU telemetry provider
- [ ] Unit, integration, security, and device tests

**Exit criteria:** Android and Windows builds succeed; an approved phone can connect over LAN and Tailscale; an unknown or revoked device is rejected; live read-only host telemetry is displayed; reconnect and certificate-validation tests pass.

## Phase 2 — Remote input

- [ ] Interactive-session agent design
- [ ] Mouse movement, clicks, scrolling
- [ ] Keyboard input
- [ ] Touchpad gestures
- [ ] Input permission and session controls
- [ ] Emergency disconnect and inactivity handling

## Phase 3 — File management

- [ ] Sandboxed file browsing
- [ ] Upload and download
- [ ] Chunked transfer and integrity checks
- [ ] Transfer progress, pause, resume, cancellation
- [ ] File-operation confirmations and quotas

## Phase 4 — Monitoring and process management

- [ ] Live hardware graphs
- [ ] GPU telemetry
- [ ] Process listing
- [ ] Process termination with confirmation
- [ ] Network and storage monitoring

## Phase 5 — Approved automation

- [ ] Application launching
- [ ] Allowlisted commands
- [ ] Separate terminal security model
- [ ] User-visible confirmations
- [ ] Audit history

## Phase 6 — Remote screen and advanced controls

- [ ] Windows Graphics Capture
- [ ] Adaptive video streaming
- [ ] Quality and bandwidth controls
- [ ] Remote screen interaction
- [ ] Session lifecycle and privacy indicator

## Out of initial scope

- Public relay infrastructure
- Unauthenticated access
- Automatic administrator elevation
- Arbitrary remote shell execution
- Mandatory cloud accounts
