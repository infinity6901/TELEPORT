# TELEPORT Protocol Specification

**Status:** Draft for Phase 1  
**Protocol version:** 1  
**Transport:** WebSocket over TLS 1.3  
**Encoding:** UTF-8 JSON  
**Default endpoint:** `wss://<host>:47821/teleport/v1/ws`

This document defines the initial protocol contract. Implementations must validate every inbound message and must not infer authorization from a message name.

## 1. Message envelope

Every application message uses this envelope:

```json
{
  "version": 1,
  "type": "request",
  "id": "req_01J...",
  "timestamp": "2026-12-21T12:00:00Z",
  "payload": {
    "action": "system.get_overview"
  }
}
```

Fields:

- `version`: integer protocol version.
- `type`: `request`, `response`, `event`, `heartbeat`, or `error`.
- `id`: unique message/correlation identifier.
- `timestamp`: UTC RFC 3339 timestamp.
- `payload`: type-specific object.

The timestamp is for diagnostics and freshness checks, not a substitute for nonce-based replay protection.

## 2. Response envelope

```json
{
  "version": 1,
  "type": "response",
  "id": "req_01J...",
  "timestamp": "2026-12-21T12:00:01Z",
  "payload": {
    "success": true,
    "data": {}
  }
}
```

Errors use stable machine-readable codes and safe user-facing messages. Never return stack traces, secrets, local credential paths, or unfiltered exception details.

## 3. Message types

- `request`: client asks the host to perform an authorized operation.
- `response`: host answers a request using the same correlation ID.
- `event`: host publishes an unsolicited event.
- `heartbeat`: connection liveness.
- `error`: protocol-level error when a normal response cannot be formed.

## 4. Initial actions

Phase 1:

- `connection.get_status`
- `connection.get_capabilities`
- `device.get_info`
- `system.get_overview`
- `monitoring.subscribe`
- `monitoring.unsubscribe`

Planned future namespaces:

- `input.*` — Phase 2.
- `keyboard.*` — Phase 2.
- `files.*` — Phase 3.
- `monitoring.*` and `process.*` — Phase 4.
- `terminal.*` and `applications.*` — Phase 5, subject to separate security design.

An action being listed as planned does not mean the host implements or authorizes it.

## 5. Capability negotiation

The client must request capabilities after authentication. The host returns only capabilities actually implemented and enabled in that host build.

Example:

```json
{
  "version": 1,
  "type": "request",
  "id": "req_caps_01",
  "timestamp": "2026-12-21T12:00:00Z",
  "payload": { "action": "connection.get_capabilities" }
}
```

Example response payload:

```json
{
  "success": true,
  "data": {
    "protocol_version": 1,
    "host_version": "0.1.0",
    "capabilities": [
      "connection.status",
      "device.info",
      "system.overview"
    ]
  }
}
```

## 6. Limits and reliability

Initial limits:

- Maximum JSON message: 64 KiB.
- Maximum concurrent authenticated sessions: configurable, conservative default 2.
- Heartbeat interval: 15 seconds.
- Heartbeat timeout: 45 seconds.
- Request deadline: action-specific and bounded.
- Unknown fields: tolerate where safe; reject invalid required fields.
- Unknown actions: return `UNSUPPORTED_ACTION`.
- Invalid or unauthorized actions: reject before invoking a module.

Telemetry subscriptions must have bounded update rates and bounded queues. Slow clients must not cause unbounded memory growth.

## 7. Telemetry data

The system overview may include hostname, OS version, uptime, CPU identity/utilization, physical memory totals and usage, and optional GPU metrics.

Unavailable values must be represented as `null`, not fabricated or silently replaced with zero. Byte values use integer byte counts. Percentages are numeric values from 0 to 100.

The host must report measured values at runtime. Hardware details in README are development-machine context only.

## 8. Binary transfer

No binary transfer is part of protocol v1 Phase 1. File transfer must receive a separately documented design, including chunking, integrity verification, quotas, cancellation, and filesystem authorization, before implementation.
