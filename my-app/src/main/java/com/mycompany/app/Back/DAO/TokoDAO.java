package com.mycompany.app.Back.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TokoDAO {
    private static final String path = "jdbc:sqlite:src/main/java/com/mycompany/app/Back/Data/data.db";

    public TokoDAO() {
        initTable();
    }

    private void initTable() {
        String command = """
                CREATE TABLE IF NOT EXISTS toko(
                    idToko       INTEGER PRIMARY KEY AUTOINCREMENT,
                    idPenjual    INTEGER NOT NULL,
                    namaPenjual  TEXT NOT NULL,
                    views        INTEGER NOT NULL,
                    imagePath    TEXT,
                    description  TEXT,
                    review       REAL NOT NULL DEFAULT 0,   -- <<< NEW
                    FOREIGN KEY (idPenjual) REFERENCES penjual(idPenjual)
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

    private Toko SQLToToko(ResultSet res) throws SQLException {
        int idToko = res.getInt("idToko");
        int idPenjual = res.getInt("idPenjual");
        String namaPenjual = res.getString("namaPenjual");
        int views = res.getInt("views");
        String imagePath = res.getString("imagePath");
        String description = res.getString("description");
        double review = res.getDouble("review");   

        return new Toko(idToko, idPenjual, namaPenjual, views, imagePath, description, review);
    }

    public Toko createToko(int idPenjual, String namaPenjual, int views, String imagePath, String description, double review) {   
        String command = "INSERT INTO toko(idPenjual, namaPenjual, views, imagePath, description, review) VALUES (?, ?, ?, ?, ?, ?)";

        Toko temp = null;

        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)
        ) {
            input.setInt(1, idPenjual);
            input.setString(2, namaPenjual);
            input.setInt(3, views);
            input.setString(4, imagePath);
            input.setString(5, description);
            input.setDouble(6, review);   

            input.executeUpdate();

            try (ResultSet hasil = input.getGeneratedKeys()) {
                if (hasil.next()) {
                    int id = hasil.getInt(1);
                    temp = new Toko(id, idPenjual, namaPenjual, views, imagePath, description, review);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return temp;
    }

    public boolean deleteToko(int idToko) {
        String command = "DELETE FROM toko WHERE idToko = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idToko);
            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editToko(Toko toko) {
        String command = "UPDATE toko SET idPenjual = ?, namaPenjual = ?, views = ?, imagePath = ?, description = ?, review = ? WHERE idToko = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, toko.getIdPenjual());
            input.setString(2, toko.getNamaPenjual());
            input.setInt(3, toko.getViews());
            input.setString(4, toko.getImagePath());
            input.setString(5, toko.getDescription());
            input.setDouble(6, toko.getReview());  
            input.setInt(7, toko.getIdToko());

            int success = input.executeUpdate();
            return success > 0;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Toko searchTokoByID(int idToko) {
        String command = "SELECT * FROM toko WHERE idToko = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idToko);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToToko(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Toko searchTokoByIDPenjual(int idPenjual) {
        String command = "SELECT * FROM toko WHERE idPenjual = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setInt(1, idPenjual);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToToko(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Toko searchTokoByName(String namaPenjual) {
        String command = "SELECT * FROM toko WHERE namaPenjual = ?";
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, namaPenjual);

            try (ResultSet hasil = input.executeQuery()) {
                if (hasil.next()) {
                    return SQLToToko(hasil);
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Toko> searchTokoByPartialName(String namaPenjual) {
        String command = "SELECT * FROM toko WHERE namaPenjual LIKE ? COLLATE NOCASE";
        List<Toko> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            PreparedStatement input = connect.prepareStatement(command)
        ) {
            input.setString(1, "%" + namaPenjual + "%");

            try (ResultSet success = input.executeQuery()) {
                while (success.next()) {
                    hasil.add(SQLToToko(success));
                }
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    public List<Toko> getAllToko() {
        String command = "SELECT * FROM toko";
        List<Toko> hasil = new ArrayList<>();
        try (
            Connection connect = DriverManager.getConnection(path);
            Statement input = connect.createStatement();
            ResultSet success = input.executeQuery(command)
        ) {
            while (success.next()) {
                hasil.add(SQLToToko(success));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }
}
