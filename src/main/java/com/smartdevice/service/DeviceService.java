package com.smartdevice.service;

import com.smartdevice.dao.DeviceDAO;
import com.smartdevice.entity.Device;

import java.util.List;

/**
 * 业务层：调用 DAO 完成业务校验与业务处理。
 * 包含两条真实业务规则：
 * 1. 设备编号全局唯一（新增、编辑均查重，编辑时排除自身）；
 * 2. 设备信息/状态变更必须记录最后修改人与修改时间（留痕）。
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
     * 按 id 查询设备，不存在时返回 null
     */
    public Device findDeviceById(Integer id) throws Exception {
        if (id == null) {
            return null;
        }
        return deviceDAO.findById(id);
    }

    /**
     * 新增设备：先做非空与编号唯一校验，通过后入库，并记录登记人。
     *
     * @param device   待入库设备
     * @param operator 当前登录用户（写入 update_by 留痕）
     * @return 新增成功返回 true
     * @throws IllegalArgumentException 校验不通过时抛出，message 为可直接回显的中文原因
     */
    public boolean addDevice(Device device, String operator) throws Exception {
        String code = trim(device.getCode());
        String name = trim(device.getName());
        if (code.length() == 0 || name.length() == 0) {
            throw new IllegalArgumentException("设备编号与名称不能为空");
        }
        // 业务规则：编号全局唯一
        if (deviceDAO.countByCode(code, null) > 0) {
            throw new IllegalArgumentException("设备编号【" + code + "】已存在，编号不可重复");
        }
        device.setCode(code);
        device.setName(name);
        device.setUpdateBy(operator);
        int rows = deviceDAO.insert(device);
        return rows > 0;
    }

    /**
     * 更新设备：校验非空、编号唯一（排除自身），通过后更新并记录修改人。
     *
     * @param device   待更新设备（id 必填）
     * @param operator 当前登录用户（写入 update_by 留痕）
     * @return 更新成功返回 true
     * @throws IllegalArgumentException 校验不通过或记录不存在时抛出
     */
    public boolean updateDevice(Device device, String operator) throws Exception {
        if (device.getId() == null) {
            throw new IllegalArgumentException("缺少设备 id，无法编辑");
        }
        Device exist = deviceDAO.findById(device.getId());
        if (exist == null) {
            throw new IllegalArgumentException("待编辑的设备记录不存在");
        }
        String code = trim(device.getCode());
        String name = trim(device.getName());
        if (code.length() == 0 || name.length() == 0) {
            throw new IllegalArgumentException("设备编号与名称不能为空");
        }
        // 业务规则：编号全局唯一，编辑时排除当前记录自身
        if (deviceDAO.countByCode(code, device.getId()) > 0) {
            throw new IllegalArgumentException("设备编号【" + code + "】已被其他设备占用");
        }
        device.setCode(code);
        device.setName(name);
        device.setUpdateBy(operator);
        int rows = deviceDAO.update(device);
        return rows > 0;
    }

    /**
     * 统计在线设备数量（供总览页使用）
     */
    public long countOnline() throws Exception {
        return deviceDAO.findAll().stream()
                .filter(d -> "在线".equals(d.getStatus()))
                .count();
    }

    /**
     * 去除首尾空格，null 按空串处理
     */
    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
