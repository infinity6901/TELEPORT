namespace Teleport.Core;

public sealed record HostIdentity(
    string Hostname,
    string OperatingSystem,
    string HostVersion);
