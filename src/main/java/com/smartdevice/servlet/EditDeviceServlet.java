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
 * 控制器：设备编辑。
 * GET 按 id 回显当前记录；POST 接收修改后的表单，调用 Service 校验并更新，
 * 更新时记录最后修改人。业务规则（编号唯一、留痕）在 Service 层执行。
 */
@WebServlet("/device/edit")
public class EditDeviceServlet extends HttpServlet {
    private DeviceService deviceService = new DeviceService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer id = parseId(request.getParameter("id"));
        try {
            Device device = id == null ? null : deviceService.findDeviceById(id);
            if (device == null) {
                response.sendRedirect(request.getContextPath() + "/device/list");
                return;
            }
            request.setAttribute("device", device);
            request.getRequestDispatcher("/editDevice.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("<h3>打开编辑页失败：" + e.getMessage() + "</h3>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer id = parseId(request.getParameter("id"));
        String code = request.getParameter("code");
        String name = request.getParameter("name");
        String type = request.getParameter("type");
        String location = request.getParameter("location");
        String status = request.getParameter("status");

        Device device = new Device();
        device.setId(id);
        device.setCode(code);
        device.setName(name);
        device.setType(type);
        device.setLocation(location);
        device.setStatus(status == null || status.trim().length() == 0 ? "离线" : status);

        HttpSession session = request.getSession(false);
        String operator = session == null ? "匿名" : (String) session.getAttribute("loginUser");

        try {
            boolean ok = deviceService.updateDevice(device, operator);
            if (ok) {
                response.sendRedirect(request.getContextPath() + "/device/list");
            } else {
                request.setAttribute("msg", "更新失败，请检查输入后重试");
                request.setAttribute("device", device);
                request.getRequestDispatcher("/editDevice.jsp").forward(request, response);
            }
        } catch (IllegalArgumentException biz) {
            request.setAttribute("msg", biz.getMessage());
            request.setAttribute("device", device);
            request.getRequestDispatcher("/editDevice.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("<h3>更新设备失败：" + e.getMessage() + "</h3>");
        }
    }

    /**
     * 将前端传入的 id 解析为整数，非法时返回 null
     */
    private Integer parseId(String raw) {
        if (raw == null || raw.trim().length() == 0) {
            return null;
        }
        try {
            return Integer.valueOf(raw.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
