var builder = WebApplication.CreateBuilder(args);
builder.Services.AddHostedService<Teleport.Host.Services.HostLifecycleService>();

var app = builder.Build();

app.MapGet("/health", () => Results.Ok(new
{
    service = "TELEPORT",
    status = "starting",
    version = "0.1.0"
}));

app.MapGet("/", () => Results.Ok(new
{
    name = "TELEPORT Host",
    phase = "Foundation",
    message = "The host scaffold is running. Secure WebSocket transport is not enabled yet."
}));

app.Run();
