using Microsoft.Extensions.Hosting;
using Microsoft.Extensions.Logging;

namespace Teleport.Host.Services;

public sealed class HostLifecycleService(
    ILogger<HostLifecycleService> logger) : BackgroundService
{
    protected override async Task ExecuteAsync(CancellationToken stoppingToken)
    {
        logger.LogInformation("TELEPORT Host lifecycle service started.");
        try
        {
            await Task.Delay(Timeout.InfiniteTimeSpan, stoppingToken);
        }
        catch (OperationCanceledException) when (stoppingToken.IsCancellationRequested)
        {
            // Normal host shutdown.
        }
        logger.LogInformation("TELEPORT Host lifecycle service stopped.");
    }
}
