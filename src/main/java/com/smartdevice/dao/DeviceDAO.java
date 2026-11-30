package com.smartdevice.dao;

import com.smartdevice.entity.Device;
import com.smartdevice.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * 设备数据访问层：封装设备的增、删、改、查 JDBC 操作。
 * 所有 SQL 均使用 PreparedStatement 占位符，避免字符串拼接导致的 SQL 注入风险。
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
            String sql = "select id, code, name, type, location, status, create_time, update_by, update_time "
                    + "from device order by id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    /**
     * 按主键 id 查询一条设备记录，不存在时返回 null
     */
    public Device findById(Integer id) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "select id, code, name, type, location, status, create_time, update_by, update_time "
                    + "from device where id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
            return null;
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 统计使用某编号的设备数量（编号全局唯一校验用）。
     *
     * @param code      待校验的设备编号
     * @param excludeId 编辑场景下需要排除的当前记录 id；新增场景传 null 表示不排除
     * @return 编号被占用的记录条数，>0 即编号重复
     */
    public int countByCode(String code, Integer excludeId) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql;
            if (excludeId == null) {
                sql = "select count(*) from device where code = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, code);
            } else {
                sql = "select count(*) from device where code = ? and id <> ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, code);
                pstmt.setInt(2, excludeId);
            }
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 新增一台设备，返回受影响行数
     */
    public int insert(Device device) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "insert device(code, name, type, location, status, update_by) values (?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, device.getCode());
            pstmt.setString(2, device.getName());
            pstmt.setString(3, device.getType());
            pstmt.setString(4, device.getLocation());
            pstmt.setString(5, device.getStatus());
            pstmt.setString(6, device.getUpdateBy());
            return pstmt.executeUpdate();
        } finally {
            DBUtil.close(conn, pstmt);
        }
    }

    /**
     * 更新一台设备的基础信息与状态，并记录最后修改人；修改时间由数据库当前时间生成。
     *
     * @return 受影响行数
     */
    public int update(Device device) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "update device set code = ?, name = ?, type = ?, location = ?, status = ?, "
                    + "update_by = ?, update_time = now() where id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, device.getCode());
            pstmt.setString(2, device.getName());
            pstmt.setString(3, device.getType());
            pstmt.setString(4, device.getLocation());
            pstmt.setString(5, device.getStatus());
            pstmt.setString(6, device.getUpdateBy());
            pstmt.setInt(7, device.getId());
            return pstmt.executeUpdate();
        } finally {
            DBUtil.close(conn, pstmt);
        }
    }

    /**
     * 将结果集当前行映射为 Device 对象，避免重复拼装
     */
    private Device mapRow(ResultSet rs) throws Exception {
        Device d = new Device();
        d.setId(rs.getInt("id"));
        d.setCode(rs.getString("code"));
        d.setName(rs.getString("name"));
        d.setType(rs.getString("type"));
        d.setLocation(rs.getString("location"));
        d.setStatus(rs.getString("status"));
        d.setCreateTime(rs.getTimestamp("create_time"));
        d.setUpdateBy(rs.getString("update_by"));
        d.setUpdateTime(rs.getTimestamp("update_time"));
        return d;
    }
}
