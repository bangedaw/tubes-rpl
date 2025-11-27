package com.mycompany.app.Back.DAO;

public class Pengiriman {
    private int idPengiriman;
    private int idPesanan;
    private int metodePengiriman;
    private double coorXPelanggan;
    private double coorYPelanggan;
    private double coorXPenjual;
    private double coorYPenjual;
    private int statusPengiriman;
    private int ongkosPengiriman;
    private long sisaTimer;

    public enum statusPengirimanEnum {
        PADDING,
        ONGOING,
        DONE
    }

    // status pengiriman : 1 - ongoing, 2 - selesai
    // metode pengiriman : 2 - diantar, 1 - diambil

    public Pengiriman(int idPengiriman, int idPesanan, int metodePengiriman, double coorXPelanggan, double coorYPelanggan, double coorXPenjual, double coorYPenjual, int statusPengiriman, int ongkosPengiriman, long sisaTimer) {
        this.idPengiriman = idPengiriman;
        this.idPesanan = idPesanan;
        this.metodePengiriman = metodePengiriman;
        this.coorXPelanggan = coorXPelanggan;
        this.coorYPelanggan = coorYPelanggan;
        this.coorXPenjual = coorXPenjual;
        this.coorYPenjual = coorYPenjual;
        this.statusPengiriman = statusPengiriman;
        this.ongkosPengiriman = ongkosPengiriman;
        this.sisaTimer = sisaTimer;
    }

    public Pengiriman(int idPesanan, int metodePengiriman, double coorXPelanggan, double coorYPelanggan, double coorXPenjual, double coorYPenjual, int statusPengiriman, int ongkosPengiriman, long sisaTimer) {
        this(0, idPesanan, metodePengiriman, coorXPelanggan, coorYPelanggan, coorXPenjual, coorYPenjual, statusPengiriman, ongkosPengiriman, sisaTimer);
    }

    public int getIdPengiriman() {
        return idPengiriman;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public int getMetodePengiriman() {
        return metodePengiriman;
    }

    public double getCoorXPelanggan() {
        return coorXPelanggan;
    }

    public double getCoorYPelanggan() {
        return coorYPelanggan;
    }

    public double getCoorXPenjual() {
        return coorXPenjual;
    }

    public double getCoorYPenjual() {
        return coorYPenjual;
    }

    public int getStatusPengiriman() {
        return statusPengiriman;
    }

    public int getOngkosPengiriman() {
        return ongkosPengiriman;
    }

    public long getSisaTimer() {
        return sisaTimer;
    }

    public void setIdPengiriman(int idPengiriman) {
        this.idPengiriman = idPengiriman;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public void setMetodePengiriman(int metodePengiriman) {
        this.metodePengiriman = metodePengiriman;
    }

    public void setCoorXPelanggan(double coorXPelanggan) {
        this.coorXPelanggan = coorXPelanggan;
    }

    public void setCoorYPelanggan(double coorYPelanggan) {
        this.coorYPelanggan = coorYPelanggan;
    }

    public void setCoorXPenjual(double coorXPenjual) {
        this.coorXPenjual = coorXPenjual;
    }

    public void setCoorYPenjual(double coorYPenjual) {
        this.coorYPenjual = coorYPenjual;
    }

    public void setStatusPengiriman(int statusPengiriman) {
        this.statusPengiriman = statusPengiriman;
    }

    public void setOngkosPengiriman(int ongkosPengiriman) {
        this.ongkosPengiriman = ongkosPengiriman;
    }

    public void setSisaTimer(long sisaTimer) {
        this.sisaTimer = sisaTimer;
    }

    public void createPengirimanLocal(int idPengiriman, int idPesanan, int metodePengiriman, double coorXPelanggan, double coorYPelanggan, double coorXPenjual, double coorYPenjual, int statusPengiriman, int ongkosPengiriman, long sisaTimer) {
        setIdPengiriman(idPengiriman);
        setIdPesanan(idPesanan);
        setMetodePengiriman(metodePengiriman);
        setCoorXPelanggan(coorXPelanggan);
        setCoorYPelanggan(coorYPelanggan);
        setCoorXPenjual(coorXPenjual);
        setCoorYPenjual(coorYPenjual);
        setStatusPengiriman(statusPengiriman);
        setOngkosPengiriman(ongkosPengiriman);
        setSisaTimer(sisaTimer);
    }
}
