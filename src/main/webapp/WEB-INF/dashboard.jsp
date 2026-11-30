<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>数据总览</title>
    <style>
        body { font-family: "Microsoft YaHei", sans-serif; margin: 0; background: #f8f9fa; }
        .side { width: 230px; background: #212529; color: #fff; height: 100vh; padding-top: 20px;
                float: left; }
        .side h4 { text-align: center; margin-bottom: 26px; }
        .side a { color: #adb5bd; display: block; padding: 13px 20px; text-decoration: none; }
        .side a:hover { background: #0d6efd; color: #fff; }
        .content { margin-left: 230px; padding: 30px; }
        .cards { display: flex; gap: 20px; }
        .card { flex: 1; border-radius: 8px; padding: 20px; color: #fff; }
        .bg-primary { background: #0d6efd; }
        .bg-success { background: #198754; }
        .bg-danger { background: #dc354c; }
    </style>
</head>
<body>
<div class="side">
    <h4>监控后台</h4>
    <a href="${pageContext.request.contextPath}/dashboard">数据总览</a>
    <a href="${pageContext.request.contextPath}/device/list">设备列表</a>
    <a href="${pageContext.request.contextPath}/addDevice.jsp">登记新增设备</a>
    <a href="${pageContext.request.contextPath}/logout" style="color:#ff6b6b; margin-top:40px;">退出登录</a>
</div>
<div class="content">
    <h3>数据总览（当前登录：${sessionScope.loginUser}）</h3>
    <div class="cards">
        <div class="card bg-primary"><h5>设备总数</h5><h2>${total} 台</h2></div>
        <div class="card bg-success"><h5>在线设备</h5><h2>${online} 台</h2></div>
        <div class="card bg-danger"><h5>离线设备</h5><h2>${offline} 台</h2></div>
    </div>
    <p style="margin-top:24px;color:#666;">说明：以上统计基于 device 表实时计算，离线设备即为当前需关注的告警项。</p>
</div>
</body>
</html>
