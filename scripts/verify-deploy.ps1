# 部署后健康验证脚本（实验七加固，Windows PowerShell）
# 用法：在部署了 SmartDeviceMonitor 的机器上执行
#   pwsh -File scripts\verify-deploy.ps1
#   pwsh -File scripts\verify-deploy.ps1 -Base http://localhost:8080/SmartDeviceMonitor
param(
    [string]$Base = "http://localhost:8080/SmartDeviceMonitor"
)

# 1. 登录页是否可访问（期望 200）
try {
    $login = Invoke-WebRequest -Uri "$Base/login.jsp" -UseBasicParsing -TimeoutSec 10
    Write-Host "[OK] 登录页 HTTP $($login.StatusCode)"
} catch {
    Write-Host "[FAIL] 登录页不可访问: $($_.Exception.Message)"
    exit 1
}

# 2. 健康检查接口（期望 200，返回 UP 与设备数量）
try {
    $health = Invoke-WebRequest -Uri "$Base/health" -UseBasicParsing -TimeoutSec 10
    Write-Host "[OK] 健康检查 HTTP $($health.StatusCode) - $($health.Content)"
} catch {
    Write-Host "[FAIL] 健康检查失败: $($_.Exception.Message)"
    exit 1
}

Write-Host "验证完成：应用已部署并可访问。"
