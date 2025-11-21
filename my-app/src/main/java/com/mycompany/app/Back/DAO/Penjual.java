package com.mycompany.app.Back.DAO;

public class Penjual {
    private int idPenjual;
    private String namaPenjual;
    private String passwordPenjual;
    private int statusPenjual;
    private int postPenjual;
    private int saldoPenjual;

    public Penjual(int idPenjual, String namaPenjual, String passwordPenjual, int statusPenjual, int postPenjual, int saldoPenjual) {
        this.idPenjual = idPenjual;
        this.namaPenjual = namaPenjual;
        this.passwordPenjual = passwordPenjual;
        this.statusPenjual = statusPenjual;
        this.postPenjual = postPenjual;
        this.saldoPenjual = saldoPenjual;
    }

    public Penjual(String namaPenjual, String passwordPenjual, int statusPenjual, int postPenjual, int saldoPenjual) {
        this(0, namaPenjual, passwordPenjual, statusPenjual, postPenjual, saldoPenjual);
    }

    public int getIDPenjual() {
        return idPenjual;
    }

    public String getNamaPenjual() {
        return namaPenjual;
    }

    public String getPasswordPenjual() {
        return passwordPenjual;
    }

    public int getStatusPenjual() {
        return statusPenjual;
    }

    public int getPostPenjual() {
        return postPenjual;
    }

    public int getSaldoPenjual() {
        return saldoPenjual;
    }

    public void setIDPenjual(int idPenjual) {
        this.idPenjual = idPenjual;
    }

    public void setNamaPenjual(String namaPenjual) {
        this.namaPenjual = namaPenjual;
    }

    public void setPasswordPenjual(String passwordPenjual) {
        this.passwordPenjual = passwordPenjual;
    }

    public void setStatusPenjual(int statusPenjual) {
        this.statusPenjual = statusPenjual;
    }

    public void setPostPenjual(int postPenjual) {
        this.postPenjual = postPenjual;
    }

    public void setSaldoPenjual(int saldoPenjual) {
        this.saldoPenjual = saldoPenjual;
    }

    public void createPenjualLocal(int idPenjual, String namaPenjual, String passwordPenjual, int statusPenjual, int postPenjual, int saldoPenjual) {
        setIDPenjual(idPenjual);
        setNamaPenjual(namaPenjual);
        setPasswordPenjual(passwordPenjual);
        setStatusPenjual(statusPenjual);
        setPostPenjual(postPenjual);
        setSaldoPenjual(saldoPenjual);
    }
}
