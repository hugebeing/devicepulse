package com.smartdevice.servlet;

import com.smartdevice.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * 健康检查控制器（实验七加固）：未登录即可访问，用于部署后探活。
 * 尝试获取数据库连接并统计设备数量：连通返回 200 与 UP 文本，失败返回 503 与 DOWN 文本。
 */
@WebServlet("/health")
public class HealthServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/plain;charset=utf-8");
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement("select count(*) from device");
            rs = pstmt.executeQuery();
            int count = rs.next() ? rs.getInt(1) : 0;
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("UP - database connected, device count = " + count);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            response.getWriter().write("DOWN - " + e.getMessage());
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
    }
}
