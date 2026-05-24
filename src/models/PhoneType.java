package model;

public class DienThoai extends ProductType {

    private String hang;

    public DienThoai(int id, String ten, double gia, String hang) {
        super(id, ten, gia);
        this.hang = hang;
    }

    @Override
    public void hienThiThongTin() {

        System.out.println("===== ĐIỆN THOẠI =====");
        System.out.println("ID: " + id);
        System.out.println("Tên: " + ten);
        System.out.println("Giá: " + gia);
        System.out.println("Hãng: " + hang);
    }
}
