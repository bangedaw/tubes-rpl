package com.mycompany.app.Back.DAO;

public class Pelanggan {
    private int idPelanggan;
    private String namaPelanggan;
    private String passwordPelanggan;
    private double coorX;
    private double coorY;
    private int saldoPelanggan;

    public Pelanggan(int idPelanggan, String namaPelanggan, String passwordPelanggan, double coorX, double coorY, int saldoPelanggan) {
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
        this.passwordPelanggan = passwordPelanggan;
        this.coorX = coorX;
        this.coorY = coorY;
        this.saldoPelanggan = saldoPelanggan;
    }

    public Pelanggan(String namaPelanggan, String passwordPelanggan, double coorX, double coorY, int saldoPelanggan) {
        this(0, namaPelanggan, passwordPelanggan, coorX, coorY, saldoPelanggan);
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

    public double getCoorX() {
        return coorX;
    }

    public double getCoorY() {
        return coorY;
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

    public void setCoorX(double coorX) {
        this.coorX = coorX;
    }

    public void setCoorY(double coorY) {
        this.coorY = coorY;
    }

    public void setSaldoPelanggan(int saldoPelanggan) {
        this.saldoPelanggan = saldoPelanggan;
    }

    public void createPelangganLocal(int idPelanggan, String namaPelanggan, String passwordPelanggan, double coorX, double coorY, int saldoPelanggan) {
        setIdPelanggan(idPelanggan);
        setNamaPelanggan(namaPelanggan);
        setPasswordPelanggan(passwordPelanggan);
        setCoorX(coorX);
        setCoorY(coorY);
        setSaldoPelanggan(saldoPelanggan);
    }
}
