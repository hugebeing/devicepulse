<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>设备监控登录</title>
  <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.3.0/css/bootstrap.min.css" rel="stylesheet">
  <style>body { background: #f0f2f5; display: flex; justify-content: center; align-items: center; height: 100vh; }</style>
</head>
<body>
<div class="card shadow p-4" style="width: 350px;">
  <h3 class="text-center mb-4">⚙️ 智能设备监控后台</h3>
  <form action="${pageContext.request.contextPath}/login" method="post">
    <div class="mb-3"><input type="text" name="username" class="form-control" placeholder="账号 (admin)" required></div>
    <div class="mb-3"><input type="password" name="password" class="form-control" placeholder="密码 (123456)" required></div>
    <button type="submit" class="btn btn-primary w-100">登 录</button>
  </form>
  <p class="text-muted text-center mt-3" style="font-size:12px;">测试账号: admin / 123456</p>
</div>
</body>
</html>