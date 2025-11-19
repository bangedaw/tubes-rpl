package com.mycompany.app.Back;

public class Pelanggan {
    private int idPelanggan;
    private String namaPelanggan;
    private String passwordPelanggan;
    private int postPelanggan;

    public Pelanggan(int idPelanggan, String namaPelanggan, String passwordPelanggan, int postPelanggan) {
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
        this.passwordPelanggan = passwordPelanggan;
        this.postPelanggan = postPelanggan;
    }

    public Pelanggan(String namaPelanggan, String passwordPelanggan, int postPelanggan) {
        this(0, namaPelanggan, passwordPelanggan, postPelanggan);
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
}
