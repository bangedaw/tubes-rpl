package com.mycompany.app.Back.DAO;

public class Pesanan {
    private int idPesanan;
    private int idPenjual;
    private int idPelanggan;
    private String tanggalPesanan;
    private int statusPesanan;
    private int totalHargaPesanan;
    private int detailStatusPesanan;   

    public enum statusPesananEnum {
        PADDING,
        ONGOING, 
        DONE
    }

    public enum detailEnum {
        PADDING,
        PENDING,
        PROCESSING,
        SENDING
    }

    // status pesanan : 1 - ongoing, 2 - done 
    // detail status pesanan : 0 - padding, 1 - pending, 2 - processing, 3 - sending

    public Pesanan(int idPesanan, int idPenjual, int idPelanggan, String tanggalPesanan, int statusPesanan, int totalHargaPesanan, int detailStatusPesanan) {     
        this.idPesanan = idPesanan;
        this.idPenjual = idPenjual;
        this.idPelanggan = idPelanggan;
        this.tanggalPesanan = tanggalPesanan;
        this.statusPesanan = statusPesanan;
        this.totalHargaPesanan = totalHargaPesanan;
        this.detailStatusPesanan = detailStatusPesanan;
    }

    public Pesanan(int idPenjual, int idPelanggan, String tanggalPesanan, int statusPesanan, int totalHargaPesanan, int detailStatusPesanan) {     
        this(0, idPenjual, idPelanggan, tanggalPesanan, statusPesanan, totalHargaPesanan, detailStatusPesanan);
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

    public String getTanggalPesanan() {
        return tanggalPesanan;
    }

    public int getStatusPesanan() {
        return statusPesanan;
    }

    public int getTotalHargaPesanan() {
        return totalHargaPesanan;
    }

    public int getDetailStatusPesanan() {     
        return detailStatusPesanan;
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

    public void setTanggalPesanan(String tanggalPesanan) {
        this.tanggalPesanan = tanggalPesanan;
    }

    public void setStatusPesanan(int statusPesanan) {
        this.statusPesanan = statusPesanan;
    }

    public void setTotalHargaPesanan(int totalHargaPesanan) {
        this.totalHargaPesanan = totalHargaPesanan;
    }

    public void setDetailStatusPesanan(int detailStatusPesanan) {   
        this.detailStatusPesanan = detailStatusPesanan;
    }
    
    public void createPesananLocal(int idPesanan, int idPenjual, int idPelanggan, String tanggalPesanan, int statusPesanan, int totalHargaPesanan, int detailStatusPesanan) {   
        setIdPesanan(idPesanan);
        setIdPenjual(idPenjual);
        setIdPelanggan(idPelanggan);
        setTanggalPesanan(tanggalPesanan);
        setStatusPesanan(statusPesanan);
        setTotalHargaPesanan(totalHargaPesanan);
        setDetailStatusPesanan(detailStatusPesanan);
    }
}
