package com.mycompany.app.Back;

public class register {
    public static Pelanggan registerPelanggan(String namaPelanggan, String passwordPelanggan, int postPelanggan) {
        PelangganDAO pelangganDAO = new PelangganDAO();
        return pelangganDAO.createPelanggan(namaPelanggan, passwordPelanggan, postPelanggan);
    }

    public static Penjual registerPenjual(String namaPenjual, String passwordPenjual, int statusPenjual, int postPenjual) {
        PenjualDAO penjualDAO = new PenjualDAO();
        return penjualDAO.createPenjual(namaPenjual, passwordPenjual, statusPenjual, postPenjual);
    }
}
