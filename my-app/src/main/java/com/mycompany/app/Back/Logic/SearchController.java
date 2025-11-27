package com.mycompany.app.Back.Logic;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.mycompany.app.Back.DAO.*;

public class SearchController {
    private PenjualDAO penjualDAO;
    private BahanDAO bahanDAO;
    private TokoDAO tokoDAO;

    public SearchController() {
        this.penjualDAO = new PenjualDAO();
        this.bahanDAO = new BahanDAO();
        this.tokoDAO = new TokoDAO();
    }

    public List<Toko> searchPenjualControl(String namaPenjual) {
        List<Toko> listToko = tokoDAO.searchTokoByPartialName(namaPenjual);
        listToko.sort(Comparator.comparingInt(Toko::getViews).reversed());

        listToko.removeIf(toko -> {
            Penjual penjual = penjualDAO.searchPenjualByID(toko.getIdPenjual());
            return penjual == null || penjual.getStatusPenjual() == Penjual.statusPenjualEnum.CLOSED.ordinal();
        });
        return listToko;
    }

    public List<Bahan> searchBahanControl(String namaBahan) {
        List<Bahan> listBahan = bahanDAO.searchBahanByPartialName(namaBahan);
        listBahan.sort(Comparator.comparingInt(Bahan::getViewBahan).reversed());

        listBahan.removeIf(bahan -> {
            Penjual penjual = penjualDAO.searchPenjualByID(bahan.getIdPenjual());
            return penjual == null || penjual.getStatusPenjual() == Penjual.statusPenjualEnum.CLOSED.ordinal();
        });

        return listBahan;
    }

}
