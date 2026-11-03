<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>智能设备监控后台</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.3.0/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { display: flex; height: 100vh; margin: 0; background: #f8f9fa; }
        .sidebar { width: 250px; background: #212529; color: white; padding-top: 20px; }
        .sidebar h4 { text-align: center; margin-bottom: 30px; }
        .sidebar a { color: #adb5bd; display: block; padding: 15px 20px; text-decoration: none; font-size: 16px; cursor: pointer; }
        .sidebar a:hover, .sidebar a.active { background: #0d6efd; color: white; }
        .content { flex: 1; padding: 30px; overflow-y: auto; }
    </style>
</head>
<body>
<!-- 左侧导航栏 -->
<div class="sidebar">
    <h4>⚙️ 监控后台</h4>
    <a onclick="showPage('home', this)" class="active">📊 数据总览</a>
    <a onclick="showPage('devices', this)">💻 设备列表</a>
    <a onclick="showPage('alarms', this)">🔔 告警记录</a>
    <a onclick="showPage('params', this)">🔧 参数设置</a>
    <a href="${pageContext.request.contextPath}/login" style="color: #ff6b6b; margin-top: 50px;">🚪 退出登录</a>
</div>

<!-- 右侧内容区 -->
<div class="content">
    <!-- 1. 数据总览 -->
    <div id="page-home" class="page-section">
        <h3 class="mb-4">📊 数据总览</h3>
        <div class="row">
            <div class="col-md-4"><div class="card text-white bg-primary p-3 mb-3 shadow-sm"><h5>设备总数</h5><h2>128 台</h2></div></div>
            <div class="col-md-4"><div class="card text-white bg-success p-3 mb-3 shadow-sm"><h5>在线设备</h5><h2>112 台</h2></div></div>
            <div class="col-md-4"><div class="card text-white bg-danger p-3 mb-3 shadow-sm"><h5>当前告警</h5><h2>5 条</h2></div></div>
        </div>
    </div>

    <!-- 2. 设备列表 -->
    <div id="page-devices" class="page-section" style="display: none;">
        <h3 class="mb-4">💻 设备列表</h3>
        <table class="table table-bordered table-hover bg-white shadow-sm">
            <thead class="table-dark"><tr><th>设备ID</th><th>名称</th><th>类型</th><th>状态</th></tr></thead>
            <tbody>
            <tr><td>DEV-001</td><td>车间温湿度计</td><td>传感器</td><td><span class="badge bg-success">在线</span></td></tr>
            <tr><td>DEV-002</td><td>一号门禁控制器</td><td>安防设备</td><td><span class="badge bg-danger">离线</span></td></tr>
            </tbody>
        </table>
    </div>

    <!-- 3. 告警记录 -->
    <div id="page-alarms" class="page-section" style="display: none;">
        <h3 class="mb-4">🔔 告警记录</h3>
        <table class="table table-bordered table-hover bg-white shadow-sm">
            <thead class="table-dark"><tr><th>时间</th><th>设备名称</th><th>告警内容</th><th>级别</th></tr></thead>
            <tbody>
            <tr><td>2026-11-03 14:20</td><td>车间温湿度计</td><td>温度过高 (35℃)</td><td><span class="badge bg-warning text-dark">警告</span></td></tr>
            </tbody>
        </table>
    </div>

    <!-- 4. 参数设置 (含真实的表单提交) -->
    <div id="page-params" class="page-section" style="display: none;">
        <h3 class="mb-4">🔧 参数设置</h3>
        <div class="card shadow-sm bg-white col-md-6 p-4">
            <form id="paramForm">
                <div class="mb-3">
                    <label class="form-label">温度告警阈值 (℃)</label>
                    <input type="number" name="tempThreshold" class="form-control" value="35">
                </div>
                <div class="mb-3">
                    <label class="form-label">湿度告警阈值 (%)</label>
                    <input type="number" name="humiThreshold" class="form-control" value="80">
                </div>
                <button type="submit" class="btn btn-primary">保存设置</button>
            </form>
            <div id="msgBox" class="mt-3"></div>
        </div>
    </div>
</div>

<script>
    // --- 菜单切换逻辑 ---
    function showPage(pageId, element) {
        document.querySelectorAll('.page-section').forEach(el => el.style.display = 'none');
        document.getElementById('page-' + pageId).style.display = 'block';
        document.querySelectorAll('.sidebar a').forEach(el => el.classList.remove('active'));
        element.classList.add('active');
    }

    // --- 真实的表单提交逻辑（使用 Fetch API） ---
    document.getElementById('paramForm').addEventListener('submit', function(e) {
        e.preventDefault(); // 阻止默认的页面刷新

        // 收集表单数据
        const formData = new URLSearchParams(new FormData(this));

        // 向后端发送 POST 请求
        fetch('${pageContext.request.contextPath}/dashboard', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: formData
        })
            .then(response => response.json())
            .then(data => {
                // 渲染成功提示
                const msgBox = document.getElementById('msgBox');
                msgBox.innerHTML = `<div class="alert alert-success py-2">${data.msg}</div>`;

                // 3秒后自动消失
                setTimeout(() => { msgBox.innerHTML = ''; }, 3000);
            })
            .catch(error => {
                document.getElementById('msgBox').innerHTML = `<div class="alert alert-danger py-2">保存失败，请检查控制台</div>`;
            });
    });
</script>
</body>
</html>