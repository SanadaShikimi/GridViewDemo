package vn.edu.gridviewdemo;

import java.util.Date;

public class Order {
    private String tenSanPham;
    private String tenKhachHang;
    private String diaChi;
    private String dienThoai;
    private String ngayGiao;
    private String giaoHuy;

    public Order(String tenSanPham, String tenKhachHang, String diaChi, String dienThoai, String ngayGiao, String giaoHuy) {
        this.tenSanPham = tenSanPham;
        this.tenKhachHang = tenKhachHang;
        this.diaChi = diaChi;
        this.dienThoai = dienThoai;
        this.ngayGiao = ngayGiao;
        this.giaoHuy = giaoHuy;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public String getGiaoHuy() {
        return giaoHuy;
    }

    public String getNgayGiao() {
        return ngayGiao;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }
}
