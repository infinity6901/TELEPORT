using System.Text.Json;

namespace Teleport.Protocol;

public sealed record ProtocolEnvelope(
    int Version,
    string Type,
    string Id,
    DateTimeOffset Timestamp,
    JsonElement Payload);

public static class ProtocolConstants
{
    public const int CurrentVersion = 1;
    public const int DefaultPort = 47821;
    public const string WebSocketPath = "/teleport/v1/ws";
    public const int MaximumMessageBytes = 64 * 1024;
}
