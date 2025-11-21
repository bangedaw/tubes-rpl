package com.mycompany.app.Back.DAO;

public class TransaksiPesanan {
    private int idTransaksi;
    private int idPesanan;
    private String tanggalTransaksi;
    private String metodeTransaksi;
    private int nominalTransaksi;
    private String statusTransaksi;

    public TransaksiPesanan(int idTransaksi, int idPesanan, String tanggalTransaksi, String metodeTransaksi, int nominalTransaksi, String statusTransaksi) {
        this.idTransaksi = idTransaksi;
        this.idPesanan = idPesanan;
        this.tanggalTransaksi = tanggalTransaksi;
        this.metodeTransaksi = metodeTransaksi;
        this.nominalTransaksi = nominalTransaksi;
        this.statusTransaksi = statusTransaksi;
    }

    public TransaksiPesanan(int idPesanan, String tanggalTransaksi, String metodeTransaksi, int nominalTransaksi, String statusTransaksi) {
        this(0, idPesanan, tanggalTransaksi, metodeTransaksi, nominalTransaksi, statusTransaksi);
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

    public void createTransaksiPesananLocal(int idTransaksi, int idPesanan, String tanggalTransaksi, String metodeTransaksi, int nominalTransaksi, String statusTransaksi) {
        setIdTransaksi(idTransaksi);
        setIdPesanan(idPesanan);
        setTanggalTransaksi(tanggalTransaksi);
        setMetodeTransaksi(metodeTransaksi);
        setNominalTransaksi(nominalTransaksi);
        setStatusTransaksi(statusTransaksi);
    }
}
