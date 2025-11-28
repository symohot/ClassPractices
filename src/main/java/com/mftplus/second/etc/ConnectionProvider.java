package com.mftplus.second.etc;

import lombok.SneakyThrows;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionProvider {
    @SneakyThrows
    public static Connection cp() {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/auth", "root", "123456789");
    }
}
