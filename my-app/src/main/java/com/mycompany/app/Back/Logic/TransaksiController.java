package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.time.LocalDate;

public class TransaksiController {
    private TransaksiPesananDAO transaksiPesananDAO;
    private PesananDAO pesananDAO;
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;
    private PesananController pesananController;

    public TransaksiController () {
        this.transaksiPesananDAO = new TransaksiPesananDAO();
        this.pesananDAO = new PesananDAO();
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
        this.pesananController = new PesananController();
    }

    /**
     * 
     * @param idPesanan
     * @param metodeTransaksi
     * - isi dengan "SALDO" atau "CASH"
     * @return
     * 1 : success
     * 2 : kurang saldo
     * 3 : penjual sudah over limit, transaksi tetap berhasil tapi penjual gk ditambah
     */
    public int doTransaksi(String namaPelanggan, String metodeTransaksi) { 
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());
        if (metodeTransaksi.equals("SALDO")) {
            if (pesanan.getTotalHargaPesanan() > pelanggan.getSaldoPelanggan()) {
                return 2;
            }
            pelanggan.setSaldoPelanggan(pelanggan.getSaldoPelanggan() - pesanan.getTotalHargaPesanan());
            pelangganDAO.editPelanggan(pelanggan);
            if (pesanan.getTotalHargaPesanan() + penjual.getSaldoPenjual() > 999999999) {
                penjual.setSaldoPenjual(999999999);
                penjualDAO.editPenjual(penjual);
                return 3;
            }
            else {
                penjual.setSaldoPenjual(penjual.getSaldoPenjual() + pesananController.getTotalHargaBahanFromIDPesanan(pesanan.getIdPesanan()));
                penjualDAO.editPenjual(penjual);
            }
            transaksiPesananDAO.createTransaksiPesanan(pesanan.getIdPesanan(), pesanan.getTanggalPesanan(), "SALDO", pesanan.getTotalHargaPesanan(), "COMPLETE", pesanan.getIdPelanggan(), pelanggan.getNamaPelanggan(), pesanan.getIdPenjual(), penjual.getNamaPenjual(), TransaksiPesanan.tipePengguna.PELANGGAN.ordinal(), TransaksiPesanan.tipePengguna.PENJUAL.ordinal(), 1);
            return 1;
        }
        else {
            penjual.setSaldoPenjual(penjual.getSaldoPenjual() + pesananController.getTotalHargaBahanFromIDPesanan(pesanan.getIdPesanan()));
            penjualDAO.editPenjual(penjual);
            transaksiPesananDAO.createTransaksiPesanan(pesanan.getIdPesanan(), pesanan.getTanggalPesanan(), "TUNAI", pesanan.getTotalHargaPesanan(), "COMPLETE", pesanan.getIdPelanggan(), pelanggan.getNamaPelanggan(), pesanan.getIdPenjual(), penjual.getNamaPenjual(), TransaksiPesanan.tipePengguna.PELANGGAN.ordinal(), TransaksiPesanan.tipePengguna.PENJUAL.ordinal(), 1);
            return 1;
        }
    }

    public List<TransaksiPesanan> getRiwayatTransaksiByIDPengguna(String namaPengguna) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPengguna);
        Penjual penjual = penjualDAO.searchPenjualByName(namaPengguna);

        if (pelanggan != null) {
            List<TransaksiPesanan> temp = transaksiPesananDAO.searchTransaksiPesananByIDPengguna(pelanggan.getIdPelanggan(), 1);
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            temp.sort(Comparator.comparing((TransaksiPesanan t)  -> LocalDate.parse(t.getTanggalTransaksi(), timeFormat)).reversed());
            return temp;
        }
        else {
            List<TransaksiPesanan> temp = transaksiPesananDAO.searchTransaksiPesananByIDPengguna(penjual.getIDPenjual(), 2);
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            temp.sort(Comparator.comparing((TransaksiPesanan t)  -> LocalDate.parse(t.getTanggalTransaksi(), timeFormat)).reversed());
            return temp;
        }
    }
}
