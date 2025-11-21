package com.mycompany.app.Back.DAO;

public class Pelanggan {
    private int idPelanggan;
    private String namaPelanggan;
    private String passwordPelanggan;
    private int postPelanggan;
    private int saldoPelanggan;

    public Pelanggan(int idPelanggan, String namaPelanggan, String passwordPelanggan, int postPelanggan, int saldoPelanggan) {
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
        this.passwordPelanggan = passwordPelanggan;
        this.postPelanggan = postPelanggan;
        this.saldoPelanggan = saldoPelanggan;
    }

    public Pelanggan(String namaPelanggan, String passwordPelanggan, int postPelanggan, int saldoPelanggan) {
        this(0, namaPelanggan, passwordPelanggan, postPelanggan, saldoPelanggan);
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getPasswordPelanggan() {
        return passwordPelanggan;
    }

    public int getPostPelanggan() {
        return postPelanggan;
    }

    public int getSaldoPelanggan() {
        return saldoPelanggan;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public void setPasswordPelanggan(String passwordPelanggan) {
        this.passwordPelanggan = passwordPelanggan;
    }

    public void setPostPelanggan(int postPelanggan) {
        this.postPelanggan = postPelanggan;
    }

    public void setSaldoPelanggan(int saldoPelanggan) {
        this.saldoPelanggan = saldoPelanggan;
    }

    public void createPelangganLocal(int idPelanggan, String namaPelanggan, String passwordPelanggan, int postPelanggan, int saldoPelanggan) {
        setIdPelanggan(idPelanggan);
        setNamaPelanggan(namaPelanggan);
        setPasswordPelanggan(passwordPelanggan);
        setPostPelanggan(postPelanggan);
        setSaldoPelanggan(saldoPelanggan);
    }
}
