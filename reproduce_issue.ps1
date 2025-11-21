
$headers = @{
    "Content-Type" = "application/json"
}

# 1. Register
$registerBody = @{
    nickname = "debugUser"
    email = "debug@test.com"
    password = "password123"
} | ConvertTo-Json

try {
    $regResponse = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/register" -Method Post -Headers $headers -Body $registerBody -ErrorAction Stop
    Write-Host "Registration successful"
} catch {
    Write-Host "Registration failed or user exists (ignoring): $($_.Exception.Message)"
}

# 2. Login
$loginBody = @{
    email = "debug@test.com"
    password = "password123"
} | ConvertTo-Json

try {
    $loginResponse = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/login" -Method Post -Headers $headers -Body $loginBody
    $token = $loginResponse.token
    Write-Host "Login successful, token obtained"
} catch {
    Write-Host "Login failed: $($_.Exception.Message)"
    exit
}

# 3. Create Group
$headers.Add("Authorization", "Bearer $token")
$groupBody = @{
    name = "Debug Group"
    baseCurrency = "TWD"
    bulletin = "Testing"
} | ConvertTo-Json

try {
    $groupResponse = Invoke-RestMethod -Uri "http://localhost:8080/api/trips" -Method Post -Headers $headers -Body $groupBody
    Write-Host "Group created successfully"
    $groupResponse | Format-List
} catch {
    Write-Host "Group creation failed: $($_.Exception.Message)"
    $streamReader = [System.IO.StreamReader]::new($_.Exception.Response.GetResponseStream())
    $errBody = $streamReader.ReadToEnd()
    Write-Host "Error Body: $errBody"
}
