package com.smartdevice.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * 数据库连接工具类：负责加载驱动、获取连接与统一释放资源。
 *
 * 加固说明（实验七）：数据库地址、账号、口令优先读取环境变量
 * DB_URL / DB_USER / DB_PASSWORD；环境变量未配置时回退到本机教学默认值，
 * 保证演示环境可直接运行。生产环境应通过环境变量注入，不要把真实口令提交进仓库。
 */
public class DBUtil {

    // 本机教学演示默认值，仅在未设置对应环境变量时使用
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/javaee_lab4?useSSL=false"
                    + "&allowPublicKeyRetrieval=true&characterEncoding=utf8"
                    + "&serverTimezone=Asia/Shanghai";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "700897";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    // 优先取环境变量，空串视为未配置，回退默认值
    private static final String URL = envOr("DB_URL", DEFAULT_URL);
    private static final String USER = envOr("DB_USER", DEFAULT_USER);
    private static final String PASSWORD = envOr("DB_PASSWORD", DEFAULT_PASSWORD);

    static {
        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * 读取环境变量；未配置或为空白时返回回退默认值
     */
    private static String envOr(String key, String fallback) {
        String value = System.getenv(key);
        return (value == null || value.trim().isEmpty()) ? fallback : value.trim();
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
