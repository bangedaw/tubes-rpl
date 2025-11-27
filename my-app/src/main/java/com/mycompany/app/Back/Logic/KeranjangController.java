package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

import java.util.ArrayList;
import java.util.List;

public class KeranjangController {
    private PesananDAO pesananDAO;
    private BahanDAO bahanDAO;
    private DaftarPesananDAO daftarPesananDAO;
    private PelangganDAO pelangganDAO;
    private PenjualDAO penjualDAO;
    private PengirimanController pengirimanController;


    public KeranjangController() {
        this.pesananDAO = new PesananDAO();
        this.bahanDAO = new BahanDAO();
        this.daftarPesananDAO = new DaftarPesananDAO();
        this.pelangganDAO = new PelangganDAO();
        this.penjualDAO = new PenjualDAO();
        this.pengirimanController = new PengirimanController();
    }

    /**
     * 
     * @param namaPelanggan
     * @return
     * 1 - success, 2 - sudah ada pesanan ongoing, 3 - sudah ada pesanan dari toko lain, 4 - freak
     */
    public int createKeranjang (String namaPelanggan, String namaPenjual) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        
        if (pesanan == null) {
            pesananDAO.createPesanan(penjual.getIDPenjual(), pelanggan.getIdPelanggan(), WaktuTanggalController.getCurrentDate(),Pesanan.statusPesananEnum.ONGOING.ordinal(), 0, Pesanan.detailEnum.PADDING.ordinal());
            return 1;
        }
        
        if (pesanan.getDetailStatusPesanan() != Pesanan.detailEnum.PADDING.ordinal()) {
            return 2;
        }

