package com.smartdevice.service;

import com.smartdevice.dao.DeviceDAO;
import com.smartdevice.entity.Device;

import java.util.List;

/**
 * 业务层：调用 DAO 完成业务校验与业务处理
 */
public class DeviceService {
    private DeviceDAO deviceDAO = new DeviceDAO();

    /**
     * 查询全部设备
     */
    public List<Device> findAllDevice() throws Exception {
        return deviceDAO.findAll();
    }

    /**
     * 新增设备：校验编号与名称不能为空，校验通过后调用 DAO 入库
     */
    public boolean addDevice(Device device) throws Exception {
        String code = device.getCode();
        String name = device.getName();
        if (code == null || code.trim().length() == 0
                || name == null || name.trim().length() == 0) {
            return false;
        }
        int rows = deviceDAO.insert(device);
        return rows > 0;
    }
}
