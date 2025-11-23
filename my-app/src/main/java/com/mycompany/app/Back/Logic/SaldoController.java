package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

public class SaldoController {
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;

    public SaldoController() {
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
    }

    /**
     * 
     * @param namaPengguna
     * @param nominal
     * @return
     * 1 - success, 2 - melebihi saldo
     */
    public int withdrawSaldo(String namaPengguna, int nominal) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPengguna);
        Penjual penjual = penjualDAO.searchPenjualByName(namaPengguna);

        if (pelanggan != null) {
            if (pelanggan.getSaldoPelanggan() < nominal) {
                return 2;
            }
            pelanggan.setSaldoPelanggan(pelanggan.getSaldoPelanggan() - nominal);
            pelangganDAO.editPelanggan(pelanggan);
            return 1;
        }
        else {
            if (penjual.getSaldoPenjual() < nominal) {
                return 2;
            }
            penjual.setSaldoPenjual(penjual.getSaldoPenjual() - nominal);
            penjualDAO.editPenjual(penjual);
            return 1;
        }
    }

    /**
     * 
     * @param namaPengguna
     * @param nominal
     * @return
     * 1 - success, 2 - over limit, 3 - freak error
     */
    public int addSaldo(String namaPengguna, int nominal) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPengguna);
        Penjual penjual = penjualDAO.searchPenjualByName(namaPengguna);

        if (pelanggan != null) {
            if (pelanggan.getSaldoPelanggan() + nominal > 999999999) {
                return 2;
            }
            pelanggan.setSaldoPelanggan(pelanggan.getSaldoPelanggan() + nominal);
            pelangganDAO.editPelanggan(pelanggan);
            return 1;
        }

        if (penjual != null) {
            if (penjual.getSaldoPenjual() + nominal > 999999999) {
                return 2;
            }
            penjual.setSaldoPenjual(penjual.getSaldoPenjual() + nominal);
            penjualDAO.editPenjual(penjual);
            return 1;
        }
        return 3;
    }

    public int getSaldoPengguna(String namaPengguna) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPengguna);
        Penjual penjual = penjualDAO.searchPenjualByName(namaPengguna);

        if (pelanggan != null) {
            return pelanggan.getSaldoPelanggan(); 
        }
        else {
            return penjual.getSaldoPenjual();
        }
    }

}
