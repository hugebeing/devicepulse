package com.smartdevice;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 展示登录页面
        req.getRequestDispatcher("/WEB-INF/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if ("admin".equals(user) && "123456".equals(pass)) {
            resp.sendRedirect(req.getContextPath() + "/dashboard"); // 登录成功跳转
        } else {
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().write("<h3 style='color:red;text-align:center;'>账号或密码错误！<a href='/login'>返回</a></h3>");
        }
    }
}