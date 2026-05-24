package model;

public class Laptop extends ProductType {

    private String cpu;

    public Laptop(int id, String ten, double gia, String cpu) {
        super(id, ten, gia);
        this.cpu = cpu;
    }

    @Override
    public void hienThiThongTin() {

        System.out.println("===== LAPTOP =====");
        System.out.println("ID: " + id);
        System.out.println("Tên: " + ten);
        System.out.println("Giá: " + gia);
        System.out.println("CPU: " + cpu);
    }
}