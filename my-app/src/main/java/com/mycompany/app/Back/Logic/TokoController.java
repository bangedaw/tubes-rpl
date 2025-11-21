package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

public class TokoController {
    private BahanDAO bahanDAO;
    private PenjualDAO penjualDAO;
    
    public TokoController() {
        this.bahanDAO = new BahanDAO();
        this.penjualDAO = new PenjualDAO();
    }

    // public getPopularBahan(int idPenjual) {

    // }
}
