package com.smartdevice.servlet;

import com.smartdevice.entity.Device;
import com.smartdevice.service.DeviceService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 控制器：数据总览页。查询设备表真实记录，统计总数、在线数、离线数后转发到页面。
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private DeviceService deviceService = new DeviceService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Device> list = deviceService.findAllDevice();
            int total = list.size();
            long online = list.stream().filter(d -> "在线".equals(d.getStatus())).count();
            long offline = total - online;
            request.setAttribute("total", total);
            request.setAttribute("online", online);
            request.setAttribute("offline", offline);
            request.getRequestDispatcher("/WEB-INF/dashboard.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("<h3>加载数据总览失败：" + e.getMessage() + "</h3>");
        }
    }
}
