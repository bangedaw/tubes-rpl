package com.mycompany.app.Back.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DaftarPesananDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public DaftarPesananDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS daftarPesanan(
                    idDaftarPesanan INTEGER PRIMARY KEY AUTOINCREMENT,
                    idPesanan       INTEGER NOT NULL,
                    idBahan         INTEGER NOT NULL,
                    namaBahan       TEXT NOT NULL,
                    jumlahBahan     INTEGER NOT NULL,
                    hargaBahan      INTEGER NOT NULL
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

    private DaftarPesanan SQLToDaftarPesanan(ResultSet res) throws SQLException {
        int idDaftarPesanan = res.getInt("idDaftarPesanan");
        int idPesanan = res.getInt("idPesanan");
        int idBahan = res.getInt("idBahan");
        String namaBahan = res.getString("namaBahan");
        int jumlahBahan = res.getInt("jumlahBahan");
        int hargaBahan = res.getInt("hargaBahan");

        return new DaftarPesanan(idDaftarPesanan, idPesanan, idBahan, namaBahan, jumlahBahan, hargaBahan);
    }

    public DaftarPesanan createDaftarPesanan(int idPesanan, int idBahan, String namaBahan, int jumlahBahan, int hargaBahan) {
        String command = "INSERT INTO daftarPesanan(idPesanan, idBahan, namaBahan, jumlahBahan, hargaBahan) VALUES (?, ?, ?, ?, ?)";

        DaftarPesanan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPesanan);
            input.setInt(2, idBahan);
            input.setString(3, namaBahan);
            input.setInt(4, jumlahBahan);
            input.setInt(5, hargaBahan);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int idDaftarPesanan = hasil.getInt(1);
                    temp = new DaftarPesanan(idDaftarPesanan, idPesanan, idBahan, namaBahan, jumlahBahan, hargaBahan);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deleteDaftarPesanan(int idDaftarPesanan) {
        String command = "DELETE FROM daftarPesanan WHERE idDaftarPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idDaftarPesanan);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteAllDaftarPesananFromIDPesanan(int idPesanan) {
        String command = "DELETE FROM daftarPesanan WHERE idPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command);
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

    public boolean editDaftarPesanan(DaftarPesanan pesanan) {
        String command = "UPDATE daftarPesanan SET idPesanan = ?, idBahan = ?, namaBahan = ?, jumlahBahan = ?, hargaBahan = ? WHERE idDaftarPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, pesanan.getIdPesanan());
            input.setInt(2, pesanan.getIdBahan());
            input.setString(3, pesanan.getNamaBahan());
            input.setInt(4, pesanan.getJumlahBahan());
            input.setInt(5, pesanan.getHargaBahan());
            input.setInt(6, pesanan.getIdDaftarPesanan());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public DaftarPesanan searchDaftarPesananByIDBahan(int idBahan) {
        String command = "SELECT * FROM daftarPesanan WHERE idBahan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idBahan);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToDaftarPesanan(hasil);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public DaftarPesanan searchDaftarPesananByIDBahanAndIDPesanan(int idBahan, int idPesanan) {
        String command = "SELECT * FROM daftarPesanan WHERE idBahan = ? AND idPesanan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idBahan);
            input.setInt(2, idPesanan);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToDaftarPesanan(hasil);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<DaftarPesanan> getAllDaftarPesanan() {
        String command = "SELECT * FROM daftarPesanan";
        List<DaftarPesanan> hasil = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToDaftarPesanan(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }

    public List<DaftarPesanan> getAllDaftarPesananFromID(int idPesanan) {
        String command = "SELECT * FROM daftarPesanan WHERE idPesanan = ?";
        List<DaftarPesanan> hasil = new ArrayList<>();

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPesanan);

            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToDaftarPesanan(success));
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }
}
