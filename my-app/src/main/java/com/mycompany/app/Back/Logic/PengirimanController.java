package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

import javafx.geometry.Point2D;

import java.util.List;

public class PengirimanController {
    private PesananDAO pesananDAO;
    private PengirimanDAO pengirimanDAO;
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;

    public PengirimanController() {
        this.pesananDAO = new PesananDAO();
        this.pengirimanDAO = new PengirimanDAO();
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
    }

    public int timerCounter(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        if (pesanan == null) {
            return 0;
        }

        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());

        // Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(pesanan.getIdPesanan());

        double xPenjual = penjual.getCoorX();
        double yPenjual = penjual.getCoorY();
        double xPelanggan = pelanggan.getCoorX();
        double yPelanggan = pelanggan.getCoorY();

        double jarakX = xPenjual - xPelanggan;
        double jarakY = yPenjual - yPelanggan;
        double jarakTotal = Math.sqrt(jarakX * jarakX + jarakY * jarakY);

        double waktu = (jarakTotal / Math.sqrt(2.0)) * 600.0;

        return (int) Math.round(waktu);
    }

    public Point2D getPointPelanggan(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        return new Point2D(pelanggan.getCoorX(), pelanggan.getCoorY());
    }

    public Point2D getPointPenjual(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());

        return new Point2D(penjual.getCoorX(), penjual.getCoorY());
    }

    public int countOngkos(String namaPelanggan) {
        int timer = timerCounter(namaPelanggan);
        return timer * 30;
    }

    public double hitungJarakPelangganPenjual(String namaPelanggan, String namaPenjual) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);

        double xPelanggan = pelanggan.getCoorX();
        double yPelanggan = pelanggan.getCoorY();
        double xPenjual = penjual.getCoorX();
        double yPenjual = penjual.getCoorY();

        double jarakX = xPelanggan - xPenjual;
        double jarakY = yPelanggan - yPenjual;
        double jarakTotal = Math.hypot(jarakX, jarakY);
        jarakTotal *= 10;
        double jarakDuaDesimal = Math.round(jarakTotal * 100.0) / 100.0;
        return jarakDuaDesimal;
    }

    /**
     * 
     * @param idPesanan
     * @return
     * 1 - success, 2 - pesanan sudah done
     */
    public int setDetailStatusPesananDone(int idPesanan) {
        Pesanan pesanan = pesananDAO.searchPesananByID(idPesanan);

        if (pesanan.getStatusPesanan() == Pesanan.statusPesananEnum.DONE.ordinal()) {
            return 2;
        }

        pesanan.setStatusPesanan(Pesanan.statusPesananEnum.DONE.ordinal());
        pesananDAO.editPesanan(pesanan);
        return 1;
    }

    /**
     * 
     * @param namaPelanggan
     * @param metodePengiriman
     * @return
     * 1 - success, 2 - pengiriman sudah ada 
     */
    public int createPengirimanController(String namaPelanggan, int metodePengiriman) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());

        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(pesanan.getIdPesanan());

        if (pengiriman != null) {
            return 2;
        }
        else {
            pengirimanDAO.createPengiriman(pesanan.getIdPesanan(), metodePengiriman, pelanggan.getCoorX(), pelanggan.getCoorY(), penjual.getCoorX(), penjual.getCoorY(), Pengiriman.statusPengirimanEnum.ONGOING.ordinal(), countOngkos(namaPelanggan), 0);
            return 1;
        }
    }

    // public int createPengirimanByIDPesananController(int idPelanggan, )

    public int setStatusPengiriman(int idPesanan, int statusPengiriman) {
        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(idPesanan);

        pengiriman.setStatusPengiriman(statusPengiriman);
        pengirimanDAO.editPengiriman(pengiriman);
        return 1;
    }

    public Pengiriman getDataPengiriman(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        if (pesanan == null) {
            return null;
        }

        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(pesanan.getIdPesanan());
        return pengiriman;
    }

}
