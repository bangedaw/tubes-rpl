package com.mycompany.app.Back.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BalasanUlasanDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public BalasanUlasanDAO() {
        initTable();
    }

private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS balasanUlasan(
                    idBalasan        INTEGER PRIMARY KEY AUTOINCREMENT,
                    idPenjual        INTEGER NOT NULL,
                    idPelanggan      INTEGER NOT NULL,
                    idUlasan         INTEGER NOT NULL,
                    idPesanan        INTEGER NOT NULL,
                    namaPenjual      TEXT NOT NULL,
                    namaPelanggan    TEXT NOT NULL,
                    isiBalasan       TEXT NOT NULL,
                    tanggalBalasan   TEXT NOT NULL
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

    private BalasanUlasan SQLToBalasanUlasan(ResultSet res) throws SQLException {
        int idBalasan = res.getInt("idBalasan");
        int idPenjual = res.getInt("idPenjual");
        int idPelanggan = res.getInt("idPelanggan");
        int idUlasan = res.getInt("idUlasan");
        int idPesanan = res.getInt("idPesanan");
        String namaPenjual = res.getString("namaPenjual");
        String namaPelanggan = res.getString("namaPelanggan");
        String isiBalasan = res.getString("isiBalasan");
        String tanggalBalasan = res.getString("tanggalBalasan");

        return new BalasanUlasan(idBalasan, idPenjual, idPelanggan, idUlasan, idPesanan, namaPenjual, namaPelanggan, isiBalasan, tanggalBalasan);
    }

    public BalasanUlasan createBalasanUlasan(int idPenjual, int idPelanggan, int idUlasan, int idPesanan, String namaPenjual, String namaPelanggan, String isiBalasan, String tanggalBalasan) {

        String command = "INSERT INTO balasanUlasan(idPenjual, idPelanggan, idUlasan, idPesanan, namaPenjual, namaPelanggan, isiBalasan, tanggalBalasan) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        BalasanUlasan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPenjual);
            input.setInt(2, idPelanggan);
            input.setInt(3, idUlasan);
            input.setInt(4, idPesanan);
            input.setString(5, namaPenjual);
            input.setString(6, namaPelanggan);
            input.setString(7, isiBalasan);
            input.setString(8, tanggalBalasan);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new BalasanUlasan(id, idPenjual, idPelanggan, idUlasan, idPesanan, namaPenjual, namaPelanggan, isiBalasan, tanggalBalasan);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deleteBalasanUlasan(int idBalasan) {
        String command = "DELETE FROM balasanUlasan WHERE idBalasan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idBalasan);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editBalasanUlasan(BalasanUlasan balasan) {
        String command = "UPDATE balasanUlasan SET idPenjual = ?, idPelanggan = ?, idUlasan = ?, idPesanan = ?, namaPenjual = ?, namaPelanggan = ?, isiBalasan = ?, tanggalBalasan = ? WHERE idBalasan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, balasan.getIdPenjual());
            input.setInt(2, balasan.getIdPelanggan());
            input.setInt(3, balasan.getIdUlasan());
            input.setInt(4, balasan.getIdPesanan());
            input.setString(5, balasan.getNamaPenjual());
            input.setString(6, balasan.getNamaPelanggan());
            input.setString(7, balasan.getIsiBalasan());
            input.setString(8, balasan.getTanggalBalasan());
            input.setInt(9, balasan.getIdBalasan());
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public BalasanUlasan searchBalasanUlasanByID(int idBalasan) {
        String command = "SELECT * FROM balasanUlasan WHERE idBalasan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idBalasan);
            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToBalasanUlasan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public BalasanUlasan searchBalasanUlasanByIDPesanan(int idPesanan) {
        String command = "SELECT * FROM balasanUlasan WHERE idPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPesanan);
            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToBalasanUlasan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public BalasanUlasan searchBalasanUlasanByIDUlasan(int idUlasan) {
        String command = "SELECT * FROM balasanUlasan WHERE idUlasan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idUlasan);
            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToBalasanUlasan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<BalasanUlasan> getAllBalasanUlasan() {
        String command = "SELECT * FROM balasanUlasan";
        List<BalasanUlasan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToBalasanUlasan(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

}
