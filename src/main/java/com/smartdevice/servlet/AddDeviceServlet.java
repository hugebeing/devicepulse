package com.smartdevice.servlet;

import com.smartdevice.entity.Device;
import com.smartdevice.service.DeviceService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 控制器：接收新增设备表单，调用 Service 完成校验与入库，成功后重定向回列表。
 * 校验不通过（编号重复/必填为空）时回显表单并提示原因。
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

        // 操作人取自登录会话，用于新增留痕
        HttpSession session = request.getSession(false);
        String operator = session == null ? "匿名" : (String) session.getAttribute("loginUser");

        try {
            boolean ok = deviceService.addDevice(device, operator);
            if (ok) {
                response.sendRedirect(request.getContextPath() + "/device/list");
            } else {
                request.setAttribute("msg", "新增失败，请检查输入后重试");
                request.getRequestDispatcher("/addDevice.jsp").forward(request, response);
            }
        } catch (IllegalArgumentException biz) {
            // 业务校验失败：回显表单并展示中文原因
            request.setAttribute("msg", biz.getMessage());
            request.getRequestDispatcher("/addDevice.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("<h3>新增设备失败：" + e.getMessage() + "</h3>");
        }
    }
}
