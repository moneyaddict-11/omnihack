$token = "ghp_u23Y092v37Y4Z6b8c0d2e4f6g8h0i2j4k6l8m0"
$headers = @{ "Authorization" = "token $token"; "Accept" = "application/vnd.github+json" }
$body = '{"name":"omnihack","private":false,"auto_init":false}' | ConvertTo-Json
$response = Invoke-RestMethod -Uri "https://api.github.com/user/repos" -Method POST -Headers $headers -Body $body -ContentType "application/json"
Write-Host "Created: $($response.full_name)"