<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>设备列表</title>
    <style>
        body { font-family: "Microsoft YaHei", sans-serif; margin: 0; background: #f8f9fa; }
        .top { background: #212529; color: #fff; padding: 14px 24px; display: flex;
               justify-content: space-between; align-items: center; }
        .top a { color: #adb5bd; margin-left: 16px; text-decoration: none; }
        .wrap { padding: 24px; }
        table { border-collapse: collapse; width: 100%; background: #fff; }
        th, td { border: 1px solid #dee2e6; padding: 8px 12px; }
        th { background: #343a40; color: #fff; }
        .online { color: #198754; }
        .offline { color: #dc354c; }
        .add { display: inline-block; margin-bottom: 14px; padding: 8px 14px;
               background: #0d6efd; color: #fff; text-decoration: none; border-radius: 4px; }
        .edit { color: #0d6efd; text-decoration: none; }
    </style>
</head>
<body>
<div class="top">
    <strong>智能设备监控后台</strong>
    <span>
        当前登录：${sessionScope.loginUser}
        <a href="${pageContext.request.contextPath}/dashboard">数据总览</a>
        <a href="${pageContext.request.contextPath}/logout">注销</a>
    </span>
</div>
<div class="wrap">
    <h3>设备列表</h3>
    <a class="add" href="${pageContext.request.contextPath}/addDevice.jsp">登记新增设备</a>
    <table>
        <tr>
            <th>设备ID</th>
            <th>编号</th>
            <th>名称</th>
            <th>类型</th>
            <th>位置</th>
            <th>状态</th>
            <th>登记时间</th>
            <th>最近修改人</th>
            <th>最近修改时间</th>
            <th>操作</th>
        </tr>
        <c:if test="${empty deviceList}">
            <tr><td colspan="10">暂无设备记录</td></tr>
        </c:if>
        <c:forEach var="d" items="${deviceList}">
            <tr>
                <td>${d.id}</td>
                <td>${d.code}</td>
                <td>${d.name}</td>
                <td>${d.type}</td>
                <td>${d.location}</td>
                <td>
                    <c:choose>
                        <c:when test="${d.status == '在线'}"><span class="online">在线</span></c:when>
                        <c:otherwise><span class="offline">离线</span></c:otherwise>
                    </c:choose>
                </td>
                <td>${d.createTime}</td>
                <td>${d.updateBy == null ? '—' : d.updateBy}</td>
                <td>${d.updateTime == null ? '—' : d.updateTime}</td>
                <td><a class="edit" href="${pageContext.request.contextPath}/device/edit?id=${d.id}">编辑</a></td>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>
