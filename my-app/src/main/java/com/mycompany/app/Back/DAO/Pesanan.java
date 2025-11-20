package com.mycompany.app.Back.DAO;

public class Pesanan {
    private int idPesanan;
    private int idPenjual;
    private int idPelanggan;
    private int statusPesanan;
    private int totalHargaPesanan;

    public Pesanan(int idPesanan, int idPenjual, int idPelanggan, int statusPesanan, int totalHargaPesanan) {
        this.idPesanan = idPesanan;
        this.idPenjual = idPenjual;
        this.idPelanggan = idPelanggan;
        this.statusPesanan = statusPesanan;
        this.totalHargaPesanan = totalHargaPesanan;
    }

    public Pesanan(int idPenjual, int idPelanggan, int statusPesanan, int totalHargaPesanan) {
        this(0, idPenjual, idPelanggan, statusPesanan, totalHargaPesanan);
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public int getIdPenjual() {
        return idPenjual;
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public int getStatusPesanan() {
        return statusPesanan;
    }

    public int getTotalHargaPesanan() {
        return totalHargaPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public void setIdPenjual(int idPenjual) {
        this.idPenjual = idPenjual;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public void setStatusPesanan(int statusPesanan) {
        this.statusPesanan = statusPesanan;
    }

    public void setTotalHargaPesanan(int totalHargaPesanan) {
        this.totalHargaPesanan = totalHargaPesanan;
    }
    
    public void createPesananLocal(int idPesanan, int idPenjual, int idPelanggan, int statusPesanan, int totalHargaPesanan) {
        setIdPesanan(idPesanan);
        setIdPenjual(idPenjual);
        setIdPelanggan(idPelanggan);
        setStatusPesanan(statusPesanan);
        setTotalHargaPesanan(totalHargaPesanan);
    }
}
