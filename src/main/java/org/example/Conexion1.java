package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion1 {
    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/mi_base";
        String user = "root";
        String password = "amarillo07";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("✅ Conexión exitosa a MariaDB!");

            Statement stmt = conn.createStatement();

            String createTable = """
                CREATE TABLE IF NOT EXISTS usuarios (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nombre VARCHAR(100),
                    correo VARCHAR(100)
                )
                """;
            stmt.executeUpdate(createTable);

            String insert = "INSERT INTO usuarios (nombre, correo) VALUES ('Bryan', 'bryan@email.com')";
            stmt.executeUpdate(insert);

            ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios");

            System.out.println("\n📋 Lista de usuarios en la base de datos:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                System.out.println(id + " | " + nombre + " | " + correo);
            }

        } catch (SQLException e) {
            System.out.println(" Error al conectar o ejecutar la base de datos");
            e.printStackTrace();
        }
    }
}

