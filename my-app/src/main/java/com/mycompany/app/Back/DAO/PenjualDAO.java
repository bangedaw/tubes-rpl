package com.mycompany.app.Back.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PenjualDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public PenjualDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS penjual(
                    idPenjual       INTEGER PRIMARY KEY AUTOINCREMENT,
                    namaPenjual     TEXT NOT NULL,
                    passwordPenjual TEXT NOT NULL,
                    statusPenjual   INTEGER,
                    coorX           REAL,
                    coorY           REAL,
                    saldoPenjual    INTEGER NOT NULL
                );
                """;
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement cursor = connect.createStatement()
        ) {
            cursor.execute(command);
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Penjual SQLToPenjual(ResultSet res) throws SQLException {
        int idPenjual = res.getInt("idPenjual");
        String namaPenjual = res.getString("namaPenjual");
        String passwordPenjual = res.getString("passwordPenjual");
        int statusPenjual = res.getInt("statusPenjual");
        double coorX = res.getDouble("coorX");
        double coorY = res.getDouble("coorY");
        int saldoPenjual = res.getInt("saldoPenjual");

        return new Penjual(idPenjual, namaPenjual, passwordPenjual, statusPenjual, coorX, coorY, saldoPenjual);
    }

    public Penjual createPenjual(String namaPenjual, String passwordPenjual, int statusPenjual, double coorX, double coorY, int saldoPenjual) {
        String command = "INSERT INTO penjual(namaPenjual, passwordPenjual, statusPenjual, coorX, coorY, saldoPenjual) VALUES (?, ?, ?, ?, ?, ?)";

        Penjual temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setString(1, namaPenjual);
            input.setString(2, passwordPenjual);
            input.setInt(3, statusPenjual);
            input.setDouble(4, coorX);
            input.setDouble(5, coorY);
            input.setInt(6, saldoPenjual);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Penjual(id, namaPenjual, passwordPenjual, statusPenjual, coorX, coorY, saldoPenjual);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deletePenjual(int idPenjual) {
        String command = "DELETE FROM penjual WHERE idPenjual = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPenjual);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editPenjual(Penjual penjual) {
        String command = "UPDATE penjual SET namaPenjual = ?, passwordPenjual = ?, statusPenjual = ?, coorX = ?, coorY = ?, saldoPenjual = ? WHERE idPenjual = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, penjual.getNamaPenjual());
            input.setString(2, penjual.getPasswordPenjual());
            input.setInt(3, penjual.getStatusPenjual());
            input.setDouble(4, penjual.getCoorX());
            input.setDouble(5, penjual.getCoorY());
            input.setInt(6, penjual.getSaldoPenjual());
            input.setInt(7, penjual.getIDPenjual());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Penjual searchPenjualByID(int id) {
        String command = "SELECT * FROM penjual WHERE idPenjual = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, id);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToPenjual(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Penjual searchPenjualByName(String namaPenjual) {
        String command = "SELECT * FROM penjual WHERE namaPenjual = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, namaPenjual);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToPenjual(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Penjual> searchPenjualByPartialName(String namaPenjual) {
        String command = "SELECT * FROM penjual WHERE namaPenjual LIKE ? COLLATE NOCASE";
        List<Penjual> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, "%" + namaPenjual + "%");

            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToPenjual(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public List<Penjual> getAllPenjual() {
        String command = "SELECT * FROM penjual";
        List<Penjual> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToPenjual(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }
}
