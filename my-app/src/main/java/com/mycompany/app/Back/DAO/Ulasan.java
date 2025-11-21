package com.mycompany.app.Back.DAO;

public class Ulasan {
    private int idUlasan;
    private int idPenjual;
    private int idPelanggan;
    private String isiUlasan;
    private String tanggalUlasan;

    public Ulasan(int idUlasan, int idPenjual, int idPelanggan, String isiUlasan, String tanggalUlasan) {
        this.idUlasan = idUlasan;
        this.idPenjual = idPenjual;
        this.idPelanggan = idPelanggan;
        this.isiUlasan = isiUlasan;
        this.tanggalUlasan = tanggalUlasan;
    }

    public Ulasan(int idPenjual, int idPelanggan, String isiUlasan, String tanggalUlasan) {
        this(0, idPenjual, idPelanggan, isiUlasan, tanggalUlasan);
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

    public String getIsiUlasan() {
        return isiUlasan;
    }

    public String getTanggalUlasan() {
        return tanggalUlasan;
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

    public void setIsiUlasan(String isiUlasan) {
        this.isiUlasan = isiUlasan;
    }

    public void setTanggalUlasan(String tanggalUlasan) {
        this.tanggalUlasan = tanggalUlasan;
    }

    public void createUlasanLocal(int idUlasan, int idPenjual, int idPelanggan, String isiUlasan, String tanggalUlasan) {
        setIdUlasan(idUlasan);
        setIdPenjual(idPenjual);
        setIdPelanggan(idPelanggan);
        setIsiUlasan(isiUlasan);
        setTanggalUlasan(tanggalUlasan);
    }
}
