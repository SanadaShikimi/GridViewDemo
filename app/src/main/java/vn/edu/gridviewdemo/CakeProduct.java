package vn.edu.gridviewdemo;

import java.io.Serializable;

public class CakeProduct implements Serializable {
    private int image;
    private int price;
    private String name;
    private  String thanhphan;

    public CakeProduct(int image, int price, String name, String thanhphan) {
        this.image = image;
        this.price = price;
        this.name = name;
        this.thanhphan = thanhphan;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getThanhphan() {
        return thanhphan;
    }

    public void setThanhphan(String thanhphan) {
        this.thanhphan = thanhphan;
    }
}
