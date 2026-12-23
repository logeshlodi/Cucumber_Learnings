# Re-run only the scenarios that failed in the last run (Windows PowerShell or PowerShell 7).
#
# Cucumber's rerun plugin writes target\cucumber-reports\rerun.txt with one
# "classpath:features/file.feature:line" entry per failed scenario. The JUnit
# Platform engine takes those entries, comma separated, in cucumber.features.
# Extra arguments go to Maven, for example: .\scripts\rerun-failed.ps1 -Pall
$ErrorActionPreference = 'Stop'
Set-Location (Join-Path $PSScriptRoot '..')
$rerunFile = 'target\cucumber-reports\rerun.txt'

if (-not (Test-Path $rerunFile) -or (Get-Item $rerunFile).Length -eq 0) {
    Write-Output "No failed scenarios to re-run ($rerunFile is missing or empty)."
    exit 0
}

$features = ((Get-Content $rerunFile -Raw) -split '\s+' | Where-Object { $_ }) -join ','
Write-Output "Re-running: $features"
& .\mvnw.cmd --batch-mode --no-transfer-progress test "-Dcucumber.filter.tags=not @wip" "-Dcucumber.features=$features" @args
exit $LASTEXITCODE
