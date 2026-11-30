package com.smartdevice.entity;

import java.util.Date;

/**
 * 设备实体类：与 device 表一一对应，作为各层之间传递数据的载体
 */
public class Device {
    private Integer id;
    private String code;       // 设备编号
    private String name;       // 设备名称
    private String type;       // 设备类型
    private String location;   // 安装位置
    private String status;     // 在线 / 离线
    private Date createTime;   // 登记时间
    private String updateBy;   // 最后修改人（状态变更留痕）
    private Date updateTime;   // 最后修改时间

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}
