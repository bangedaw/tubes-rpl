package com.mycompany.app.Back.Logic;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.app.Back.DAO.*;

public class SearchController {
    private PenjualDAO penjualDAO;
    private BahanDAO bahanDAO;
    private List<Penjual> listPenjual;
    private List<Bahan> listBahan;

    public SearchController() {
        this.penjualDAO = new PenjualDAO();
        this.bahanDAO = new BahanDAO();
        this.listPenjual = new ArrayList<>();
        this.listBahan = new ArrayList<>();
    }

    /**
     * 
     * @param namaPenjual
     * @return
     * 1 - Success
     * 2 - Nothing found
     */
    public int searchPenjualControl(String namaPenjual) {
        this.listPenjual = penjualDAO.searchPenjualByPartialName(namaPenjual);
        if (listPenjual.isEmpty()) {
            return 2;
        }
        else {
            return 1;
        }
    }

    /**
     * 
     * @param namaBahan
     * @return
     * 1 - Success
     * 2 - Nothing found
     */
    public int searchBahanControl(String namaBahan) {
        this.listBahan = bahanDAO.searchBahanByPartialName(namaBahan);
        if (listBahan.isEmpty()) {
            return 2;
        }
        else {
            return 1;
        }
    }
}
