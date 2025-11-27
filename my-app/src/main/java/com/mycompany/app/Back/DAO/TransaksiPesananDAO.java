package com.mycompany.app.Back.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TransaksiPesananDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public TransaksiPesananDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS transaksiPesanan(
                    idTransaksi       INTEGER PRIMARY KEY AUTOINCREMENT,
                    idPesanan         INTEGER NOT NULL,
                    tanggalTransaksi  TEXT NOT NULL,
                    metodeTransaksi   TEXT NOT NULL,
                    nominalTransaksi  INTEGER NOT NULL,
                    statusTransaksi   TEXT NOT NULL,
                    idSumber          INTEGER NOT NULL,
                    namaSumber        TEXT NOT NULL,
                    idTujuan          INTEGER NOT NULL,
                    namaTujuan        TEXT NOT NULL,
                    tipeSumber        INTEGER NOT NULL,
                    tipeTujuan        INTEGER NOT NULL,
                    jenisTransaksi    INTEGER NOT NULL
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

    private TransaksiPesanan SQLToTransaksiPesanan(ResultSet res) throws SQLException {
        int idTransaksi = res.getInt("idTransaksi");
        int idPesanan = res.getInt("idPesanan");
        String tanggalTransaksi = res.getString("tanggalTransaksi");
        String metodeTransaksi = res.getString("metodeTransaksi");
        int nominalTransaksi = res.getInt("nominalTransaksi");
        String statusTransaksi = res.getString("statusTransaksi");

        int idSumber = res.getInt("idSumber");
        String namaSumber = res.getString("namaSumber");
        int idTujuan = res.getInt("idTujuan");
        String namaTujuan = res.getString("namaTujuan");
        int tipeSumber = res.getInt("tipeSumber");
        int tipeTujuan = res.getInt("tipeTujuan");
        int jenisTransaksi = res.getInt("jenisTransaksi");

        return new TransaksiPesanan(idTransaksi, idPesanan, tanggalTransaksi, metodeTransaksi, nominalTransaksi, statusTransaksi, idSumber, namaSumber, idTujuan, namaTujuan, tipeSumber, tipeTujuan, jenisTransaksi);
    }

    public TransaksiPesanan createTransaksiPesanan(int idPesanan, String tanggalTransaksi, String metodeTransaksi, int nominalTransaksi, String statusTransaksi, int idSumber, String namaSumber, int idTujuan, String namaTujuan, int tipeSumber, int tipeTujuan, int jenisTransaksi) {
        String command = "INSERT INTO transaksiPesanan(idPesanan, tanggalTransaksi, metodeTransaksi, nominalTransaksi, statusTransaksi, idSumber, namaSumber, idTujuan, namaTujuan, tipeSumber, tipeTujuan, jenisTransaksi) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

        TransaksiPesanan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPesanan);
            input.setString(2, tanggalTransaksi);
            input.setString(3, metodeTransaksi);
            input.setInt(4, nominalTransaksi);
            input.setString(5, statusTransaksi);
            input.setInt(6, idSumber);
            input.setString(7, namaSumber);
            input.setInt(8, idTujuan);
            input.setString(9, namaTujuan);
            input.setInt(10, tipeSumber);
            input.setInt(11, tipeTujuan);
            input.setInt(12, jenisTransaksi);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new TransaksiPesanan(id, idPesanan, tanggalTransaksi, metodeTransaksi, nominalTransaksi, statusTransaksi, idSumber, namaSumber, idTujuan, namaTujuan, tipeSumber, tipeTujuan, jenisTransaksi);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deleteTransaksiPesanan(int idTransaksi) {
        String command = "DELETE FROM transaksiPesanan WHERE idTransaksi = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idTransaksi);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editTransaksiPesanan(TransaksiPesanan transaksi) {
        String command = "UPDATE transaksiPesanan SET idPesanan = ?, tanggalTransaksi = ?, metodeTransaksi = ?, nominalTransaksi = ?, statusTransaksi = ?, idSumber = ?, namaSumber = ?, idTujuan = ?, namaTujuan = ?, tipeSumber = ?, tipeTujuan = ?, jenisTransaksi = ? WHERE idTransaksi = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, transaksi.getIdPesanan());
            input.setString(2, transaksi.getTanggalTransaksi());
            input.setString(3, transaksi.getMetodeTransaksi());
            input.setInt(4, transaksi.getNominalTransaksi());
            input.setString(5, transaksi.getStatusTransaksi());
            input.setInt(6, transaksi.getIdSumber());
            input.setString(7, transaksi.getNamaSumber());
            input.setInt(8, transaksi.getIdTujuan());
            input.setString(9, transaksi.getNamaTujuan());
            input.setInt(10, transaksi.getTipeSumber());
            input.setInt(11, transaksi.getTipeTujuan());
            input.setInt(12, transaksi.getJenisTransaksi());
            input.setInt(13, transaksi.getIdTransaksi());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public TransaksiPesanan searchTransaksiPesananByID(int idTransaksi) {
        String command = "SELECT * FROM transaksiPesanan WHERE idTransaksi = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idTransaksi);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToTransaksiPesanan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<TransaksiPesanan> searchTransaksiPesananByIdPesanan(int idPesanan) {
        String command = "SELECT * FROM transaksiPesanan WHERE idPesanan = ?";
        List<TransaksiPesanan> hasilList = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPesanan);

            try (ResultSet hasil = input.executeQuery()) {
                while (hasil.next()) {
                    hasilList.add(SQLToTransaksiPesanan(hasil));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasilList;
    }

    public List<TransaksiPesanan> searchTransaksiPesananByIDPengguna(int idPengguna, int tipePengguna) {
        String command = "SELECT * FROM transaksiPesanan WHERE (tipeSumber = ? AND idSumber = ?) OR (tipeTujuan = ? AND idTujuan = ?)";
        List<TransaksiPesanan> hasil = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command);
        ) {
            input.setInt(1, tipePengguna);
            input.setInt(2, idPengguna);
            input.setInt(3, tipePengguna);
            input.setInt(4, idPengguna);

            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToTransaksiPesanan(success));
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public List<TransaksiPesanan> getAllTransaksiPesanan() {
        String command = "SELECT * FROM transaksiPesanan";
        List<TransaksiPesanan> hasil = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToTransaksiPesanan(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }

    
}
