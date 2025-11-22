package com.mycompany.app.Back.DAO;

public class Penjual {
    private int idPenjual;
    private String namaPenjual;
    private String passwordPenjual;
    private int statusPenjual;
    private double coorX;
    private double coorY;
    private int saldoPenjual;

    public enum statusPenjualEnum {
        PADDING, 
        OPEN, 
        CLOSED
    }

    public Penjual(int idPenjual, String namaPenjual, String passwordPenjual, int statusPenjual, double coorX, double coorY, int saldoPenjual) {
        this.idPenjual = idPenjual;
        this.namaPenjual = namaPenjual;
        this.passwordPenjual = passwordPenjual;
        this.statusPenjual = statusPenjual;
        this.coorX = coorX;
        this.coorY = coorY;
        this.saldoPenjual = saldoPenjual;
    }

    public Penjual(String namaPenjual, String passwordPenjual, int statusPenjual, double coorX, double coorY, int saldoPenjual) {
        this(0, namaPenjual, passwordPenjual, statusPenjual, coorX, coorY, saldoPenjual);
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

    public double getCoorX() {
        return coorX;
    }

    public double getCoorY() {
        return coorY;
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

    public void setCoorX(double coorX) {
        this.coorX = coorX;
    }

    public void setCoorY(double coorY) {
        this.coorY = coorY;
    }

    public void setSaldoPenjual(int saldoPenjual) {
        this.saldoPenjual = saldoPenjual;
    }

    public void createPenjualLocal(int idPenjual, String namaPenjual, String passwordPenjual, int statusPenjual, double coorX, double coorY, int saldoPenjual) {
        setIDPenjual(idPenjual);
        setNamaPenjual(namaPenjual);
        setPasswordPenjual(passwordPenjual);
        setStatusPenjual(statusPenjual);
        setCoorX(coorX);
        setCoorY(coorY);
        setSaldoPenjual(saldoPenjual);
    }
}
