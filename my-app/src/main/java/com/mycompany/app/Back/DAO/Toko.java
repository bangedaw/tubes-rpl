package com.mycompany.app.Back.DAO;

public class Toko {
    private int idToko;
    private int idPenjual;
    private String namaPenjual;
    private int views;
    private String imagePath;
    private String description;
    private double review;   

    public Toko(int idToko, int idPenjual, String namaPenjual, int views, String imagePath, String description, double review) {   
        this.idToko = idToko;
        this.idPenjual = idPenjual;
        this.namaPenjual = namaPenjual;
        this.views = views;
        this.imagePath = imagePath;
        this.description = description;
        this.review = review;
    }

    public Toko(int idPenjual, String namaPenjual, int views, String imagePath, String description, double review) {   
        this(0, idPenjual, namaPenjual, views, imagePath, description, review);
    }

    public int getIdToko() {
        return idToko;
    }

    public int getIdPenjual() {
        return idPenjual;
    }

    public String getNamaPenjual() {
        return namaPenjual;
    }

    public int getViews() {
        return views;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getDescription() {
        return description;
    }

    public double getReview() {      
        return review;
    }

    public void setIdToko(int idToko) {
        this.idToko = idToko;
    }

    public void setIdPenjual(int idPenjual) {
        this.idPenjual = idPenjual;
    }

    public void setNamaPenjual(String namaPenjual) {
        this.namaPenjual = namaPenjual;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setReview(double review) {    
        this.review = review;
    }

    public void createTokoLocal(int idToko, int idPenjual, String namaPenjual, int views, String imagePath, String description, double review) {   
        setIdToko(idToko);
        setIdPenjual(idPenjual);
        setNamaPenjual(namaPenjual);
        setViews(views);
        setImagePath(imagePath);
        setDescription(description);
        setReview(review);
    }
}
