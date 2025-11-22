package com.mycompany.app.Back.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BahanDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public BahanDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS bahan(
                    idPenjual      INTEGER,
                    namaPenjual    TEXT NOT NULL,
                    idBahan        INTEGER PRIMARY KEY AUTOINCREMENT,
                    namaBahan      TEXT NOT NULL,
                    stok           INTEGER NOT NULL,
                    harga          INTEGER NOT NULL,
                    imagePath      TEXT,
                    viewBahan      INTEGER NOT NULL DEFAULT 0,
                    deskripsiBahan TEXT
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

    private Bahan SQLToBahan(ResultSet res) throws SQLException {
        int idPenjual = res.getInt("idPenjual");
        String namaPenjual = res.getString("namaPenjual");
        int idBahan = res.getInt("idBahan");
        String namaBahan = res.getString("namaBahan");
        int stok = res.getInt("stok");
        int harga = res.getInt("harga");
        String imagePath = res.getString("imagePath");
        int viewBahan = res.getInt("viewBahan");
        String deskripsiBahan = res.getString("deskripsiBahan");

        return new Bahan(idPenjual, namaPenjual, idBahan, namaBahan, stok, harga, imagePath, viewBahan, deskripsiBahan);
    }

    public Bahan createBahan(int idPenjual, String namaPenjual, String namaBahan, int stok, int harga, String imagePath, int viewBahan, String deskripsiBahan) {
        String command = "INSERT INTO bahan(idPenjual, namaPenjual, namaBahan, stok, harga, imagePath, viewBahan, deskripsiBahan) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        Bahan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPenjual);
            input.setString(2, namaPenjual);
            input.setString(3, namaBahan);
            input.setInt(4, stok);
            input.setInt(5, harga);
            input.setString(6, imagePath);
            input.setInt(7, viewBahan);
            input.setString(8, deskripsiBahan);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int idBahan = hasil.getInt(1);
                    temp = new Bahan(idPenjual, namaPenjual, idBahan, namaBahan, stok, harga, imagePath, viewBahan, deskripsiBahan);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deleteBahan(int idBahan) {
        String command = "DELETE FROM bahan WHERE idBahan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idBahan);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editBahan(Bahan bahan) {
        String command = "UPDATE bahan SET idPenjual = ?, namaPenjual = ?, namaBahan = ?, stok = ?, harga = ?, imagePath = ?, viewBahan = ?, deskripsiBahan = ? WHERE idBahan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, bahan.getIdPenjual());
            input.setString(2, bahan.getNamaPenjual());
            input.setString(3, bahan.getNamaBahan());
            input.setInt(4, bahan.getStok());
            input.setInt(5, bahan.getHarga());
            input.setString(6, bahan.getImagePath());
            input.setInt(7, bahan.getViewBahan());
            input.setString(8, bahan.getDeskripsiBahan());
            input.setInt(9, bahan.getIdBahan());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Bahan searchBahanByID(int id) {
        String command = "SELECT * FROM bahan WHERE idBahan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, id);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToBahan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Bahan searchBahanByNameAndIDPenjual(String namaBahan, int idPenjual) {
        String command = "SELECT * FROM bahan WHERE namaBahan = ? AND idPenjual = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, namaBahan);
            input.setInt(2, idPenjual);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToBahan(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Bahan> searchBahanByPartialName(String namaBahan) {
        String command = "SELECT * FROM bahan WHERE namaBahan LIKE ? COLLATE NOCASE";
        List<Bahan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, "%" + namaBahan + "%");

            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToBahan(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public List<Bahan> getAllBahan() {
        String command = "SELECT * FROM bahan";
        List<Bahan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToBahan(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }

    public List<Bahan> getAllBahanFromPenjual(int idPenjual) {
        String command = "SELECT * FROM bahan WHERE idPenjual = ?";
        List<Bahan> hasil = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPenjual);

            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToBahan(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }
}
