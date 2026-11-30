package com.smartdevice.servlet;

import com.smartdevice.entity.Device;
import com.smartdevice.service.DeviceService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 控制器：接收新增设备表单，调用 Service 入库，成功后重定向回列表
 */
@WebServlet("/device/add")
public class AddDeviceServlet extends HttpServlet {
    private DeviceService deviceService = new DeviceService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 编码已由 EncodingFilter 统一处理，Servlet 内不再重复设置
        String code = request.getParameter("code");
        String name = request.getParameter("name");
        String type = request.getParameter("type");
        String location = request.getParameter("location");
        String status = request.getParameter("status");

        Device device = new Device();
        device.setCode(code);
        device.setName(name);
        device.setType(type);
        device.setLocation(location);
        device.setStatus(status == null || status.trim().length() == 0 ? "离线" : status);

        try {
            boolean ok = deviceService.addDevice(device);
            if (ok) {
                response.sendRedirect(request.getContextPath() + "/device/list");
            } else {
                request.setAttribute("msg", "设备编号或名称不能为空，新增失败");
                request.getRequestDispatcher("/addDevice.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("<h3>新增设备失败：" + e.getMessage() + "</h3>");
        }
    }
}
