package com.mycompany.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    // Configuración para XAMPP
    private static final String URL = "jdbc:mysql://localhost:3306/nutricion_db?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConexion() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("¡Conexión exitosa a MySQL!");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: Falta el driver de MySQL en el pom.xml");
        } catch (SQLException e) {
            System.out.println("Error de conexión SQL: " + e.getMessage());
        }
        return con;
    }

    public static void main(String[] args) {
        getConexion();
    }
}