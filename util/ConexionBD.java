package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL =
    "jdbc:mysql://localhost:3306/cybersecuritydb";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection conectar() {

        try {

            Connection cn = DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
            );

            return cn;

        } catch (Exception e) {

            System.out.println("Error conexion");
            return null;
        }
    }
}