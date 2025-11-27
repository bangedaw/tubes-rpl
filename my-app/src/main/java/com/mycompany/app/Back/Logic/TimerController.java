package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

public class TimerController {
    private static TimerController timerController;
    private static PengirimanController pengirimanController = new PengirimanController();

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

    /**
     * 
     * @param idPesanan
     * @param durasiDetik
     * @return
     * 1 - success, 2 - sudah ada timer, 3 - pengiriman tidak ada
     */
    public int startTimerPesanan(int idPesanan) {
        PesananDAO pesananDAO = new PesananDAO();
        Pesanan pesanan = pesananDAO.searchPesananByID(idPesanan);

        PengirimanDAO pengirimanDAO = new PengirimanDAO();
        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(idPesanan);

        if (pengiriman == null) {
            return 3;
        }

        if (pengiriman.getMetodePengiriman() == 2) {
            pengiriman.setSisaTimer(System.currentTimeMillis()/1000);
            pengirimanDAO.editPengiriman(pengiriman);
        }

        PelangganDAO pelangganDAO = new PelangganDAO();
        Pelanggan pelanggan = pelangganDAO.searchPelangganByID(pesanan.getIdPelanggan());

        long sekarang = System.currentTimeMillis() / 1000;

        PengirimanController pengirimanController = new PengirimanController();
        int durasiDetik = pengirimanController.timerCounter(pelanggan.getNamaPelanggan());
        
        long akhir = sekarang + durasiDetik;
        
        pengiriman.setSisaTimer(akhir);
        pengirimanDAO.editPengiriman(pengiriman);

        if (pengiriman.getSisaTimer() > 0) {
            return 2;
        }
        return 1;
    }

    public long getSecondTimerPelanggan(String namaPelanggan) {
        PelangganDAO pelangganDAO = new PelangganDAO();
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);

        if (pelanggan == null) {
            return -1;
        }

        PesananDAO pesananDAO = new PesananDAO();
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        if (pesanan == null) {
            return -1;
        }

        PengirimanDAO pengirimanDAO = new PengirimanDAO();
        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(pesanan.getIdPesanan());

        if (pengiriman == null) {
            return -1;
        }

        if (pengiriman.getSisaTimer() == 0) {
            return 0;
        }

        long sekarang = System.currentTimeMillis() / 1000;
        long akhir = pengiriman.getSisaTimer();
        long sisa = akhir - sekarang;

        if (sisa <= 0) {
            pengirimanController.setDetailStatusPesananDone(pesanan.getIdPesanan());
            pengirimanController.setStatusPengiriman(pesanan.getIdPesanan(), Pengiriman.statusPengirimanEnum.DONE.ordinal());
        }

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
