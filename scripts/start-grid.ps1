$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $PSScriptRoot
$version = "4.55.0"
$jar = Join-Path $root "tools\selenium-server-$version.jar"
$url = "https://github.com/SeleniumHQ/selenium/releases/download/selenium-$version/selenium-server-$version.jar"

New-Item -ItemType Directory -Force -Path (Split-Path $jar) | Out-Null

if (-not (Test-Path $jar)) {
    Write-Output "Baixando selenium-server-$version.jar..."
    Invoke-WebRequest -Uri $url -OutFile $jar
}

Write-Output "Grid em http://localhost:4444"
Write-Output "UI: http://localhost:4444/ui"
java -jar $jar standalone --selenium-manager true
