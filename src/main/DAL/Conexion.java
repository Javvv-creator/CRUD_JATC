package main.DAL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static Connection con;

    private static final String url = "jdbc:mysql://localhost:3306/crud_db";
    private static final String user = "root";
    private static final String password = "";

    public static Connection getConexion() {

        try {

            if (con == null || con.isClosed()) {
                con = DriverManager.getConnection(url,user,password);

                System.out.println("Conexión exitosa a la base de datos.");
            }

        } catch (SQLException e) {

            System.out.println("Error de conexión: " + e.getMessage());

        }

        return con;
    }
}