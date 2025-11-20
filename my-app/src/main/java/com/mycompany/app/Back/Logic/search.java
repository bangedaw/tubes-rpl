package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

public class search {
    private PenjualDAO penjualDAO;
    private BahanDAO bahanDAO;

    public search() {
        this.penjualDAO = new PenjualDAO();
        this.bahanDAO = new BahanDAO();
    }

}
