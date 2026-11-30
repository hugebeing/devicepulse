<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>新增设备</title>
    <style>
        body { font-family: "Microsoft YaHei", sans-serif; background: #f8f9fa; margin: 0; }
        .top { background: #212529; color: #fff; padding: 14px 24px; }
        .top a { color: #adb5bd; text-decoration: none; }
        .wrap { width: 420px; margin: 30px auto; background: #fff; padding: 24px;
                border-radius: 8px; box-shadow: 0 2px 12px rgba(0,0,0,.1); }
        .field { margin-bottom: 16px; }
        .field label { display: block; font-size: 14px; margin-bottom: 6px; }
        .field input, .field select { width: 100%; box-sizing: border-box; padding: 8px 10px;
                                      border: 1px solid #ccc; border-radius: 4px; }
        button { width: 100%; padding: 10px; background: #0d6efd; color: #fff;
                 border: none; border-radius: 4px; cursor: pointer; }
        .msg { color: red; font-size: 13px; margin-bottom: 10px; }
    </style>
</head>
<body>
<div class="top">
    <strong>智能设备监控后台</strong>
    &nbsp;&nbsp;<a href="${pageContext.request.contextPath}/device/list">返回设备列表</a>
</div>
<div class="wrap">
    <h3>登记新增设备</h3>
    <c:if test="${not empty msg}">
        <p class="msg">${msg}</p>
    </c:if>
    <form action="${pageContext.request.contextPath}/device/add" method="post">
        <div class="field">
            <label>设备编号</label>
            <input type="text" name="code" placeholder="DEV-003" required>
        </div>
        <div class="field">
            <label>设备名称</label>
            <input type="text" name="name" placeholder="设备名称" required>
        </div>
        <div class="field">
            <label>设备类型</label>
            <input type="text" name="type" placeholder="传感器 / 安防设备 / 控制器">
        </div>
        <div class="field">
            <label>安装位置</label>
            <input type="text" name="location" placeholder="安装位置">
        </div>
        <div class="field">
            <label>状态</label>
            <select name="status">
                <option value="在线">在线</option>
                <option value="离线" selected>离线</option>
            </select>
        </div>
        <button type="submit">提交新增</button>
    </form>
</div>
</body>
</html>
