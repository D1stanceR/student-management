package com.student.management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/student_management";
    private static final String USER = "root";
    private static final String PASSWORD = "你的密码"; // 修改为你的MySQL密码

    private static Connection connection = null;

    // 获取数据库连接
    public static Connection getConnection() {
        if (connection == null) {
            try {
                // 加载驱动
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("数据库连接成功！");
            } catch (ClassNotFoundException | SQLException e) {
                System.err.println("数据库连接失败: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return connection;
    }

    // 关闭数据库连接
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("数据库连接已关闭！");
            } catch (SQLException e) {
                System.err.println("关闭数据库连接失败: " + e.getMessage());
            }
        }
    }
}