<# : batch portion
@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM ----------------------------------------------------------------------------
@REM Apache Maven Wrapper startup batch script, version 3.3.2
@REM
@REM Optional ENV vars
@REM   MVNW_REPOURL - repo url base for downloading maven distribution
@REM   MVNW_USERNAME/MVNW_PASSWORD - user and password for downloading maven
@REM   MVNW_VERBOSE - true: enable verbose log; others: silent the output
@REM ----------------------------------------------------------------------------

@IF "%__MVNW_CMD__%"=="" (set __MVNW_CMD__=cmd.exe)
@IF "%MVNW_VERBOSE%"=="true" (set __MVNW_ECHO__=on) ELSE (set __MVNW_ECHO__=off)
@echo %__MVNW_ECHO__%
@setlocal

@REM Determine the Java command to use to start the JVM.
@IF NOT "%JAVA_HOME%"=="" (
  @set "JAVACMD=%JAVA_HOME%\bin\java.exe"
) ELSE (
  @set "JAVACMD=java.exe"
)

@REM Check if PowerShell is available
@set "__PS_CMD__=powershell"
@where powershell >nul 2>nul
@if %ERRORLEVEL% NEQ 0 (
  @echo Error: PowerShell is required to run mvnw.cmd >&2
  @exit /b 1
)

@REM Execute PowerShell script portion
@%__PS_CMD__% -NoProfile -ExecutionPolicy Bypass -Command "& { $scriptDir = '%~dp0'.TrimEnd('\'); $argsList = @($args); & ([ScriptBlock]::Create((Get-Content -LiteralPath '%~f0' -Raw))) @argsList; exit $LASTEXITCODE }" %*
@exit /b %ERRORLEVEL%
: end batch / begin PowerShell #>

$ErrorActionPreference = "Stop"

$MVNW_VERBOSE = $env:MVNW_VERBOSE -eq "true"

function Write-VerboseLog($msg) {
  if ($MVNW_VERBOSE) { Write-Host $msg }
}

if (-not $scriptDir) {
  if ($MyInvocation.MyCommand.Path) {
    $scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
  } else {
    $scriptDir = (Get-Location).Path
  }
}

$wrapperPropsPath = Join-Path $scriptDir ".mvn\wrapper\maven-wrapper.properties"
if (-not (Test-Path $wrapperPropsPath)) {
  Write-Error "Cannot find $wrapperPropsPath"
  exit 1
}

$props = @{}
Get-Content $wrapperPropsPath | ForEach-Object {
  if ($_ -match '^\s*([^#=]+?)\s*=\s*(.+?)\s*$') {
    $props[$matches[1]] = $matches[2]
  }
}

$distributionUrl = $props["distributionUrl"]
if (-not $distributionUrl) {
  Write-Error "distributionUrl not set in $wrapperPropsPath"
  exit 1
}

if ($env:MVNW_REPOURL) {
  $distributionUrl = $distributionUrl -replace '^https://repo\.maven\.apache\.org/maven2', $env:MVNW_REPOURL.TrimEnd('/')
}

$distributionName = ($distributionUrl -split '/')[-1] -replace '-bin\.zip$', ''
$m2UserHome = if ($env:MAVEN_USER_HOME) { $env:MAVEN_USER_HOME } else { Join-Path $env:USERPROFILE ".m2" }
$wrapperDists = Join-Path $m2UserHome "wrapper\dists"
$urlHash = [System.BitConverter]::ToString([System.Security.Cryptography.SHA256]::Create().ComputeHash([System.Text.Encoding]::UTF8.GetBytes($distributionUrl))).Replace("-", "").Substring(0, 8).ToLower()
$distDir = Join-Path $wrapperDists "$distributionName\$urlHash"
$mvnBin = Join-Path $distDir "$distributionName\bin\mvn.cmd"

if (-not (Test-Path $mvnBin)) {
  Write-Host "Downloading Apache Maven from $distributionUrl ..."
  New-Item -ItemType Directory -Force -Path $distDir | Out-Null
  $zipPath = Join-Path $distDir "$distributionName-bin.zip"
  [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
  $wc = New-Object System.Net.WebClient
  if ($env:MVNW_USERNAME -and $env:MVNW_PASSWORD) {
    $wc.Credentials = New-Object System.Net.NetworkCredential($env:MVNW_USERNAME, $env:MVNW_PASSWORD)
  }
  $wc.DownloadFile($distributionUrl, $zipPath)
  Expand-Archive -Path $zipPath -DestinationPath $distDir -Force
  Remove-Item $zipPath -Force
}

if (-not (Test-Path $mvnBin)) {
  Write-Error "Maven executable not found at $mvnBin"
  exit 1
}

if (-not $env:JAVA_HOME) {
  $javaExe = (Get-Command java -ErrorAction SilentlyContinue).Source
  if ($javaExe) {
    $resolved = (Get-Item $javaExe).Target
    if (-not $resolved) { $resolved = $javaExe }
    $candidateHome = Split-Path (Split-Path $resolved -Parent) -Parent
    if (Test-Path (Join-Path $candidateHome "bin\javac.exe")) {
      $env:JAVA_HOME = $candidateHome
    } elseif (Test-Path "C:\Program Files\Java\jdk-23") {
      $env:JAVA_HOME = "C:\Program Files\Java\jdk-23"
    }
  }
}

& $mvnBin @args
exit $LASTEXITCODE
