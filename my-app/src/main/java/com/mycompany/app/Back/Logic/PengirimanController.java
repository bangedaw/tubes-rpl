package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;
import java.util.List;

public class PengirimanController {
    private PesananDAO pesananDAO;
    private PengirimanDAO pengirimanDAO;
    private PelangganDAO pelangganDAO;

    public PengirimanController() {
        this.pesananDAO = new PesananDAO();
        this.pengirimanDAO = new PengirimanDAO();
        this.pelangganDAO = new PelangganDAO();
    }

    public int timerCounter(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(pesanan.getIdPesanan());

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
