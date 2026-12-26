$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$bytes = New-Object byte[] 32
$rng.GetBytes($bytes)
$secret = [Convert]::ToBase64String($bytes)
$rng.Dispose()

$envFile = Join-Path $PSScriptRoot '.env'
$lines = Get-Content $envFile
$lines = $lines | ForEach-Object {
    if ($_.StartsWith('JWT_SECRET=')) {
        "JWT_SECRET=$secret"
    } else {
        $_
    }
}
$lines | Set-Content $envFile

Write-Host "Generated a JWT_SECRET and saved it to $envFile"

