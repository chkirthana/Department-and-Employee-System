$url = "https://download.java.net/java/GA/jdk17.0.2/dfd4a8d0985749f896bed50d7138ee7f/8/GPL/openjdk-17.0.2_windows-x64_bin.zip"
$zipPath = "jdk.zip"
$extractPath = "jdk"

if (-not (Test-Path "$extractPath\jdk-17.0.2\bin\java.exe")) {
    Write-Host "Downloading Portable OpenJDK 17..."
    Invoke-WebRequest -Uri $url -OutFile $zipPath

    Write-Host "Extracting OpenJDK 17 (This might take a minute)..."
    Expand-Archive -Path $zipPath -DestinationPath $extractPath -Force

    Remove-Item $zipPath -Force
}

Write-Host "Setting JAVA_HOME for this session..."
$env:JAVA_HOME = "$PWD\jdk\jdk-17.0.2"
$env:Path = "$env:JAVA_HOME\bin;" + $env:Path

Write-Host "Running Spring Boot Application..."
.\mvnw.cmd spring-boot:run
