<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>设备监控登录</title>
    <style>
        body { background: #f0f2f5; font-family: "Microsoft YaHei", sans-serif;
               display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .card { width: 340px; background: #fff; border-radius: 8px; padding: 30px;
                box-shadow: 0 2px 12px rgba(0,0,0,.12); }
        h3 { text-align: center; margin: 0 0 20px; }
        .field { margin-bottom: 16px; }
        .field label { display: block; font-size: 14px; margin-bottom: 6px; }
        .field input { width: 100%; box-sizing: border-box; padding: 8px 10px;
                       border: 1px solid #ccc; border-radius: 4px; }
        button { width: 100%; padding: 10px; background: #0d6efd; color: #fff;
                 border: none; border-radius: 4px; cursor: pointer; font-size: 15px; }
        .msg { color: red; font-size: 13px; text-align: center; margin-bottom: 10px; }
        .tip { color: #888; font-size: 12px; text-align: center; margin-top: 14px; }
    </style>
</head>
<body>
<div class="card">
    <h3>智能设备监控后台</h3>
    <c:if test="${not empty msg}">
        <p class="msg">${msg}</p>
    </c:if>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="field">
            <label>账号</label>
            <input type="text" name="username" placeholder="admin" required>
        </div>
        <div class="field">
            <label>密码</label>
            <input type="password" name="password" placeholder="123456" required>
        </div>
        <button type="submit">登 录</button>
    </form>
    <p class="tip">测试账号：admin / 123456</p>
</div>
</body>
</html>
