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
                    coorXPelanggan    REAL,
                    coorYPelanggan    REAL,
                    coorXPenjual      REAL,
                    coorYPenjual      REAL,
                    statusPengiriman  INTEGER,
                    ongkosPengiriman  INTEGER,
                    sisaTimer         INTEGER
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
        double coorXPelanggan = res.getDouble("coorXPelanggan");
        double coorYPelanggan = res.getDouble("coorYPelanggan");
        double coorXPenjual = res.getDouble("coorXPenjual");
        double coorYPenjual = res.getDouble("coorYPenjual");
        int statusPengiriman = res.getInt("statusPengiriman");
        int ongkosPengiriman = res.getInt("ongkosPengiriman");
        long sisaTimer = res.getLong("sisaTimer");

        return new Pengiriman(idPengiriman, idPesanan, metodePengiriman, coorXPelanggan, coorYPelanggan, coorXPenjual, coorYPenjual, statusPengiriman, ongkosPengiriman, sisaTimer);
    }

    public Pengiriman createPengiriman(int idPesanan, int metodePengiriman, double coorXPelanggan, double coorYPelanggan, double coorXPenjual, double coorYPenjual, int statusPengiriman, int ongkosPengiriman, long sisaTimer) {
        String command = "INSERT INTO pengiriman(idPesanan, metodePengiriman, coorXPelanggan, coorYPelanggan, coorXPenjual, coorYPenjual, statusPengiriman, ongkosPengiriman, sisaTimer) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Pengiriman temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPesanan);
            input.setInt(2, metodePengiriman);
            input.setDouble(3, coorXPelanggan);
            input.setDouble(4, coorYPelanggan);
            input.setDouble(5, coorXPenjual);
            input.setDouble(6, coorYPenjual);
            input.setInt(7, statusPengiriman);
            input.setInt(8, ongkosPengiriman);
            input.setLong(9, sisaTimer);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Pengiriman(id, idPesanan, metodePengiriman, coorXPelanggan, coorYPelanggan, coorXPenjual, coorYPenjual, statusPengiriman, ongkosPengiriman, sisaTimer);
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
        String command = "UPDATE pengiriman SET idPesanan = ?, metodePengiriman = ?, coorXPelanggan = ?, coorYPelanggan = ?, coorXPenjual = ?, coorYPenjual = ?, statusPengiriman = ?, ongkosPengiriman = ?, sisaTimer = ? WHERE idPengiriman = ?";

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, pengiriman.getIdPesanan());
            input.setInt(2, pengiriman.getMetodePengiriman());
            input.setDouble(3, pengiriman.getCoorXPelanggan());
            input.setDouble(4, pengiriman.getCoorYPelanggan());
            input.setDouble(5, pengiriman.getCoorXPenjual());
            input.setDouble(6, pengiriman.getCoorYPenjual());
            input.setInt(7, pengiriman.getStatusPengiriman());
            input.setInt(8, pengiriman.getOngkosPengiriman());
            input.setLong(9, pengiriman.getSisaTimer());
            input.setInt(10, pengiriman.getIdPengiriman());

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

    public Pengiriman searchPengirimanByIdPesanan(int idPesanan) {
        String command = "SELECT * FROM pengiriman WHERE idPesanan = ?";

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPesanan);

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
