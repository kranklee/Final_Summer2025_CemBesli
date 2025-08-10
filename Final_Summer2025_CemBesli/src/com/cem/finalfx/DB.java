package com.cem.finalfx;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
	private static final String URL = "jdbc:mysql://localhost:3306/final_fx?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";   // kendi ayarına göre değiştir
    private static final String PASS = "Cemkanada.1";   // kendi ayarına göre değiştir
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
