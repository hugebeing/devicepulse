package com.smartdevice.dao;

import com.smartdevice.entity.Device;
import com.smartdevice.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * 设备数据访问层：封装设备列表查询与新增两条 JDBC 操作
 */
public class DeviceDAO {

    /**
     * 查询全部设备，按 id 升序
     */
    public List<Device> findAll() throws Exception {
        List<Device> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "select id, code, name, type, location, status, create_time "
                    + "from device order by id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Device d = new Device();
                d.setId(rs.getInt("id"));
                d.setCode(rs.getString("code"));
                d.setName(rs.getString("name"));
                d.setType(rs.getString("type"));
                d.setLocation(rs.getString("location"));
                d.setStatus(rs.getString("status"));
                d.setCreateTime(rs.getTimestamp("create_time"));
                list.add(d);
            }
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    /**
     * 新增一台设备，返回受影响行数
     */
    public int insert(Device device) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "insert device(code, name, type, location, status) values (?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, device.getCode());
            pstmt.setString(2, device.getName());
            pstmt.setString(3, device.getType());
            pstmt.setString(4, device.getLocation());
            pstmt.setString(5, device.getStatus());
            return pstmt.executeUpdate();
        } finally {
            DBUtil.close(conn, pstmt);
        }
    }
}
