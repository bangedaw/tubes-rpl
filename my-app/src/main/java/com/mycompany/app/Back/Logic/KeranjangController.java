package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.BahanDAO;
import com.mycompany.app.Back.DAO.DaftarPesanan;
import com.mycompany.app.Back.DAO.PesananDAO;
import com.mycompany.app.Back.DAO.Bahan;

import java.util.ArrayList;
import java.util.List;

public class KeranjangController {
    private PesananDAO pesananDAO;
    private List<DaftarPesanan> keranjang;
    private BahanDAO bahanDAO;


    public KeranjangController() {
        this.pesananDAO = new PesananDAO();
        this.keranjang = new ArrayList<>();
        this.bahanDAO = new BahanDAO();
    }

    public void addToKeranjang(int idBahan, int idPesanan) {
        Bahan bahan = bahanDAO.searchBahanByID(idBahan);
        keranjang.add(new DaftarPesanan(idPesanan, idBahan, bahan.getNamaBahan(), 1, bahan.getHarga()));
    }

    // public void kurangiKeranjang(int idBahan, int idPesanan) {

    // }


    
}
