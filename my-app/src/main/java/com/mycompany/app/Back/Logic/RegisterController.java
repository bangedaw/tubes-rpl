package com.mycompany.app.Back.Logic;
import com.mycompany.app.Back.DAO.*;
import javafx.geometry.Point2D;

public class RegisterController {
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;
    private TokoDAO tokoDAO;

    public RegisterController() {
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
        this.tokoDAO = new TokoDAO();
    }

    /**
     * @return
     * 1 : success
     * 2 : akun sudah ada
     * 3 : nama pengguna null
     * 4 : password pengguna null
     */
    public int registerPelanggan(String namaPelanggan, String passwordPelanggan, Point2D postPelanggan, int saldoPelanggan) {
        int hasil = checkNamePelanggan(namaPelanggan, passwordPelanggan);



        if (hasil == 1) {
            if (postPelanggan == null) {
                return 5;
            }
            pelangganDAO.createPelanggan(namaPelanggan, passwordPelanggan, postPelanggan.getX(), postPelanggan.getY(), saldoPelanggan);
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
        else if (hasil == 4){
            // error : password null
            return 4;
        }
        else {
            return 6;
        }
    }

    /**
     * @param
     * statusPenjual : 0 tutup, 1 buka
     * @return
     * 1 : success
     * 2 : akun sudah ada
     * 3 : nama pengguna null
     * 4 : password pengguna null
     */
    public int registerPenjual(String namaPenjual, String passwordPenjual, int statusPenjual, Point2D postPenjual, int saldoPenjual, String pathToImagePenjual) {
        int hasil = checkNamePenjual(namaPenjual, passwordPenjual);

        if (hasil == 1) {

            if (postPenjual == null) {
                return 5;
            }
            
            Penjual penjual = penjualDAO.createPenjual(namaPenjual, passwordPenjual, statusPenjual, postPenjual.getX(), postPenjual.getY(), saldoPenjual);
            tokoDAO.createToko(penjual.getIDPenjual(), namaPenjual, 0, pathToImagePenjual, null, 0);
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
        else if (hasil == 4) {
            // error : password null
            return 4;
        }
        else {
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
            Penjual penjual = penjualDAO.searchPenjualByName(namaPelanggan);
            if (hasil == null && penjual == null) {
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
            Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPenjual);
            if (hasil == null && pelanggan == null) {
                return 1;
            }
            else {
                return 2;
            }
        }
    }
}