package com.smartdevice.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * 数据库连接工具类：负责加载驱动、获取连接与统一释放资源
 */
public class DBUtil {
    private static final String URL =
            "jdbc:mysql://localhost:3306/javaee_lab4?useSSL=false"
                    + "&allowPublicKeyRetrieval=true&characterEncoding=utf8"
                    + "&serverTimezone=Asia/Shanghai";
    private static final String USER = "root";
    private static final String PASSWORD = "700897";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    static {
        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取数据库连接
     */
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * 关闭查询用到的资源（Connection、PreparedStatement、ResultSet）
     */
    public static void close(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (pstmt != null) {
                pstmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 关闭增删改用到的资源（Connection、PreparedStatement）
     */
    public static void close(Connection conn, PreparedStatement pstmt) {
        close(conn, pstmt, null);
    }
}
