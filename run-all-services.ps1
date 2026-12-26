$ErrorActionPreference = 'Stop'

$root = $PSScriptRoot
$envLoader = Join-Path $root 'load-env.ps1'

if (-not (Test-Path $envLoader)) {
    throw "Environment loader not found: $envLoader"
}

function Start-ServiceTerminal {
    param(
        [Parameter(Mandatory)]
        [string]$Title,

        [Parameter(Mandatory)]
        [string]$ServiceDirectory
    )

    $command = "& '$envLoader'; Set-Location '$ServiceDirectory'; & '$ServiceDirectory\mvnw.cmd' 'spring-boot:run'"

    Start-Process -FilePath 'powershell.exe' -ArgumentList @(
        '-NoExit',
        '-Command',
        "`$Host.UI.RawUI.WindowTitle = '$Title'; $command"
    )

    Write-Host "Started $Title"
}

Write-Host 'Loading environment variables...'
& $envLoader

Write-Host 'Starting Eureka Server...'
Start-ServiceTerminal -Title '1 - Eureka Server' -ServiceDirectory (Join-Path $root 'eureka-server')

Start-Sleep -Seconds 20

Write-Host 'Starting business services...'
Start-ServiceTerminal -Title '2 - User Service' -ServiceDirectory (Join-Path $root 'user-service')
Start-ServiceTerminal -Title '3 - Restaurant Service' -ServiceDirectory (Join-Path $root 'restaurant-service')
Start-ServiceTerminal -Title '4 - Order Service' -ServiceDirectory (Join-Path $root 'order-service')
Start-ServiceTerminal -Title '5 - Notification Service' -ServiceDirectory (Join-Path $root 'notification-service')

Start-Sleep -Seconds 25

Write-Host 'Starting API Gateway...'
Start-ServiceTerminal -Title '6 - API Gateway' -ServiceDirectory (Join-Path $root 'api-gateway')

Write-Host ''
Write-Host 'Eureka:        http://localhost:8761'
Write-Host 'API Gateway:   http://localhost:8080'
Write-Host 'Wait 20-30 seconds, then open Eureka and verify all services are UP.'

