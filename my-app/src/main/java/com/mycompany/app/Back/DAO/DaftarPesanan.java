package com.mycompany.app.Back.DAO;

public class DaftarPesanan {
    private int idPesanan;
    private int idBahan;
    private String namaBahan;
    private int jumlahBahan;
    private int hargaBahan;

    public DaftarPesanan(int idPesanan, int idBahan, String namaBahan, int jumlahBahan, int hargaBahan) {
        this.idPesanan = idPesanan;
        this.idBahan = idBahan;
        this.namaBahan = namaBahan;
        this.jumlahBahan = jumlahBahan;
        this.hargaBahan = hargaBahan;
    }

    public DaftarPesanan(int idBahan, String namaBahan, int jumlahBahan, int hargaBahan) {
        this(0, idBahan, namaBahan, jumlahBahan, hargaBahan);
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

    public void createDaftarPesananLocal(int idPesanan, int idBahan, String namaBahan, int jumlahBahan, int hargaBahan) {
        setIdPesanan(idPesanan);
        setIdBahan(idBahan);
        setNamaBahan(namaBahan);
        setJumlahBahan(jumlahBahan);
        setHargaBahan(hargaBahan);
    }
}
