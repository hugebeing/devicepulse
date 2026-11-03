package com.smartdevice;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 转发到独立的 JSP 视图
        req.getRequestDispatcher("/WEB-INF/dashboard.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 接收前端传来的参数（模拟保存）
        req.setCharacterEncoding("UTF-8");
        String temp = req.getParameter("tempThreshold");
        String humi = req.getParameter("humiThreshold");

        // 这里你可以把参数存入数据库或全局变量
        System.out.println("收到参数保存请求：温度=" + temp + "，湿度=" + humi);

        // 为了演示，我们只返回成功提示
        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write("{\"status\":\"success\", \"msg\":\"参数已成功保存到服务器！\"}");
    }
}