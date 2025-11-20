package com.mycompany.app.Back.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PengirimanDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public PengirimanDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS pengiriman(
                    idPengiriman      INTEGER PRIMARY KEY AUTOINCREMENT,
                    idPesanan         INTEGER NOT NULL,
                    metodePengiriman  INTEGER,
                    postPelanggan     INTEGER,
                    postPenjual       INTEGER,
                    statusPengiriman  INTEGER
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

    private Pengiriman SQLToPengiriman(ResultSet res) throws SQLException {
        int idPengiriman = res.getInt("idPengiriman");
        int idPesanan = res.getInt("idPesanan");
        int metodePengiriman = res.getInt("metodePengiriman");
        int postPelanggan = res.getInt("postPelanggan");
        int postPenjual = res.getInt("postPenjual");
        int statusPengiriman = res.getInt("statusPengiriman");

        return new Pengiriman(idPengiriman, idPesanan, metodePengiriman, postPelanggan, postPenjual, statusPengiriman);
    }

    public Pengiriman createPengiriman(int idPesanan, int metodePengiriman, int postPelanggan, int postPenjual, int statusPengiriman) {
        String command = "INSERT INTO pengiriman(idPesanan, metodePengiriman, postPelanggan, postPenjual, statusPengiriman) VALUES (?, ?, ?, ?, ?)";

        Pengiriman temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPesanan);
            input.setInt(2, metodePengiriman);
            input.setInt(3, postPelanggan);
            input.setInt(4, postPenjual);
            input.setInt(5, statusPengiriman);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Pengiriman(id, idPesanan, metodePengiriman, postPelanggan, postPenjual, statusPengiriman);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deletePengiriman(int idPengiriman) {
        String command = "DELETE FROM pengiriman WHERE idPengiriman = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPengiriman);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editPengiriman(Pengiriman pengiriman) {
        String command = "UPDATE pengiriman SET idPesanan = ?, metodePengiriman = ?, postPelanggan = ?, postPenjual = ?, statusPengiriman = ? WHERE idPengiriman = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, pengiriman.getIdPesanan());
            input.setInt(2, pengiriman.getMetodePengiriman());
            input.setInt(3, pengiriman.getPostPelanggan());
            input.setInt(4, pengiriman.getPostPenjual());
            input.setInt(5, pengiriman.getStatusPengiriman());
            input.setInt(6, pengiriman.getIdPengiriman());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Pengiriman searchPengirimanByID(int idPengiriman) {
        String command = "SELECT * FROM pengiriman WHERE idPengiriman = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPengiriman);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToPengiriman(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Pengiriman> searchPengirimanByIdPesanan(int idPesanan) {
        String command = "SELECT * FROM pengiriman WHERE idPesanan = ?";
        List<Pengiriman> hasilList = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPesanan);

            try (ResultSet hasil = input.executeQuery()) {
                while (hasil.next()) {
                    hasilList.add(SQLToPengiriman(hasil));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasilList;
    }

    public List<Pengiriman> getAllPengiriman() {
        String command = "SELECT * FROM pengiriman";
        List<Pengiriman> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToPengiriman(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }
}
