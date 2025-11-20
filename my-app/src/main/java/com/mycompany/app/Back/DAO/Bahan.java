package com.mycompany.app.Back.DAO;

public class Bahan {
    private int idPenjual;
    private String namaPenjual;
    private int idBahan;
    private String namaBahan;
    private int stok;
    private int harga;
    private String imagePath;

    public Bahan(int idPenjual, String namaPenjual, int idBahan, String namaBahan, int stok, int harga, String imagePath) {
        this.idPenjual = idPenjual;
        this.namaPenjual = namaPenjual;
        this.idBahan = idBahan;
        this.namaBahan = namaBahan;
        this.stok = stok;
        this.harga = harga;
        this.imagePath = imagePath;
    }

    public int getIdPenjual() {
        return idPenjual;
    }

    public String getNamaPenjual() {
        return namaPenjual;
    }

    public int getIdBahan() {
        return idBahan;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public int getStok() {
        return stok;
    }

    public int getHarga() {
        return harga;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setIdPenjual(int idPenjual) {
        this.idPenjual = idPenjual;
    }

    public void setNamaPenjual(String namaPenjual) {
        this.namaPenjual = namaPenjual;
    }

    public void setIdBahan(int idBahan) {
        this.idBahan = idBahan;
    }

    public void setNamaBahan(String namaBahan) {
        this.namaBahan = namaBahan;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void createBahanLocal(int idPenjual, String namaPenjual, int idBahan, String namaBahan, int stok, int harga, String imagePath) {
        setIdPenjual(idPenjual);
        setNamaPenjual(namaPenjual);
        setIdBahan(idBahan);
        setNamaBahan(namaBahan);
        setStok(stok);
        setHarga(harga);
        setImagePath(imagePath);
    }
}
