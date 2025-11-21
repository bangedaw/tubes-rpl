package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

public class SaldoController {
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;

    public SaldoController() {
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
    }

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

    public int addSaldo(String namaPengguna, int nominal) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPengguna);
        Penjual penjual = penjualDAO.searchPenjualByName(namaPengguna);

        if (pelanggan != null) {
            pelanggan.setSaldoPelanggan(pelanggan.getSaldoPelanggan() + nominal);
            pelangganDAO.editPelanggan(pelanggan);
            return 1;
        }
        else {
            penjual.setSaldoPenjual(penjual.getSaldoPenjual() + nominal);
            penjualDAO.editPenjual(penjual);
            return 1;
        }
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
