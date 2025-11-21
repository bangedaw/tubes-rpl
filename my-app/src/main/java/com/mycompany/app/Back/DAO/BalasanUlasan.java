package com.mycompany.app.Back.DAO;

public class BalasanUlasan {
    private int idBalasan;
    private int idPenjual;
    private int idPelanggan;
    private int idUlasan;
    private String isiBalasan;
    private String tanggalBalasan;

    public BalasanUlasan(int idBalasan, int idPenjual, int idPelanggan, int idUlasan, String isiBalasan, String tanggalBalasan) {
        this.idBalasan = idBalasan;
        this.idPenjual = idPenjual;
        this.idPelanggan = idPelanggan;
        this.idUlasan = idUlasan;
        this.isiBalasan = isiBalasan;
        this.tanggalBalasan = tanggalBalasan;
    }

    public BalasanUlasan(int idPenjual, int idPelanggan, int idUlasan, String isiBalasan, String tanggalBalasan) {
        this(0, idPenjual, idPelanggan, idUlasan, isiBalasan, tanggalBalasan);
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

    public void setIsiBalasan(String isiBalasan) {
        this.isiBalasan = isiBalasan;
    }

    public void setTanggalBalasan(String tanggalBalasan) {
        this.tanggalBalasan = tanggalBalasan;
    }

    public void createBalasanUlasanLocal(int idBalasan, int idPenjual, int idPelanggan, int idUlasan, String isiBalasan, String tanggalBalasan) {
        setIdBalasan(idBalasan);
        setIdPenjual(idPenjual);
        setIdPelanggan(idPelanggan);
        setIdUlasan(idUlasan);
        setIsiBalasan(isiBalasan);
        setTanggalBalasan(tanggalBalasan);
    }
}
