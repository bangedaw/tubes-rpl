package com.mycompany.app.Back.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UlasanDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public UlasanDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS ulasan(
                    idUlasan        INTEGER PRIMARY KEY AUTOINCREMENT,
                    idPenjual       INTEGER NOT NULL,
                    idPelanggan     INTEGER NOT NULL,
                    isiUlasan       TEXT NOT NULL,
                    tanggalUlasan   TEXT NOT NULL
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

    private Ulasan SQLToUlasan(ResultSet res) throws SQLException {
        int idUlasan = res.getInt("idUlasan");
        int idPenjual = res.getInt("idPenjual");
        int idPelanggan = res.getInt("idPelanggan");
        String isiUlasan = res.getString("isiUlasan");
        String tanggalUlasan = res.getString("tanggalUlasan");

        return new Ulasan(idUlasan, idPenjual, idPelanggan, isiUlasan, tanggalUlasan);
    }

    public Ulasan createUlasan(int idPenjual, int idPelanggan, String isiUlasan, String tanggalUlasan) {
        String command = "INSERT INTO ulasan(idPenjual, idPelanggan, isiUlasan, tanggalUlasan) VALUES (?, ?, ?, ?)";

        Ulasan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPenjual);
            input.setInt(2, idPelanggan);
            input.setString(3, isiUlasan);
            input.setString(4, tanggalUlasan);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Ulasan(id, idPenjual, idPelanggan, isiUlasan, tanggalUlasan);
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deleteUlasan(int idUlasan) {
        String command = "DELETE FROM ulasan WHERE idUlasan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idUlasan);
            int success = input.executeUpdate();
            return success > 0;
        }
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editUlasan(Ulasan ulasan) {
        String command = "UPDATE ulasan SET idPenjual = ?, idPelanggan = ?, isiUlasan = ?, tanggalUlasan = ? WHERE idUlasan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, ulasan.getIdPenjual());
            input.setInt(2, ulasan.getIdPelanggan());
            input.setString(3, ulasan.getIsiUlasan());
            input.setString(4, ulasan.getTanggalUlasan());
            input.setInt(5, ulasan.getIdUlasan());

            int success = input.executeUpdate();
            return success > 0;
        }
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Ulasan searchUlasanByID(int idUlasan) {
        String command = "SELECT * FROM ulasan WHERE idUlasan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idUlasan);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToUlasan(hasil);
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Ulasan> searchUlasanByIdPenjual(int idPenjual) {
        String command = "SELECT * FROM ulasan WHERE idPenjual = ?";
        List<Ulasan> hasilList = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPenjual);

            try (ResultSet hasil = input.executeQuery()) {
                while (hasil.next()) {
                    hasilList.add(SQLToUlasan(hasil));
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasilList;
    }

    public List<Ulasan> searchUlasanByIdPelanggan(int idPelanggan) {
        String command = "SELECT * FROM ulasan WHERE idPelanggan = ?";
        List<Ulasan> hasilList = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPelanggan);

            try (ResultSet hasil = input.executeQuery()) {
                while (hasil.next()) {
                    hasilList.add(SQLToUlasan(hasil));
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasilList;
    }

    public List<Ulasan> getAllUlasan() {
        String command = "SELECT * FROM ulasan";
        List<Ulasan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToUlasan(success));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }
}
