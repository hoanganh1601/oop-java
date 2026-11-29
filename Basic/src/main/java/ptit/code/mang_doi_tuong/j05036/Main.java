package ptit.code.mang_doi_tuong.j05036;

import java.util.Scanner;

class MatHang {
    private String ma, ten, donViTinh;
    private int giaNhap, soLuong;

    public MatHang(int ma, String ten, String donViTinh, int giaNhap, int soLuong) {
        this.ma = String.format("MH%02d", ma);
        this.ten = ten;
        this.donViTinh = donViTinh;
        this.giaNhap = giaNhap;
        this.soLuong = soLuong;
    }

    public long phiVanChuyen() {
        return Math.round(1L * giaNhap * soLuong * 0.05);
    }

    public long thanhTien() {
        return Math.round(1l * giaNhap * soLuong + phiVanChuyen());
    }

    public long giaBan() {
        return Math.round(thanhTien() * 1.02);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + donViTinh + " " + phiVanChuyen() + " " + thanhTien() + " " + giaBan();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; ++i) {
            MatHang matHang = new MatHang(i, sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine()));
            System.out.println(matHang);
        }
    }
}
