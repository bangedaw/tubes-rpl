package com.mycompany.app.Back.Logic;
import com.mycompany.app.Back.DAO.*;

public class LoginController {
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;

    public LoginController () {
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
    }

    /**
     * @return
     * 1 : success
     * 2 : nama pengguna salah
     * 3 : nama pengguna null
     * 4 : password pengguna null
     * 5 : password salah 
     */
    public int loginPengguna(String namaPengguna, String passwordPengguna) {
        if (namaPengguna == null || namaPengguna.isEmpty()) {
            // nama pengguna null 
            return 3;
        }
        else if (passwordPengguna == null || passwordPengguna.isEmpty()) {
            // password pengguna null
            return 4;
        }

        Pelanggan hasilPelanggan = pelangganDAO.searchPelangganByName(namaPengguna);
        Penjual hasilPenjual = penjualDAO.searchPenjualByName(namaPengguna);

        if (hasilPelanggan != null) {
            if (!hasilPelanggan.getPasswordPelanggan().equals(passwordPengguna)) {
                return 5;
            }
            return 1;
        }

        if (hasilPenjual != null) {
            if (!hasilPenjual.getPasswordPenjual().equals(passwordPengguna)) {
                return 5;
            }
            return 1;
        }
        return 2;
    }

}
