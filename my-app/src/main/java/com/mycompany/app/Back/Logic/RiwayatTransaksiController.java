package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.time.LocalDate;

public class RiwayatTransaksiController {
    private TransaksiPesananDAO transaksiPesananDAO;
    private List<TransaksiPesanan> listTransaksi;

    public RiwayatTransaksiController () {
        this.transaksiPesananDAO = new TransaksiPesananDAO();
        this.listTransaksi = new ArrayList<>();
    }

    public List<TransaksiPesanan> findTransaksiByIDPenjualSorted(int idPengguna, int tipePengguna) {
        List<TransaksiPesanan> temp = transaksiPesananDAO.searchTransaksiPesananByIDPengguna(idPengguna, tipePengguna);
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        temp.sort(Comparator.comparing(t -> LocalDate.parse(t.getTanggalTransaksi(), timeFormat)));
        return temp;
    }

}
