package com.mycompany.app.Back.DAO;

public class BalasanUlasan {
    private int idBalasan;
    private int idPenjual;
    private int idPelanggan;
    private int idUlasan;
    private int idPesanan;
    private String namaPenjual;
    private String namaPelanggan;
    private String isiBalasan;
    private String tanggalBalasan;

    public BalasanUlasan(int idBalasan, int idPenjual, int idPelanggan, int idUlasan, int idPesanan, String namaPenjual, String namaPelanggan, String isiBalasan, String tanggalBalasan) {
        this.idBalasan = idBalasan;
        this.idPenjual = idPenjual;
        this.idPelanggan = idPelanggan;
        this.idUlasan = idUlasan;
        this.idPesanan = idPesanan;
        this.namaPenjual = namaPenjual;
        this.namaPelanggan = namaPelanggan;
        this.isiBalasan = isiBalasan;
        this.tanggalBalasan = tanggalBalasan;
    }

    public BalasanUlasan(int idPenjual, int idPelanggan, int idUlasan, int idPesanan, String namaPenjual, String namaPelanggan, String isiBalasan, String tanggalBalasan) {
        this(0, idPenjual, idPelanggan, idUlasan, idPesanan, namaPenjual, namaPelanggan, isiBalasan, tanggalBalasan);
    }

    public int getIdBalasan() {
        return idBalasan;
    }

    public int getIdPenjual() {
        return idPenjual;
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public int getIdUlasan() {
        return idUlasan;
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

    public String getIsiBalasan() {
        return isiBalasan;
    }

    public String getTanggalBalasan() {
        return tanggalBalasan;
    }

    public void setIdBalasan(int idBalasan) {
        this.idBalasan = idBalasan;
    }

    public void setIdPenjual(int idPenjual) {
        this.idPenjual = idPenjual;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public void setIdUlasan(int idUlasan) {
        this.idUlasan = idUlasan;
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

    public void setIsiBalasan(String isiBalasan) {
        this.isiBalasan = isiBalasan;
    }

    public void setTanggalBalasan(String tanggalBalasan) {
        this.tanggalBalasan = tanggalBalasan;
    }

    public void createBalasanUlasanLocal(int idBalasan, int idPenjual, int idPelanggan, int idUlasan, int idPesanan, String namaPenjual, String namaPelanggan, String isiBalasan, String tanggalBalasan) {
        setIdBalasan(idBalasan);
        setIdPenjual(idPenjual);
        setIdPelanggan(idPelanggan);
        setIdUlasan(idUlasan);
        setIdPesanan(idPesanan);
        setNamaPenjual(namaPenjual);
        setNamaPelanggan(namaPelanggan);
        setIsiBalasan(isiBalasan);
        setTanggalBalasan(tanggalBalasan);
    }
}
