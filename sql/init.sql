-- SmartDeviceMonitor 数据库初始化脚本（MySQL 8，JavaEE8 / Tomcat 9）
CREATE DATABASE IF NOT EXISTS javaee_lab4 DEFAULT CHARACTER SET utf8mb4;
USE javaee_lab4;

CREATE TABLE IF NOT EXISTS device (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    code        VARCHAR(32) NOT NULL COMMENT '设备编号（全局唯一）',
    name        VARCHAR(64) NOT NULL COMMENT '设备名称',
    type        VARCHAR(32) COMMENT '设备类型',
    location    VARCHAR(64) COMMENT '安装位置',
    status      VARCHAR(16) DEFAULT '离线' COMMENT '在线 / 离线',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '登记时间',
    update_by   VARCHAR(32) COMMENT '最后修改人（状态变更留痕）',
    update_time DATETIME COMMENT '最后修改时间',
    UNIQUE KEY uk_device_code (code)
);

INSERT INTO device(code, name, type, location, status) VALUES
('DEV-001', '车间温湿度计', '传感器', '一号车间', '在线'),
('DEV-002', '一号门禁控制器', '安防设备', '正门', '离线');
