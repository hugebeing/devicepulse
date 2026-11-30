package com.smartdevice.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录控制器：GET 展示登录页，POST 校验账号密码，成功后写入 Session
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // 演示用固定账号（真实项目应存入数据库并加密校验）
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PWD = "123456";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (ADMIN_USER.equals(username) && ADMIN_PWD.equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("loginUser", username);
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            request.setAttribute("msg", "账号或密码错误");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
