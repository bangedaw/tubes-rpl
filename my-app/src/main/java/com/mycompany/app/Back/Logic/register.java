package com.mycompany.app.Back.Logic;
import com.mycompany.app.Back.DAO.*;
import javafx.geometry.Insets;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;

public class register {
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;

    public register() {
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
    }

    /**
     * @return
     * 1 : success
     * 2 : akun sudah ada
     * 3 : nama pengguna null
     * 4 : password pengguna null
     */
    public int registerPelanggan(String namaPelanggan, String passwordPelanggan, int postPelanggan, int saldoPelanggan, Point2D alamat) {
        int hasil = checkNamePelanggan(namaPelanggan, passwordPelanggan);

        if (hasil == 1 && alamat != null && passwordPelanggan != "") {
            pelangganDAO.createPelanggan(namaPelanggan, passwordPelanggan, postPelanggan, saldoPelanggan);
            return 1;
        }
        else if (hasil == 2) {
            // error : nama sudah ada 
            return 2;
        }
        else if (hasil == 3) {
            // error : name null
            return 3;
        }
        else if (passwordPelanggan == ""){
            // error : password null
            return 4;
        }
        else if (alamat == null) {
            // error : alamat null
            return 5;
        }
        else {
            //unkown error
            return 6;
        }
    }

    /**
     * @return
     * 1 : success
     * 2 : akun sudah ada
     * 3 : nama pengguna null
     * 4 : password pengguna null
     */
    public int registerPenjual(String namaPenjual, String passwordPenjual, int statusPenjual, int postPenjual, int saldoPenjual, Point2D alamat) {
        int hasil = checkNamePenjual(namaPenjual, passwordPenjual);

        if (hasil == 1 && alamat != null && passwordPenjual != "") {
            penjualDAO.createPenjual(namaPenjual, passwordPenjual, statusPenjual, postPenjual, saldoPenjual);
            return 1;
        }
        else if (hasil == 2) {
            // error : nama sudah ada 
            return 2;
        }
        else if (hasil == 3) {
            // error : name null
            return 3;
        }
        else if (passwordPenjual == "") {
            // error : password null
            return 4;
        }
        else if (alamat == null) {
            // error : alamat null
            return 5;
        }
        else {
            // unknown error
            return 6;
        }
    }
    
    private int checkNamePelanggan(String namaPelanggan, String passwordPelanggan) {
        if (namaPelanggan == null || namaPelanggan.isEmpty()) {
            return 3;
        }
        else if (passwordPelanggan == null || passwordPelanggan.isEmpty()) {
            return 4;
        }
        else {
            Pelanggan hasil = pelangganDAO.searchPelangganByName(namaPelanggan);
            if (hasil == null) {
                return 1;
            }
            else {
                return 2;
            }
        }
        
    }

    private int checkNamePenjual(String namaPenjual, String passwordPenjual) {
        if (namaPenjual == null || namaPenjual == "") {
            return 3;
        }
        else if (passwordPenjual == null || passwordPenjual == "") {
            return 4;
        }
        else {
            Penjual hasil = penjualDAO.searchPenjualByName(namaPenjual);
            if (hasil == null) {
                return 1;
            }
            else {
                return 2;
            }
        }
    }
}
