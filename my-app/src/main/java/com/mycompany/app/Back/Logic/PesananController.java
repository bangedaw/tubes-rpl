package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;

public class PesananController {
    private PesananDAO pesananDAO;
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;
    private DaftarPesananDAO daftarPesananDAO;

    public PesananController() {
        this.pesananDAO = new PesananDAO();
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
        this.daftarPesananDAO = new DaftarPesananDAO();
    }

    public List<Pesanan> getRiwayatPesanan(String namaPengguna) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPengguna);
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPengguna);

        if (pelanggan != null) {
            List<Pesanan> listPesanan = pesananDAO.getPesananByIDPelanggan(pelanggan.getIdPelanggan());
            // DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            // listPesanan.sort(Comparator.comparing((Pesanan pesanan) -> LocalDate.parse(pesanan.getTanggalPesanan(), timeFormat)).reversed());
            listPesanan.sort(Comparator.comparingInt(Pesanan::getIdPesanan).reversed());
            return listPesanan;
        }
        else {
            List<Pesanan> listPesanan = pesananDAO.getPesananByIDPenjual(penjual.getIDPenjual());
            // DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            // listPesanan.sort(Comparator.comparing((Pesanan pesanan) -> LocalDate.parse(pesanan.getTanggalPesanan(), timeFormat)).reversed());
            listPesanan.sort(Comparator.comparingInt(Pesanan::getIdPesanan).reversed());
            return listPesanan;
        }
    }

    /**
     * 
     * @param idPesanan
     * @param detailStatusPesanan
     * @return
     * 1 - success, 2 - pesanan sudah done
     */
    public int setDetailStatusPesanan(int idPesanan, int detailStatusPesanan) {
        Pesanan pesanan = pesananDAO.searchPesananByID(idPesanan);

        if (pesanan.getStatusPesanan() == Pesanan.statusPesananEnum.DONE.ordinal()) {
            return 2;
        }

        pesanan.setDetailStatusPesanan(detailStatusPesanan);
        pesananDAO.editPesanan(pesanan);
        return 1;
    }


    public int getDetailStatusPesanan(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        if (pesanan == null) {
            return -1;
        }

        return pesanan.getDetailStatusPesanan();
    }

    public boolean isPesananDone(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        if (pesanan == null) {
            return false;
        }

        return pesanan.getStatusPesanan() == Pesanan.statusPesananEnum.DONE.ordinal();
    }

    public int getTotalHargaBahanFromIDPesanan(int idPesanan) {
        List<DaftarPesanan> listDaftarPesanan = daftarPesananDAO.getAllDaftarPesananFromID(idPesanan);
        int hasil = 0;
        for (DaftarPesanan daftarPesanan : listDaftarPesanan) {
            hasil += daftarPesanan.getHargaBahan() * daftarPesanan.getJumlahBahan();
        }
        return hasil;
    }

    public int getPenghasilanToday(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        List<Pesanan> listPesanan = pesananDAO.getPesananByDateAndIDPenjual(WaktuTanggalController.getCurrentDate(), penjual.getIDPenjual());
        int hasil = 0;
        for (Pesanan pesanan : listPesanan) {
            hasil += getTotalHargaBahanFromIDPesanan(pesanan.getIdPesanan());
        }
        return hasil;
    }

    public int getTotalPesananPending(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        List<Pesanan> listPesanan = pesananDAO.getPesananByDetailStatus(Pesanan.detailEnum.PENDING.ordinal(), penjual.getIDPenjual());
        return listPesanan.size();
    }

    public List<DaftarPesanan> getAllBahanPesanan(int idPesanan) {
        return daftarPesananDAO.getAllDaftarPesananFromID(idPesanan);
    }
}
