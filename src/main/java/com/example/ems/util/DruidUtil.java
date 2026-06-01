package com.example.ems.util;

import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.druid.pool.DruidDataSourceFactory;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DruidUtil {

    private static DruidDataSource dataSource;

    static {
        try {
            Properties prop = new Properties();

            // 直接用文件路径读取，绕过classpath
            String path = "D:/EmployeeManagementSystem/src/main/resources/druid.properties";
            FileInputStream fis = new FileInputStream(path);
            prop.load(fis);
            fis.close();

            System.out.println("成功加载: " + path);

            dataSource = (DruidDataSource) DruidDataSourceFactory.createDataSource(prop);
            System.out.println("Druid连接池初始化成功");

        } catch (Exception e) {
            System.err.println("初始化失败！");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}