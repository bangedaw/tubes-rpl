package com.mycompany.app.Back.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PelangganDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public PelangganDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS pelanggan(
                    idPelanggan       INTEGER PRIMARY KEY AUTOINCREMENT,
                    namaPelanggan     TEXT NOT NULL,
                    passwordPelanggan TEXT NOT NULL,
                    coorX             REAL,
                    coorY             REAL,
                    saldoPelanggan    INTEGER NOT NULL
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

    private Pelanggan SQLToPelanggan(ResultSet res) throws SQLException {
        int idPelanggan = res.getInt("idPelanggan");
        String namaPelanggan = res.getString("namaPelanggan");
        String passwordPelanggan = res.getString("passwordPelanggan");
        double coorX = res.getDouble("coorX");
        double coorY = res.getDouble("coorY");
        int saldoPelanggan = res.getInt("saldoPelanggan");

        return new Pelanggan(idPelanggan, namaPelanggan, passwordPelanggan, coorX, coorY, saldoPelanggan);
    }

    public Pelanggan createPelanggan(String namaPelanggan, String passwordPelanggan, double coorX, double coorY, int saldoPelanggan) {
        String command = "INSERT INTO pelanggan(namaPelanggan, passwordPelanggan, coorX, coorY, saldoPelanggan) VALUES (?, ?, ?, ?, ?)";

        Pelanggan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setString(1, namaPelanggan);
            input.setString(2, passwordPelanggan);
            input.setDouble(3, coorX);
            input.setDouble(4, coorY);
            input.setInt(5, saldoPelanggan);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Pelanggan(id, namaPelanggan, passwordPelanggan, coorX, coorY, saldoPelanggan);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deletePelanggan(int idPelanggan) {
        String command = "DELETE FROM pelanggan WHERE idPelanggan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPelanggan);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editPelanggan(Pelanggan pelanggan) {
        String command = "UPDATE pelanggan SET namaPelanggan = ?, passwordPelanggan = ?, coorX = ?, coorY = ?, saldoPelanggan = ? WHERE idPelanggan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, pelanggan.getNamaPelanggan());
            input.setString(2, pelanggan.getPasswordPelanggan());
            input.setDouble(3, pelanggan.getCoorX());
            input.setDouble(4, pelanggan.getCoorY());
            input.setInt(5, pelanggan.getSaldoPelanggan());
            input.setInt(6, pelanggan.getIdPelanggan());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Pelanggan searchPelangganByID(int id) {
        String command = "SELECT * FROM pelanggan WHERE idPelanggan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, id);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToPelanggan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Pelanggan searchPelangganByName(String namaPelanggan) {
        String command = "SELECT * FROM pelanggan WHERE namaPelanggan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, namaPelanggan);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToPelanggan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Pelanggan> getAllPelanggan() {
        String command = "SELECT * FROM pelanggan";
        List<Pelanggan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToPelanggan(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }
}
