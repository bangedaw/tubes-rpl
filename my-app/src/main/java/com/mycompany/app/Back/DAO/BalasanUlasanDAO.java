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
        String isiBalasan = res.getString("isiBalasan");
        String tanggalBalasan = res.getString("tanggalBalasan");

        return new BalasanUlasan(idBalasan, idPenjual, idPelanggan, idUlasan, isiBalasan, tanggalBalasan);
    }

    public BalasanUlasan createBalasanUlasan(int idPenjual, int idPelanggan, int idUlasan, String isiBalasan, String tanggalBalasan) {
        String command = "INSERT INTO balasanUlasan(idPenjual, idPelanggan, idUlasan, isiBalasan, tanggalBalasan) VALUES (?, ?, ?, ?, ?)";

        BalasanUlasan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPenjual);
            input.setInt(2, idPelanggan);
            input.setInt(3, idUlasan);
            input.setString(4, isiBalasan);
            input.setString(5, tanggalBalasan);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new BalasanUlasan(id, idPenjual, idPelanggan, idUlasan, isiBalasan, tanggalBalasan);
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
        String command = "UPDATE balasanUlasan SET idPenjual = ?, idPelanggan = ?, idUlasan = ?, isiBalasan = ?, tanggalBalasan = ? WHERE idBalasan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, balasan.getIdPenjual());
            input.setInt(2, balasan.getIdPelanggan());
            input.setInt(3, balasan.getIdUlasan());
            input.setString(4, balasan.getIsiBalasan());
            input.setString(5, balasan.getTanggalBalasan());
            input.setInt(6, balasan.getIdBalasan());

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

    public List<BalasanUlasan> searchBalasanUlasanByIdUlasan(int idUlasan) {
        String command = "SELECT * FROM balasanUlasan WHERE idUlasan = ?";
        List<BalasanUlasan> hasilList = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idUlasan);

            try (ResultSet hasil = input.executeQuery()) {
                while (hasil.next()) {
                    hasilList.add(SQLToBalasanUlasan(hasil));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasilList;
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
