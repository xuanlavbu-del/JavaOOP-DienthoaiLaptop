package model;

import interfaces.HienThi;

public abstract class ProductType implements HienThi {

    protected int id;
    protected String ten;
    protected double gia;

    public ProductType(int id, String ten, double gia) {
        this.id = id;
        this.ten = ten;
        this.gia = gia;
    }

    public int getId() {
        return id;
    }

    public String getTen() {
        return ten;
    }

    public double getGia() {
        return gia;
    }
}