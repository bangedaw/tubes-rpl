package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;

public class UlasanController {
    PesananDAO pesananDAO;
    PenjualDAO penjualDAO;
    PelangganDAO pelangganDAO;
    UlasanDAO ulasanDAO;
    BalasanUlasanDAO balasanUlasanDAO;

    public UlasanController() {
        this.pesananDAO = new PesananDAO();
        this.penjualDAO = new PenjualDAO();
        this.pelangganDAO = new PelangganDAO();
        this.ulasanDAO = new UlasanDAO();
        this.balasanUlasanDAO = new BalasanUlasanDAO();
    }

    /**
     * 
     * @param idPesanan
     * @param isiUlasan
     * @param tanggalUlasan
     * @return
     * 1 - success, 2 - sudah ada ulasan
     */
    public int createUlasanController(int idPesanan, String isiUlasan, String tanggalUlasan) {
        Pesanan pesanan = pesananDAO.searchPesananByID(idPesanan);
        Pelanggan pelanggan = pelangganDAO.searchPelangganByID(pesanan.getIdPelanggan());
        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());
        Ulasan ulasan = ulasanDAO.searchUlasanByIDPesanan(idPesanan);

        if (ulasan != null) {
            return 2;
        }
        ulasanDAO.createUlasan(penjual.getIDPenjual(), pelanggan.getIdPelanggan(), idPesanan, penjual.getNamaPenjual(), pelanggan.getNamaPelanggan(), isiUlasan, tanggalUlasan, 0);
        return 1;
    }

    /**
     * 
     * @param idPesanan
     * @param ratingUlasan
     * @return
     * 1 - success, 2 - sudah ada rating
     */
    public int fillRatingUlasanController(int idPesanan, double ratingUlasan) {
        Ulasan ulasan = ulasanDAO.searchUlasanByIDPesanan(idPesanan);
        double currentRating = ulasan.getRatingUlasan();
        
        if (currentRating != 0) {
            return 2;
        }

        ulasan.setRatingUlasan(ratingUlasan);
        ulasanDAO.editUlasan(ulasan);
        return 1;
    }

    /**
     * 
     * @param idPesanan
     * @param isiBalasan
     * @param tanggalBalasan
     * @return
     * 1 - success, 2 - sudah ada balasan
     */
    public int createBalasanUlasanController(int idPesanan, String isiBalasan, String tanggalBalasan) {
        Pesanan pesanan = pesananDAO.searchPesananByID(idPesanan);
        Pelanggan pelanggan = pelangganDAO.searchPelangganByID(pesanan.getIdPelanggan());
        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());
        Ulasan ulasan = ulasanDAO.searchUlasanByIDPesanan(idPesanan);
        BalasanUlasan balasanUlasan = balasanUlasanDAO.searchBalasanUlasanByIDPesanan(idPesanan);

        if (balasanUlasan != null) {
            return 2;
        }

        balasanUlasanDAO.createBalasanUlasan(penjual.getIDPenjual(), pelanggan.getIdPelanggan(), ulasan.getIdUlasan(), idPesanan, penjual.getNamaPenjual(), pelanggan.getNamaPelanggan(), isiBalasan, tanggalBalasan);
        return 1;
    }

    public List<Ulasan> getListUlasan(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        List<Ulasan> listUlasan = ulasanDAO.searchUlasanByIdPenjual(penjual.getIDPenjual());
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        listUlasan.sort(Comparator.comparing((Ulasan ulasan)  -> LocalDate.parse(ulasan.getTanggalUlasan(), timeFormat)).reversed());
        return listUlasan;
    }

    public BalasanUlasan getBalasanUlasanByIDUlasan(int idUlasan) {
        BalasanUlasan balasanUlasan = balasanUlasanDAO.searchBalasanUlasanByIDUlasan(idUlasan);
        return balasanUlasan;
    }
}
