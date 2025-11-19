package com.mycompany.app.Back;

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
                    idPenjual      INTEGER PRIMARY KEY AUTOINCREMENT,
                    namaPenjual    TEXT NOT NULL,
                    passwordPenjual TEXT NOT NULL,
                    statusPenjual  INTEGER,
                    postPenjual    INTEGER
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
        int postPenjual = res.getInt("postPenjual");

        return new Penjual(idPenjual, namaPenjual, passwordPenjual, statusPenjual, postPenjual);
    }

    public Penjual createPenjual(String namaPenjual, String passwordPenjual, int statusPenjual, int postPenjual) {
        String command = "INSERT INTO penjual(namaPenjual, passwordPenjual, statusPenjual, postPenjual) VALUES (?, ?, ?, ?)";

        Penjual temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setString(1, namaPenjual);
            input.setString(2, passwordPenjual);
            input.setInt(3, statusPenjual);
            input.setInt(4, postPenjual);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Penjual(id, namaPenjual, passwordPenjual, statusPenjual, postPenjual);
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
        String command = "UPDATE penjual SET namaPenjual = ?, passwordPenjual = ?, statusPenjual = ?, postPenjual = ? WHERE idPenjual = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, penjual.getNamaPenjual());
            input.setString(2, penjual.getPasswordPenjual());
            input.setInt(3, penjual.getStatusPenjual());
            input.setInt(4, penjual.getPostPenjual());
            input.setInt(5, penjual.getIDPenjual());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Penjual searchPenjualByID(int id) {
        String command = "SELECT idPenjual, namaPenjual, passwordPenjual, statusPenjual, postPenjual FROM penjual WHERE idPenjual = ?";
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
        String command = "SELECT idPenjual, namaPenjual, passwordPenjual, statusPenjual, postPenjual FROM penjual WHERE namaPenjual = ?";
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

    public List<Penjual> getAllPenjual() {
        String command = "SELECT idPenjual, namaPenjual, passwordPenjual, statusPenjual, postPenjual FROM penjual";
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
