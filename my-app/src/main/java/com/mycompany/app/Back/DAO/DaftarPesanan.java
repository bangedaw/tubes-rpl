package com.mycompany.app.Back.DAO;

public class DaftarPesanan {
    private int idDaftarPesanan;
    private int idPesanan;
    private int idBahan;
    private String namaBahan;
    private int jumlahBahan;
    private int hargaBahan;

    public DaftarPesanan(int idDaftarPesanan, int idPesanan, int idBahan, String namaBahan, int jumlahBahan, int hargaBahan) {
        this.idDaftarPesanan = idDaftarPesanan;
        this.idPesanan = idPesanan;
        this.idBahan = idBahan;
        this.namaBahan = namaBahan;
        this.jumlahBahan = jumlahBahan;
        this.hargaBahan = hargaBahan;
    }

    public DaftarPesanan(int idPesanan, int idBahan, String namaBahan, int jumlahBahan, int hargaBahan) {
        this(0, idPesanan, idBahan, namaBahan, jumlahBahan, hargaBahan);
    }

    public int getIdDaftarPesanan() {
        return idDaftarPesanan;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public int getIdBahan() {
        return idBahan;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public int getJumlahBahan() {
        return jumlahBahan;
    }

    public int getHargaBahan() {
        return hargaBahan;
    }

    public void setIdDaftarPesanan(int idDaftarPesanan) {
        this.idDaftarPesanan = idDaftarPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public void setIdBahan(int idBahan) {
        this.idBahan = idBahan;
    }

    public void setNamaBahan(String namaBahan) {
        this.namaBahan = namaBahan;
    }

    public void setJumlahBahan(int jumlahBahan) {
        this.jumlahBahan = jumlahBahan;
    }

    public void setHargaBahan(int hargaBahan) {
        this.hargaBahan = hargaBahan;
    }

    public void createDaftarPesananLocal(int idDaftarPesanan, int idPesanan, int idBahan, String namaBahan, int jumlahBahan, int hargaBahan) {
        setIdDaftarPesanan(idDaftarPesanan);
        setIdPesanan(idPesanan);
        setIdBahan(idBahan);
        setNamaBahan(namaBahan);
        setJumlahBahan(jumlahBahan);
        setHargaBahan(hargaBahan);
    }
}
