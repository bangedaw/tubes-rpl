package com.mycompany.app.Back.DAO;

public class Ulasan {
    private int idUlasan;
    private int idPenjual;
    private int idPelanggan;
    private int idPesanan;
    private String namaPenjual;
    private String namaPelanggan;
    private String isiUlasan;
    private String tanggalUlasan;
    private double ratingUlasan;

    public Ulasan(int idUlasan, int idPenjual, int idPelanggan, int idPesanan, String namaPenjual, String namaPelanggan, String isiUlasan, String tanggalUlasan, double ratingUlasan) {
        this.idUlasan = idUlasan;
        this.idPenjual = idPenjual;
        this.idPelanggan = idPelanggan;
        this.idPesanan = idPesanan;
        this.namaPenjual = namaPenjual;
        this.namaPelanggan = namaPelanggan;
        this.isiUlasan = isiUlasan;
        this.tanggalUlasan = tanggalUlasan;
        this.ratingUlasan = ratingUlasan;
    }

    public Ulasan(int idPenjual, int idPelanggan, int idPesanan, String namaPenjual, String namaPelanggan, String isiUlasan, String tanggalUlasan, double ratingUlasan) {
        this(0, idPenjual, idPelanggan, idPesanan, namaPenjual, namaPelanggan, isiUlasan, tanggalUlasan, ratingUlasan);
    }

    public int getIdUlasan() {
        return idUlasan;
    }

    public int getIdPenjual() {
        return idPenjual;
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public String getNamaPenjual() {
        return namaPenjual;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getIsiUlasan() {
        return isiUlasan;
    }

    public String getTanggalUlasan() {
        return tanggalUlasan;
    }

    public double getRatingUlasan() {
        return ratingUlasan;
    }

    public void setIdUlasan(int idUlasan) {
        this.idUlasan = idUlasan;
    }

    public void setIdPenjual(int idPenjual) {
        this.idPenjual = idPenjual;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public void setNamaPenjual(String namaPenjual) {
        this.namaPenjual = namaPenjual;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public void setIsiUlasan(String isiUlasan) {
        this.isiUlasan = isiUlasan;
    }

    public void setTanggalUlasan(String tanggalUlasan) {
        this.tanggalUlasan = tanggalUlasan;
    }

    public void setRatingUlasan(double ratingUlasan) {
        this.ratingUlasan = ratingUlasan;
    }

    public void createUlasanLocal(int idUlasan, int idPenjual, int idPelanggan, int idPesanan, String namaPenjual, String namaPelanggan, String isiUlasan, String tanggalUlasan, double ratingUlasan) {
        setIdUlasan(idUlasan);
        setIdPenjual(idPenjual);
        setIdPelanggan(idPelanggan);
        setIdPesanan(idPesanan);
        setNamaPenjual(namaPenjual);
        setNamaPelanggan(namaPelanggan);
        setIsiUlasan(isiUlasan);
        setTanggalUlasan(tanggalUlasan);
        setRatingUlasan(ratingUlasan);
    }
}
