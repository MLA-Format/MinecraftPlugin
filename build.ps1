Push-Location $PSScriptRoot

try {
    ./gradlew deployPlugin

    if ($LASTEXITCODE -ne 0) {
        Write-Host "Build failed." -ForegroundColor Red
        return
    }

    Set-Location paper
    java25 -Xmx2G -jar paper-26.3-277.jar --nogui
} finally {
    Pop-Location
}