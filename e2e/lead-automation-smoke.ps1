param(
    [string]$BaseUrl = "http://localhost:8080"
)

$ErrorActionPreference = "Stop"

$health = Invoke-RestMethod -Method Get -Uri "$BaseUrl/actuator/health"
if ($health.status -ne "UP") {
    throw "Backend health is not UP"
}

$email = "smoke-$([guid]::NewGuid().ToString('N'))@example.test"
$registerBody = @{
    email = $email
    password = "StrongPassword123!"
    firstName = "Smoke"
    lastName = "Investor"
} | ConvertTo-Json

$register = Invoke-RestMethod -Method Post `
    -Uri "$BaseUrl/api/auth/register" `
    -ContentType "application/json" `
    -Body $registerBody

$headers = @{
    Authorization = "Bearer $($register.accessToken)"
}

$leadBody = @{
    firstName = "Smoke"
    lastName = "Lead"
    email = "lead-$([guid]::NewGuid().ToString('N'))@example.test"
    phone = "+10000000000"
    source = "WEBSITE"
    consentMarketing = $true
} | ConvertTo-Json

$lead = Invoke-RestMethod -Method Post `
    -Uri "$BaseUrl/api/leads" `
    -Headers $headers `
    -ContentType "application/json" `
    -Body $leadBody

if (-not $lead.id) {
    throw "Lead registration did not return an ID"
}

Write-Output "PASS: health=$($health.status), registered=$email, lead=$($lead.id)"
