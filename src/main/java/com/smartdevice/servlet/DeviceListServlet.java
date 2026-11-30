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
 * 控制器：查询全部设备，转发到设备列表页面
 */
@WebServlet("/device/list")
public class DeviceListServlet extends HttpServlet {
    private DeviceService deviceService = new DeviceService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Device> list = deviceService.findAllDevice();
            request.setAttribute("deviceList", list);
            request.getRequestDispatcher("/deviceList.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("<h3>查询设备列表失败：" + e.getMessage() + "</h3>");
        }
    }
}
