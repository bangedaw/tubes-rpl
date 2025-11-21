package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

public class PengirimanController {
    private PesananDAO pesananDAO;
    private PengirimanDAO pengirimanDAO;

    public PengirimanController() {
        this.pesananDAO = new PesananDAO();
        this.pengirimanDAO = new PengirimanDAO();
    }

    public int timerCounter(int idPesanan) {
        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(idPesanan);

        double xPenjual = pengiriman.getCoorXPenjual();
        double yPenjual = pengiriman.getCoorYPenjual();
        double xPelanggan = pengiriman.getCoorXPelanggan();
        double yPelanggan = pengiriman.getCoorYPelanggan();

        double jarakX = xPenjual - xPelanggan;
        double jarakY = yPenjual - yPelanggan;
        double jarakTotal = Math.sqrt(jarakX * jarakX + jarakY * jarakY);

        double waktu = (jarakTotal / Math.sqrt(2.0)) * 600.0;

        return (int) Math.round(waktu);
    }
}
