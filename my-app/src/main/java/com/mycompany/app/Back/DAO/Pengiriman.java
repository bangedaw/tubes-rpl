package com.mycompany.app.Back.DAO;

public class Pengiriman {
    private int idPengiriman;
    private int idPesanan;
    private int metodePengiriman;
    private int postPelanggan;
    private int postPenjual;
    private int statusPengiriman;

    public Pengiriman(int idPengiriman, int idPesanan, int metodePengiriman, int postPelanggan, int postPenjual, int statusPengiriman) {
        this.idPengiriman = idPengiriman;
        this.idPesanan = idPesanan;
        this.metodePengiriman = metodePengiriman;
        this.postPelanggan = postPelanggan;
        this.postPenjual = postPenjual;
        this.statusPengiriman = statusPengiriman;
    }

    public Pengiriman(int idPesanan, int metodePengiriman, int postPelanggan, int postPenjual, int statusPengiriman) {
        this(0, idPesanan, metodePengiriman, postPelanggan, postPenjual, statusPengiriman);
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

    public int getPostPelanggan() {
        return postPelanggan;
    }

    public int getPostPenjual() {
        return postPenjual;
    }

    public int getStatusPengiriman() {
        return statusPengiriman;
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

    public void setPostPelanggan(int postPelanggan) {
        this.postPelanggan = postPelanggan;
    }

    public void setPostPenjual(int postPenjual) {
        this.postPenjual = postPenjual;
    }

    public void setStatusPengiriman(int statusPengiriman) {
        this.statusPengiriman = statusPengiriman;
    }

    public void createPengirimanLocal(int idPengiriman, int idPesanan, int metodePengiriman, int postPelanggan, int postPenjual, int statusPengiriman) {
        setIdPengiriman(idPengiriman);
        setIdPesanan(idPesanan);
        setMetodePengiriman(metodePengiriman);
        setPostPelanggan(postPelanggan);
        setPostPenjual(postPenjual);
        setStatusPengiriman(statusPengiriman);
    }
}
