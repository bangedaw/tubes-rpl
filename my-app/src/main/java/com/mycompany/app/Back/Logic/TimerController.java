package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

public class TimerController {
    private static TimerController timerController;

    private TimerController() {}

    public static TimerController createTimer() {
        if (timerController == null) {
            timerController = new TimerController();
        }
        return timerController;
    }

    /**
     * 
     * @param namaPelanggan
     * @param durasiDetik
     * @return
     * 1 - success ; 2 - sudah ada timer
     */
    public int startTimerPelanggan(String namaPelanggan, long durasiDetik) {
        PelangganDAO pelangganDAO = new PelangganDAO();
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        PesananDAO pesananDAO = new PesananDAO();
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        PengirimanDAO pengirimanDAO = new PengirimanDAO();
        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(pesanan.getIdPesanan());
        long sekarang = System.currentTimeMillis() / 1000;
        long akhir = sekarang + durasiDetik;

        if (pengiriman.getSisaTimer() > 0) {
            return 2;
        }

        pengiriman.setSisaTimer(akhir);
        pengirimanDAO.editPengiriman(pengiriman);
        return 1;
    }

    public long getSecondTimerPelanggan(String namaPelanggan) {
        PelangganDAO pelangganDAO = new PelangganDAO();
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);

        PesananDAO pesananDAO = new PesananDAO();
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        PengirimanDAO pengirimanDAO = new PengirimanDAO();
        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(pesanan.getIdPesanan());

        long sekarang = System.currentTimeMillis() / 1000;
        long akhir = pengiriman.getSisaTimer();
        long sisa = akhir - sekarang;
        return Math.max(sisa, 0);
    }

    public long getSecondTimerPesanan(int idPesanan) {
        PengirimanDAO pengirimanDAO = new PengirimanDAO();
        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(idPesanan);
        long sekarang = System.currentTimeMillis() / 1000;
        long akhir = pengiriman.getSisaTimer();
        long sisa = akhir - sekarang;
        return Math.max(sisa, 0);
    }

}
