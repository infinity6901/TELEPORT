# TELEPORT Security Baseline

**Status:** Required design constraints for Phase 1

TELEPORT will eventually control a user's computer. Security is a core product requirement, not a later hardening task.

## 1. Trust boundaries

- Android device.
- Windows host service.
- Windows interactive tray application.
- Local Wi-Fi network.
- Tailscale network.
- Windows user session and operating system APIs.
- Persistent trusted-device and configuration stores.

Network location alone never establishes trust. A device on the LAN or tailnet must still authenticate to TELEPORT.

## 2. Transport security

- Use TLS 1.3 for WebSocket connections.
- Generate a unique host identity certificate.
- During pairing, display and verify the host certificate SHA-256 fingerprint.
- Android pins the paired host identity and rejects unexpected certificate changes.
- Do not disable certificate validation to make self-signed certificates work.
- Certificate rotation requires an authenticated renewal flow or explicit re-pairing.
- Bind listeners only to intended interfaces and configure restrictive Windows Firewall rules.

## 3. Device identity and pairing

- Android generates an ECDSA P-256 key pair using Android Keystore.
- The private key is non-exportable where supported and never transmitted.
- Pairing uses a short-lived, single-use session and explicit approval in the Windows tray UI.
- QR codes contain endpoint and pairing-session metadata, not a reusable long-term secret.
- The host stores the public key, device identifier, permissions, and pairing metadata.
- Future sessions use a fresh cryptographic challenge, session binding, and signature verification.
- Pairing attempts are rate-limited and expire.
- Users can revoke a paired device from the host.

## 4. Authorization

Use deny-by-default capability permissions. Pairing does not automatically grant every capability.

Phase 1 defaults:

- Read host status: allowed.
- Read system overview: allowed.
- Remote mouse and keyboard: not enabled.
- File browsing and transfer: not enabled.
- Process control: not enabled.
- Terminal execution: not enabled.
- Administrator operations: not enabled by default.

Authorization must be checked on every request, not only when a WebSocket session is created.

## 5. Replay and session protection

- Use cryptographically random nonces.
- Bind authentication proofs to the current session and challenge.
- Expire challenges and pairing sessions.
- Reject duplicate or expired challenge responses.
- Do not use timestamps alone as replay protection.
- Re-authenticate after a new transport session.

## 6. Input validation and resource limits

- Validate message envelope, protocol version, action, payload schema, and size.
- Reject malformed JSON and unsupported protocol versions safely.
- Enforce message-size, rate, session, and subscription limits.
- Use bounded queues and cancellation.
- Do not reflect arbitrary user input into logs or shell commands.
- Return sanitized error responses.

## 7. Windows privilege boundaries

- Run the background service with the minimum practical privileges.
- Do not run as LocalSystem unless a separately reviewed requirement makes it unavoidable.
- Keep the service in Session 0.
- Use secured named pipes with restrictive ACLs for tray-to-service IPC.
- Future interactive desktop control must use a narrowly scoped per-user agent.
- Do not implement arbitrary shell execution in the general host service.

## 8. Secrets and storage

- Never commit private keys, certificates, pairing tokens, signing keys, or real user data.
- Use Android Keystore for mobile private keys.
- Protect Windows private key material using appropriate Windows cryptographic storage and restrictive ACLs.
- Protect sensitive local configuration at rest.
- Redact credentials, tokens, private keys, and sensitive file paths from logs.
- Provide a device revocation mechanism.

## 9. Tailscale

Tailscale provides private network reachability, not application-level authorization. TELEPORT must perform the same TLS identity validation, device authentication, and capability checks over Tailscale as over local Wi-Fi.

Do not expose the host through public router port forwarding in the initial design.

## 10. Later high-risk features

Before implementation, remote input, file operations, process control, terminal execution, screen capture, and administrator operations require feature-specific threat models and authorization policies.

Terminal execution must be isolated from the general command router and must not accept arbitrary commands without a separate explicit design and user consent.

## 11. Security testing

Required Phase 1 tests include:

- Unknown device rejected.
- Invalid signature rejected.
- Replayed challenge rejected.
- Expired pairing session rejected.
- Revoked device denied on subsequent connection.
- Certificate mismatch rejected.
- Malformed and oversized messages rejected.
- Unauthorized capability denied.
- Rate limits enforced.
- Sensitive data absent from logs.
