package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TokoController {
    private BahanDAO bahanDAO;
    private PenjualDAO penjualDAO;
    private TokoDAO tokoDAO;
    private PesananDAO pesananDAO;
    private UlasanDAO ulasanDAO;
    
    public TokoController() {
        this.bahanDAO = new BahanDAO();
        this.penjualDAO = new PenjualDAO();
        this.tokoDAO = new TokoDAO();
        this.pesananDAO = new PesananDAO();
        this.ulasanDAO = new UlasanDAO();
    }

    // umum
    /**
     * 
     * @param namaPenjual
     * @return
     * 1 - success, 2 - toko not found
     */
    public int addViewToko(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Toko toko = tokoDAO.searchTokoByIDPenjual(penjual.getIDPenjual());
        if (toko == null) {
            return 2;
        }
        toko.setViews(toko.getViews()+1);
        tokoDAO.editToko(toko);
        return 1;
    }

    /**
     * 
     * @param namaBahan
     * @param namaPenjual
     * @return
     * 1 - success, 2 - bahan null
     */
    public int addViewBahan(String namaBahan, String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Bahan bahan = bahanDAO.searchBahanByNameAndIDPenjual(namaBahan, penjual.getIDPenjual());
        if (bahan == null) {
            return 2;
        }
        bahan.setViewBahan(bahan.getViewBahan()+1);
        bahanDAO.editBahan(bahan);
        return 1;
    }

    public List<Toko> getTop20Toko() {
        List<Toko> listToko = tokoDAO.getAllToko();
        listToko.sort(Comparator.comparingInt(Toko::getViews).reversed());
        int batas = Math.min(20, listToko.size());
        return new ArrayList<>(listToko.subList(0, batas));
    }

    public List<Bahan> getTop20Bahan() {
        List<Bahan> listBahan = bahanDAO.getAllBahan();
        listBahan.sort(Comparator.comparingInt(Bahan::getViewBahan).reversed());
        int batas = Math.min(20, listBahan.size());
        return new ArrayList<>(listBahan.subList(0, batas));
    }

    public List<Toko> getTopAllToko() {
        List<Penjual> listPenjual = penjualDAO.getAllPenjual();
        listPenjual.removeIf(penjual -> penjual.getStatusPenjual() == Penjual.statusPenjualEnum.CLOSED.ordinal());

        List<Toko> listToko = new ArrayList<>();
        for (Penjual penjual : listPenjual) {
            Toko toko = tokoDAO.searchTokoByIDPenjual(penjual.getIDPenjual());
            if (toko != null) {
                listToko.add(toko);
            }
        }

        listToko.sort(Comparator.comparingInt(Toko::getViews).reversed());

        return listToko;
    }

    public List<Bahan> getTopAllBahan() {
        List<Penjual> listPenjual = penjualDAO.getAllPenjual();
        listPenjual.removeIf(
            penjual -> penjual.getStatusPenjual() == Penjual.statusPenjualEnum.CLOSED.ordinal()
        );

        List<Bahan> listBahan = new ArrayList<>();

        for (Penjual penjual : listPenjual) {
            List<Bahan> listBahanTemp = bahanDAO.getAllBahanFromPenjual(penjual.getIDPenjual());
            if (listBahanTemp != null) {
                listBahan.addAll(listBahanTemp);
            }
        }
        return listBahan;
    }



    // logic ui toko

    public Bahan getDataBahan(String namaBahan, String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Bahan bahan = bahanDAO.searchBahanByNameAndIDPenjual(namaBahan, penjual.getIDPenjual());
        return bahan;
    }

    public Toko getDataToko(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Toko toko = tokoDAO.searchTokoByIDPenjual(penjual.getIDPenjual());
        return toko;
    }

    public List<Bahan> getAllBahanToko(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        List<Bahan> listBahan = bahanDAO.getAllBahanFromPenjual(penjual.getIDPenjual());
        listBahan.sort(Comparator.comparingInt(Bahan::getViewBahan).reversed());
        return listBahan;
    }

    public List<Pesanan> getAllPesananOngoingToko(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        List<Pesanan> listPesanan = pesananDAO.getPesananOngoingByIDPenjual(penjual.getIDPenjual());
        return listPesanan;
    }

    /**
     * 
     * @param namaPenjual
     * @param deskripsiToko
     * @param imagePathToko
     * @return
     * 1 - success, 2 - toko null
     */
    public int editToko(String namaPenjual, String deskripsiToko, String imagePathToko) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Toko toko = tokoDAO.searchTokoByIDPenjual(penjual.getIDPenjual());

        if (toko == null) {
            return 2;
        }

        toko.setDescription(deskripsiToko);
        toko.setImagePath(imagePathToko);
        tokoDAO.editToko(toko);
        return 1;
    }

    // logic isi bahan
    /**
     * 
     * @param namaPenjual
     * @param namaBahan
     * @param stok
     * @param harga
     * @param imagePath
     * @param deskripsiBahan
     * @return
     * 1 - success, 2 - sudah ada bahan dengan nama yang sama, 3 - stok minus, 4 - bahan minus
     */
    public int createBahanController(String namaPenjual, String namaBahan, int stok, int harga, String imagePath, String deskripsiBahan) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Bahan bahan = bahanDAO.searchBahanByNameAndIDPenjual(namaBahan, penjual.getIDPenjual());

        if (bahan != null) {
            return 2;
        }
        else if (stok < 0) {
            return 3;
        }
        else if (harga < 0) {
            return 4;
        }
        else {
            bahanDAO.createBahan(penjual.getIDPenjual(), namaPenjual, namaBahan, stok, harga, imagePath, 0, deskripsiBahan);
            return 1;
        }
    }

    /**
     * 
     * @param namaPenjual
     * @param namaBahan
     * @return
     * 1 - success, 2 - bahan tidak ditemukan
     */
    public int deleteBahanController(String namaPenjual, String namaBahan) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Bahan bahan = bahanDAO.searchBahanByNameAndIDPenjual(namaBahan, penjual.getIDPenjual());
        if (bahan == null) {
            return 2;
        }
        else {
            bahanDAO.deleteBahan(bahan.getIdBahan());
            return 1;
        }
    }

    /**
     * 
     * @param namaPenjual
     * @param namaBahan
     * @param stok
     * @param harga
     * @param imagePath
     * @param deskripsiBahan
     * @return
     * 1 - success, 2 - stok minus, 3 - harga minus
     */
    public int editBahanController(String namaPenjual, String namaBahan, int stok, int harga, String imagePath, String deskripsiBahan) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        Bahan bahan = bahanDAO.searchBahanByNameAndIDPenjual(namaBahan, penjual.getIDPenjual());

        if (stok < 0) {
            return 2;
        }
        if (harga < 0) {
            return 3;
        }

        bahan.setIdPenjual(penjual.getIDPenjual());
        bahan.setNamaPenjual(namaPenjual);
        bahan.setNamaBahan(namaBahan);
        bahan.setStok(stok);
        bahan.setHarga(harga);
        bahan.setImagePath(imagePath);
        bahan.setDeskripsiBahan(deskripsiBahan);
        bahanDAO.editBahan(bahan);
        return 1;
    }

    public void closeToko(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        penjual.setStatusPenjual(Penjual.statusPenjualEnum.CLOSED.ordinal());
        penjualDAO.editPenjual(penjual);
    }

    public void openToko(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        penjual.setStatusPenjual(Penjual.statusPenjualEnum.OPEN.ordinal());
        penjualDAO.editPenjual(penjual);
    }

    public boolean isTokoOpen(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        return penjual.getStatusPenjual() == Penjual.statusPenjualEnum.OPEN.ordinal();
    }

    public boolean isTokoClosed(String namaPenjual) {
        Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
        return penjual.getStatusPenjual() == Penjual.statusPenjualEnum.CLOSED.ordinal();
    }

    // public int getAvgRatingToko(String namaPenjual) {
    //     Penjual penjual = penjualDAO.searchPenjualByName(namaPenjual);
    //     List<Ulasan> listUlasan = ulasanDAO.searchUlasanByIdPenjual(penjual.getIDPenjual());
    //     if (listUlasan == null || listUlasan.isEmpty()) {
    //         return 0;
    //     }

    //     double totalRating = 0;
    //     int jumlahRating = 0;
    //     for (Ulasan ulasan : listUlasan) {
    //         totalRating += ulasan.getRatingUlasan();
    //         jumlahRating++;
    //     }
    // }


}

