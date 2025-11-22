package com.mycompany.app.Back.Logic;

import com.mycompany.app.Back.DAO.*;

public class dummyDataCreator {
    private BahanDAO bahanDAO;
    private BalasanUlasanDAO balasanUlasanDAO;
    private DaftarPesananDAO daftarPesananDAO;
    private PelangganDAO pelangganDAO;
    private PengirimanDAO pengirimanDAO;
    private PenjualDAO penjualDAO;
    private PesananDAO pesananDAO;
    private TokoDAO tokoDAO;
    private TransaksiPesananDAO transaksiPesananDAO;
    private UlasanDAO ulasanDAO;

    public dummyDataCreator() {
        this.bahanDAO = new BahanDAO();
        this.balasanUlasanDAO = new BalasanUlasanDAO();
        this.daftarPesananDAO = new DaftarPesananDAO();
        this.pelangganDAO = new PelangganDAO();
        this.pengirimanDAO = new PengirimanDAO();
        this.penjualDAO = new PenjualDAO();
        this.pesananDAO = new PesananDAO();
        this.tokoDAO = new TokoDAO();
        this.transaksiPesananDAO = new TransaksiPesananDAO();
        this.ulasanDAO = new UlasanDAO();
        createDummyBahan();
        createDummyPelanggan();
        createDummyPenjual();
        createDummyToko();
    }

    public void createDummyBahan() {
        // Penjual 1
        bahanDAO.createBahan(
                1,
                "Warung Sederhana",
                "Nasi Putih",
                100,
                5000,
                null,            // imagePath
                120,
                "Nasi putih hangat, pulen, cocok untuk segala lauk."
        );

        bahanDAO.createBahan(
                1,
                "Warung Sederhana",
                "Ayam Goreng",
                50,
                15000,
                null,            // imagePath
                95,
                "Ayam goreng bumbu kuning, digoreng renyah di luar, juicy di dalam."
        );

        bahanDAO.createBahan(
                1,
                "Warung Sederhana",
                "Tempe Goreng",
                80,
                4000,
                null,            // imagePath
                60,
                "Tempe goreng tepung gurih, cocok jadi lauk tambahan."
        );

        // Penjual 2
        bahanDAO.createBahan(
                2,
                "Dapur Bunda",
                "Sayur Asem",
                40,
                10000,
                null,            // imagePath
                70,
                "Sayur asem segar dengan kuah asam gurih, isi lengkap."
        );

        bahanDAO.createBahan(
                2,
                "Dapur Bunda",
                "Ikan Bakar",
                30,
                22000,
                null,            // imagePath
                85,
                "Ikan bakar bumbu kecap, dibakar sampai harum dan matang sempurna."
        );

        bahanDAO.createBahan(
                2,
                "Dapur Bunda",
                "Sambal Terasi",
                60,
                3000,
                null,            // imagePath
                110,
                "Sambal terasi pedas, cocok untuk semua lauk rumahan."
        );

        // Penjual 3
        bahanDAO.createBahan(
                3,
                "Kedai Malam",
                "Mie Goreng",
                70,
                13000,
                null,            // imagePath
                140,
                "Mie goreng spesial dengan topping telur, sosis, dan sayur."
        );

        bahanDAO.createBahan(
                3,
                "Kedai Malam",
                "Teh Manis Dingin",
                100,
                6000,
                null,            // imagePath
                150,
                "Teh manis dingin, segar, pakai es batu yang banyak."
        );

        bahanDAO.createBahan(
                3,
                "Kedai Malam",
                "Kopi Susu",
                80,
                8000,
                null,            // imagePath
                130,
                "Kopi susu creamy untuk nemenin begadang dan lembur tugas."
        );
    }

    public void createDummyPelanggan() {
        pelangganDAO.createPelanggan(
                "Andi Wijaya",
                "password123",
                10.5,
                20.0,
                150000
        );

        pelangganDAO.createPelanggan(
                "Budi Santoso",
                "budi123",
                12.0,
                18.5,
                75000
        );

        pelangganDAO.createPelanggan(
                "Citra Lestari",
                "citra456",
                8.0,
                22.5,
                200000
        );

        pelangganDAO.createPelanggan(
                "Dewi Kartika",
                "dewi789",
                15.0,
                25.0,
                50000
        );

        pelangganDAO.createPelanggan(
                "Eka Pratama",
                "eka000",
                9.5,
                19.0,
                120000
        );
    }

    public void createDummyPenjual() {
        int STATUS_PADDING = Penjual.statusPenjualEnum.PADDING.ordinal();
        int STATUS_OPEN    = Penjual.statusPenjualEnum.OPEN.ordinal();
        int STATUS_CLOSED  = Penjual.statusPenjualEnum.CLOSED.ordinal();

        penjualDAO.createPenjual(
                "Warung Sederhana",
                "warung123",
                STATUS_OPEN,
                10.0,
                20.0,
                500000
        );

        penjualDAO.createPenjual(
                "Dapur Bunda",
                "dapur456",
                STATUS_OPEN,
                12.5,
                18.0,
                750000
        );

        penjualDAO.createPenjual(
                "Kedai Malam",
                "kedai789",
                STATUS_OPEN,
                15.0,
                25.5,
                300000
        );

        penjualDAO.createPenjual(
                "Roti Pagi",
                "roti123",
                STATUS_PADDING,
                8.5,
                21.0,
                100000
        );

        penjualDAO.createPenjual(
                "Bakmie Enak",
                "bakmie555",
                STATUS_CLOSED,
                9.0,
                23.0,
                250000
        );
    }

    public void createDummyToko() {
        // Format: (idPenjual, namaPenjual, views, imagePath, description)

        tokoDAO.createToko(
                1,
                "Warung Sederhana",
                230,
                null,   // imagePath
                "Warung makan rumahan dengan menu sederhana tapi nagih. Cocok buat makan siang cepat dan hemat.",
                0
        );

        tokoDAO.createToko(
                2,
                "Dapur Bunda",
                180,
                null,   // imagePath
                "Masakan rumahan ala bunda: sayur asem, ikan bakar, sambal pedas, dan lauk lengkap untuk keluarga.",
                0
        );

        tokoDAO.createToko(
                3,
                "Kedai Malam",
                320,
                null,   // imagePath
                "Kedai yang buka sampai larut malam, sedia mie goreng, nasi goreng, kopi susu, dan teh manis dingin.",
                0
        );

        tokoDAO.createToko(
                4,
                "Roti Pagi",
                95,
                null,   // imagePath
                "Toko roti dan kue untuk sarapan: roti manis, roti isi, dan aneka pastry yang fresh dari oven.",
                0
        );

        tokoDAO.createToko(
                5,
                "Bakmie Enak",
                150,
                null,   // imagePath
                "Spesialis bakmie ayam, pangsit rebus, dan pangsit goreng dengan kuah kaldu gurih.",
                0
        );
    }
}
