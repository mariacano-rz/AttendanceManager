package model;

import database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AttendanceManager {

    public boolean registrarEntrada(String nombre) {

        String verificarSql = """
                SELECT * FROM asistencia
                WHERE nombre = ? AND hora_salida IS NULL
                """;

        String insertarSql = """
                INSERT INTO asistencia(nombre, hora_entrada)
                VALUES(?, NOW())
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement verificarStmt = connection.prepareStatement(verificarSql)) {

            verificarStmt.setString(1, nombre);

            ResultSet resultSet = verificarStmt.executeQuery();

            if (resultSet.next()) {
                return false;
            }

            try (PreparedStatement insertarStmt = connection.prepareStatement(insertarSql)) {

                insertarStmt.setString(1, nombre);

                insertarStmt.executeUpdate();

                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean registrarSalida(String nombre) {

        String verificarSql = """
                SELECT * FROM asistencia
                WHERE nombre = ? AND hora_salida IS NULL
                """;

        String actualizarSql = """
                UPDATE asistencia
                SET hora_salida = NOW()
                WHERE nombre = ? AND hora_salida IS NULL
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement verificarStmt = connection.prepareStatement(verificarSql)) {

            verificarStmt.setString(1, nombre);

            ResultSet resultSet = verificarStmt.executeQuery();

            if (!resultSet.next()) {
                return false;
            }

            try (PreparedStatement actualizarStmt = connection.prepareStatement(actualizarSql)) {

                actualizarStmt.setString(1, nombre);

                actualizarStmt.executeUpdate();

                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}