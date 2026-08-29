package com.changzhi.spring04_datasource;

/**
 * 自定义数据源类，模拟真实开发中的 DataSource 配置
 */
public class MyDataSource {
    // 数据库连接的四个核心要素
    private String driver;
    private String url;
    private String username;
    private String password;

    // --- Setter 方法 (Spring 注入的关键) ---

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // --- 业务方法 (模拟获取连接) ---
    public void getConnection() {
        System.out.println("正在尝试连接数据库...");
        System.out.println("驱动: " + driver);
        System.out.println("地址: " + url);
        System.out.println("用户: " + username);
        System.out.println("密码: " + password);
        System.out.println("连接成功！(模拟)");
    }
}
