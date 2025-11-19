package com.mycompany.app.Back;

public class Penjual {
    private int idPenjual;
    private String namaPenjual;
    private String passwordPenjual;
    private int statusPenjual;
    private int postPenjual;

    public Penjual(int idPenjual, String namaPenjual, String passwordPenjual, int statusPenjual, int postPenjual) {
        this.idPenjual = idPenjual;
        this.namaPenjual = namaPenjual;
        this.passwordPenjual = passwordPenjual;
        this.statusPenjual = statusPenjual;
        this.postPenjual = postPenjual;
    }

    public Penjual(String namaPenjual, String passwordPenjual, int statusPenjual, int postPenjual) {
        this(0, namaPenjual, passwordPenjual, statusPenjual, postPenjual);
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
}
