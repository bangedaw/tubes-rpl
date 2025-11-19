package com.mycompany.app.Back;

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
                    idPelanggan      INTEGER PRIMARY KEY AUTOINCREMENT,
                    namaPelanggan    TEXT NOT NULL,
                    passwordPelanggan TEXT NOT NULL,
                    postPelanggan    INTEGER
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
        int postPelanggan = res.getInt("postPelanggan");

        return new Pelanggan(idPelanggan, namaPelanggan, passwordPelanggan, postPelanggan);
    }

    public Pelanggan createPelanggan(String namaPelanggan, String passwordPelanggan, int postPelanggan) {
        String command = "INSERT INTO pelanggan(namaPelanggan, passwordPelanggan, postPelanggan) VALUES (?, ?, ?)";

        Pelanggan temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setString(1, namaPelanggan);
            input.setString(2, passwordPelanggan);
            input.setInt(3, postPelanggan);
            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Pelanggan(id, namaPelanggan, passwordPelanggan, postPelanggan);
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
        String command = "UPDATE pelanggan SET namaPelanggan = ?, passwordPelanggan = ?, postPelanggan = ? WHERE idPelanggan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, pelanggan.getNamaPelanggan());
            input.setString(2, pelanggan.getPasswordPelanggan());
            input.setInt(3, pelanggan.getPostPelanggan());
            input.setInt(4, pelanggan.getIdPelanggan());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Pelanggan searchPelangganByID(int id) {
        String command = "SELECT idPelanggan, namaPelanggan, passwordPelanggan, postPelanggan FROM pelanggan WHERE idPelanggan = ?";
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Pelanggan searchPelangganByName(String namaPelanggan) {
        String command = "SELECT idPelanggan, namaPelanggan, passwordPelanggan, postPelanggan FROM pelanggan WHERE namaPelanggan = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command);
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
        String command = "SELECT idPelanggan, namaPelanggan, passwordPelanggan, postPelanggan FROM pelanggan";
        List<Pelanggan> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToPelanggan(success));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }
}
