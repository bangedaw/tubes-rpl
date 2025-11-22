package com.mycompany.app.Back.DAO;

public class TransaksiPesanan {
    private int idTransaksi;
    private int idPesanan;
    private String tanggalTransaksi;
    private String metodeTransaksi;
    private int nominalTransaksi;
    private String statusTransaksi;
    private int idSumber;
    private String namaSumber;
    private int idTujuan;
    private String namaTujuan;
    private int tipeSumber;
    private int tipeTujuan;
    private int jenisTransaksi;

    public enum statusTransaksiEnum {
        PADDING, 
        ONGOING, 
        DONE
    }

    public enum tipePengguna {
        PADDING, 
        PELANGGAN, 
        PENJUAL
    }
    // tipe tujuan dan sumber : 1 - Pelanggan, 2 - Penjual
    // jenis transaksi : (?)
    // metode transaksi : "SALDO", "CASH"

    public TransaksiPesanan(int idTransaksi, int idPesanan, String tanggalTransaksi, String metodeTransaksi, int nominalTransaksi, String statusTransaksi, int idSumber, String namaSumber, int idTujuan, String namaTujuan, int tipeSumber, int tipeTujuan, int jenisTransaksi) {
        this.idTransaksi = idTransaksi;
        this.idPesanan = idPesanan;
        this.tanggalTransaksi = tanggalTransaksi;
        this.metodeTransaksi = metodeTransaksi;
        this.nominalTransaksi = nominalTransaksi;
        this.statusTransaksi = statusTransaksi;
        this.idSumber = idSumber;
        this.namaSumber = namaSumber;
        this.idTujuan = idTujuan;
        this.namaTujuan = namaTujuan;
        this.tipeSumber = tipeSumber;
        this.tipeTujuan = tipeTujuan;
        this.jenisTransaksi = jenisTransaksi;
    }

    public TransaksiPesanan(int idPesanan, String tanggalTransaksi, String metodeTransaksi, int nominalTransaksi, String statusTransaksi, int idSumber, String namaSumber, int idTujuan, String namaTujuan, int tipeSumber, int tipeTujuan, int jenisTransaksi) {
        this(0, idPesanan, tanggalTransaksi, metodeTransaksi, nominalTransaksi, statusTransaksi, idSumber, namaSumber, idTujuan, namaTujuan, tipeSumber, tipeTujuan, jenisTransaksi);
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public String getTanggalTransaksi() {
        return tanggalTransaksi;
    }

    public String getMetodeTransaksi() {
        return metodeTransaksi;
    }

    public int getNominalTransaksi() {
        return nominalTransaksi;
    }

    public String getStatusTransaksi() {
        return statusTransaksi;
    }

    public int getIdSumber() {
        return idSumber;
    }

    public String getNamaSumber() {
        return namaSumber;
    }

    public int getIdTujuan() {
        return idTujuan;
    }

    public String getNamaTujuan() {
        return namaTujuan;
    }

    public int getTipeSumber() {
        return tipeSumber;
    }

    public int getTipeTujuan() {
        return tipeTujuan;
    }

    public int getJenisTransaksi() {
        return jenisTransaksi;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public void setTanggalTransaksi(String tanggalTransaksi) {
        this.tanggalTransaksi = tanggalTransaksi;
    }

    public void setMetodeTransaksi(String metodeTransaksi) {
        this.metodeTransaksi = metodeTransaksi;
    }

    public void setNominalTransaksi(int nominalTransaksi) {
        this.nominalTransaksi = nominalTransaksi;
    }

    public void setStatusTransaksi(String statusTransaksi) {
        this.statusTransaksi = statusTransaksi;
    }

    public void setIdSumber(int idSumber) {
        this.idSumber = idSumber;
    }

    public void setNamaSumber(String namaSumber) {
        this.namaSumber = namaSumber;
    }

    public void setIdTujuan(int idTujuan) {
        this.idTujuan = idTujuan;
    }

    public void setNamaTujuan(String namaTujuan) {
        this.namaTujuan = namaTujuan;
    }

    public void setTipeSumber(int tipeSumber) {
        this.tipeSumber = tipeSumber;
    }

    public void setTipeTujuan(int tipeTujuan) {
        this.tipeTujuan = tipeTujuan;
    }

    public void setJenisTransaksi(int jenisTransaksi) {
        this.jenisTransaksi = jenisTransaksi;
    }

    public void createTransaksiPesananLocal(int idTransaksi, int idPesanan, String tanggalTransaksi, String metodeTransaksi, int nominalTransaksi, String statusTransaksi, int idSumber, String namaSumber, int idTujuan, String namaTujuan, int tipeSumber, int tipeTujuan, int jenisTransaksi) {
        setIdTransaksi(idTransaksi);
        setIdPesanan(idPesanan);
        setTanggalTransaksi(tanggalTransaksi);
        setMetodeTransaksi(metodeTransaksi);
        setNominalTransaksi(nominalTransaksi);
        setStatusTransaksi(statusTransaksi);
        setIdSumber(idSumber);
        setNamaSumber(namaSumber);
        setIdTujuan(idTujuan);
        setNamaTujuan(namaTujuan);
        setTipeSumber(tipeSumber);
        setTipeTujuan(tipeTujuan);
        setJenisTransaksi(jenisTransaksi);
    }
}
