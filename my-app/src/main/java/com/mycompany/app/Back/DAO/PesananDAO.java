package com.mycompany.app.Back.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PesananDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public PesananDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS pesanan(
                    idPesanan          INTEGER PRIMARY KEY AUTOINCREMENT,
                    idPenjual          INTEGER NOT NULL,
                    idPelanggan        INTEGER NOT NULL,
                    tanggalPesanan     TEXT NOT NULL,
                    statusPesanan      INTEGER NOT NULL,
                    totalHargaPesanan  INTEGER NOT NULL,
                    detailStatusPesanan INTEGER NOT NULL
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

    private Pesanan SQLToPesanan(ResultSet res) throws SQLException {
        int idPesanan = res.getInt("idPesanan");
        int idPenjual = res.getInt("idPenjual");
        int idPelanggan = res.getInt("idPelanggan");
        String tanggalPesanan = res.getString("tanggalPesanan");
        int statusPesanan = res.getInt("statusPesanan");
        int totalHargaPesanan = res.getInt("totalHargaPesanan");
        int detailStatusPesanan = res.getInt("detailStatusPesanan");   

        return new Pesanan(idPesanan, idPenjual, idPelanggan, tanggalPesanan, statusPesanan, totalHargaPesanan, detailStatusPesanan);
    }

    public Pesanan createPesanan(int idPenjual, int idPelanggan, String tanggalPesanan, int statusPesanan, int totalHargaPesanan, int detailStatusPesanan) {      
        String command = "INSERT INTO pesanan(idPenjual, idPelanggan, tanggalPesanan,statusPesanan, totalHargaPesanan, detailStatusPesanan) VALUES (?, ?, ?, ?, ?, ?)";

        Pesanan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPenjual);
            input.setInt(2, idPelanggan);
            input.setString(3, tanggalPesanan);
            input.setInt(4, statusPesanan);
            input.setInt(5, totalHargaPesanan);
            input.setInt(6, detailStatusPesanan);    
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Pesanan(id, idPenjual, idPelanggan, tanggalPesanan, statusPesanan, totalHargaPesanan, detailStatusPesanan);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deletePesanan(int idPesanan) {
        String command = "DELETE FROM pesanan WHERE idPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPesanan);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editPesanan(Pesanan pesanan) {
        String command = "UPDATE pesanan SET idPenjual = ?, idPelanggan = ?, tanggalPesanan = ?, statusPesanan = ?, totalHargaPesanan = ?, detailStatusPesanan = ? WHERE idPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, pesanan.getIdPenjual());
            input.setInt(2, pesanan.getIdPelanggan());
            input.setString(3, pesanan.getTanggalPesanan());
            input.setInt(4, pesanan.getStatusPesanan());
            input.setInt(5, pesanan.getTotalHargaPesanan());
            input.setInt(6, pesanan.getDetailStatusPesanan());  
            input.setInt(7, pesanan.getIdPesanan());

            int success = input.executeUpdate();
            return success > 0;
        }
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Pesanan searchPesananByID(int idPesanan) {
        String command = "SELECT * FROM pesanan WHERE idPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPesanan);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToPesanan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Pesanan> getAllPesanan() {
        String command = "SELECT * FROM pesanan";
        List<Pesanan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToPesanan(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }

    public List<Pesanan> getPesananByIDPelanggan(int idPelanggan) {
        String command = "SELECT * FROM pesanan WHERE idPelanggan = ?";
        List<Pesanan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPelanggan);
            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToPesanan(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public List<Pesanan> getPesananByIDPenjual(int idPenjual) {
        String command = "SELECT * FROM pesanan WHERE idPenjual = ?";
        List<Pesanan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPenjual);
            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToPesanan(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public List<Pesanan> getPesananOngoingByIDPenjual(int idPenjual) {
        String command = "SELECT * FROM pesanan WHERE idPenjual = ? AND statusPesanan = ?";
        List<Pesanan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPenjual);
            input.setInt(2, Pesanan.statusPesananEnum.ONGOING.ordinal());
            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToPesanan(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public Pesanan getPesananOngoingByIDPelanggan(int idPelanggan) {
        String command = "SELECT * FROM pesanan WHERE idPelanggan = ? AND statusPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPelanggan);
            input.setInt(2, Pesanan.statusPesananEnum.ONGOING.ordinal());
            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToPesanan(hasil);
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Pesanan> getPesananByDateAndIDPenjual(String tanggalPesanan, int idPenjual) {
        String command = "SELECT * FROM pesanan WHERE tanggalPesanan = ? AND idPenjual = ? AND statusPesanan = ?";
        List<Pesanan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, tanggalPesanan);
            input.setInt(2, idPenjual);
            input.setInt(3, Pesanan.statusPesananEnum.DONE.ordinal());
            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToPesanan(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public List<Pesanan> getPesananByDetailStatus(int detailStatus, int idPenjual) {
        String command = "SELECT * FROM pesanan WHERE detailStatusPesanan = ? AND idPenjual = ?";
        List<Pesanan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, detailStatus);
            input.setInt(2, idPenjual);
            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToPesanan(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

}