        Penjual currentPenjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());

        if (!penjual.getNamaPenjual().equals(currentPenjual.getNamaPenjual())) {
            return 3;
        }
        return 4;
    }

    /**
     * 
     * @param namaPelanggan
     * @param namaBahan
     * @return
     * 1 - success, 2 - stok bahan habis
     */
    public int addBahanQuantityToKeranjang (String namaPelanggan, String namaBahan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());
        Bahan bahan = bahanDAO.searchBahanByNameAndIDPenjual(namaBahan, penjual.getIDPenjual());

        if (bahan.getStok() == 0) {
            return 2;
        }

        bahan.setStok(bahan.getStok() - 1);
        bahanDAO.editBahan(bahan);

        DaftarPesanan daftarPesanan = daftarPesananDAO.searchDaftarPesananByIDBahanAndIDPesanan(bahan.getIdBahan(), pesanan.getIdPesanan());

        if (daftarPesanan == null) {
            daftarPesananDAO.createDaftarPesanan(pesanan.getIdPesanan(), bahan.getIdBahan(), namaBahan, 1, bahan.getHarga());
            return 1;
        }
        else {
            daftarPesanan.setJumlahBahan(daftarPesanan.getJumlahBahan() + 1);
            daftarPesananDAO.editDaftarPesanan(daftarPesanan);
            return 1;
        }
    }

    /**
     * 
     * @param namaPelanggan
     * @param namaBahan
     * @return
     * 1 - success, 2 - JIC : jumlah bahan pada keranjang sudah nol
     */
    public int subtractBahanQuantityFromKeranjang(String namaPelanggan, String namaBahan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());
        Bahan bahan = bahanDAO.searchBahanByNameAndIDPenjual(namaBahan, penjual.getIDPenjual());

        DaftarPesanan daftarPesanan = daftarPesananDAO.searchDaftarPesananByIDBahanAndIDPesanan(bahan.getIdBahan(), pesanan.getIdPesanan());

        if (daftarPesanan.getJumlahBahan() == 0) {
            daftarPesananDAO.deleteDaftarPesanan(daftarPesanan.getIdDaftarPesanan());
            return 2;
        }
        else if (daftarPesanan.getJumlahBahan() == 1) {
            bahan.setStok(bahan.getStok() + 1);
            bahanDAO.editBahan(bahan);
            daftarPesananDAO.deleteDaftarPesanan(daftarPesanan.getIdDaftarPesanan());
            return 1;
        }
        else {
            bahan.setStok(bahan.getStok() + 1);
            bahanDAO.editBahan(bahan);
            daftarPesanan.setJumlahBahan(daftarPesanan.getJumlahBahan() - 1);
            daftarPesananDAO.editDaftarPesanan(daftarPesanan);
            return 1;
        }
    }

    /**
     * 
     * @param namaPelanggan
     * @return
     * 1 - success, 2 - pesanan null
     */
    public int deleteKeranjang(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        
        if (pesanan == null) {
            return 2;
        }

        List<DaftarPesanan> listDaftarPesanan = daftarPesananDAO.getAllDaftarPesananFromID(pesanan.getIdPesanan());
        for (DaftarPesanan daftarPesanan : listDaftarPesanan) {
            Bahan bahan = bahanDAO.searchBahanByID(daftarPesanan.getIdBahan());
            bahan.setStok(bahan.getStok() + daftarPesanan.getJumlahBahan());
            bahanDAO.editBahan(bahan);
        }

        daftarPesananDAO.deleteAllDaftarPesananFromIDPesanan(pesanan.getIdPesanan());
        pesananDAO.deletePesanan(pesanan.getIdPesanan());
        return 1;
    }

    /**
     * 
     * @param namaPelanggan
     * @param tipePengiriman : 1 - reguler, 2 - ambil sendiri
     * @param metodePembayaran : "Saldo", "Tunai"
     * @return
     * 1 - success, 2 - keranjang sudah di finalisasi, 3 - saldo tidak cukup
     */
    public int finalizeKeranjang(String namaPelanggan, int tipePengiriman, String metodePembayaran) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());
        int hargaOngkos;
        if (tipePengiriman == 1) {
            hargaOngkos = pengirimanController.countOngkos(namaPelanggan);
        }
        else {
            hargaOngkos = 0;
        }
        int hargaTotalBahan = getTotalHargaBahan(namaPelanggan);

        if (pesanan.getDetailStatusPesanan() != Pesanan.detailEnum.PADDING.ordinal()) {
            return 2;
        }

        if (pelanggan.getSaldoPelanggan() < hargaTotalBahan + hargaOngkos && metodePembayaran.equals("SALDO")) {
            return 3;
        }


        pesanan.setDetailStatusPesanan(Pesanan.detailEnum.PENDING.ordinal());
        pesanan.setTotalHargaPesanan(hargaOngkos + hargaTotalBahan);
        pesananDAO.editPesanan(pesanan);
        return 1;
    }

    public List<DaftarPesanan> getListBahanKeranjang(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        if (pesanan == null) {
            return null;
        }

        if (pesanan.getDetailStatusPesanan() != Pesanan.detailEnum.PADDING.ordinal()) {
            return null;
        }

        List<DaftarPesanan> listDaftarPesanan = daftarPesananDAO.getAllDaftarPesananFromID(pesanan.getIdPesanan());
        return listDaftarPesanan;
    }

    public int getQuantityBahanKeranjang(String namaPelanggan, String namaBahan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        if (pesanan == null) {
            return 1;
        }

        Penjual penjual = penjualDAO.searchPenjualByID(pesanan.getIdPenjual());
        Bahan bahan = bahanDAO.searchBahanByNameAndIDPenjual(namaBahan, penjual.getIDPenjual());
        DaftarPesanan daftarPesanan = daftarPesananDAO.searchDaftarPesananByIDBahanAndIDPesanan(bahan.getIdBahan(), pesanan.getIdPesanan());
        return daftarPesanan.getJumlahBahan();
    }

    /**
     * 
     * @param namaPelanggan
     * @return
     * -1 - no pesanan, else : success
     */
    public int getTotalHargaBahan(String namaPelanggan) {
        Pelanggan pelanggan = pelangganDAO.searchPelangganByName(namaPelanggan);
        Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());

        if (pesanan == null) {
            return 0;
        }

        if (pesanan.getDetailStatusPesanan() != Pesanan.detailEnum.PADDING.ordinal()) {
            return 0;
        }

        List<DaftarPesanan> listDaftarPesanan = daftarPesananDAO.getAllDaftarPesananFromID(pesanan.getIdPesanan());
        int totalHargaPesanan = 0;
        for (DaftarPesanan daftarPesanan : listDaftarPesanan) {
            totalHargaPesanan += daftarPesanan.getHargaBahan() * daftarPesanan.getJumlahBahan();
        }
        return totalHargaPesanan;

    }
}
