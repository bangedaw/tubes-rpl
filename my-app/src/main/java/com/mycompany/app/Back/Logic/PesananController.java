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

    public PesananController() {
        this.pesananDAO = new PesananDAO();
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
    }

    public List<Pesanan> getRiwayatPesanan(String namaPengguna) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPengguna);
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPengguna);

        if (pelanggan != null) {
            List<Pesanan> listPesanan = pesananDAO.getPesananByIDPelanggan(pelanggan.getIdPelanggan());
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            listPesanan.sort(Comparator.comparing((Pesanan pesanan) -> LocalDate.parse(pesanan.getTanggalPesanan(), timeFormat)).reversed());
            return listPesanan;
        }
        else {
            List<Pesanan> listPesanan = pesananDAO.getPesananByIDPenjual(penjual.getIDPenjual());
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            listPesanan.sort(Comparator.comparing((Pesanan pesanan) -> LocalDate.parse(pesanan.getTanggalPesanan(), timeFormat)).reversed());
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
}
