param(
    [string]$EnvFile = "$PSScriptRoot\.env"
)

if (-not (Test-Path $EnvFile)) {
    throw "Environment file not found: $EnvFile"
}

Get-Content $EnvFile | ForEach-Object {
    $line = $_.Trim()

    if (-not $line -or $line.StartsWith('#') -or -not $line.Contains('=')) {
        return
    }

    $name, $value = $line.Split('=', 2)
    $name = $name.Trim()
    $value = $value.Trim().Trim('"').Trim("'")

    if ([string]::IsNullOrWhiteSpace($name)) {
        return
    }

    [Environment]::SetEnvironmentVariable($name, $value, 'Process')
}

Write-Host "Loaded environment variables from $EnvFile"

