package ptit.code.mang_doi_tuong.j05053;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class DonHang implements Comparable<DonHang> {
    private String ten, ma;
    private long donGia, soLuong;
    private Character loai;

    public DonHang(String ten, String ma, long donGia, long soLuong) {
        this.ten = ten;
        this.ma = ma;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.loai = ma.charAt(4);
    }

    public String getSoThuTu() {
        return ma.substring(1, 4);
    }

    public long getGiamGia() {
        if(loai == '1') return donGia * soLuong * 50 / 100;
        return donGia * soLuong * 30 / 100;
    }

    public long getThanhTien() {
        return donGia * soLuong - getGiamGia();
    }

    @Override
    public String toString() {
        return ten + " " + ma + " " + getSoThuTu() + " " + getGiamGia() + " " + getThanhTien();
    }

    @Override
    public int compareTo(DonHang other) {
        return this.getSoThuTu().compareTo(other.getSoThuTu());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<DonHang> list = new ArrayList<>();

        for (int i = 1; i <= n; ++i) {
            DonHang donHang = new DonHang(sc.nextLine(), sc.nextLine(), Long.parseLong(sc.nextLine()), Long.parseLong(sc.nextLine()));
            list.add(donHang);
        }

        Collections.sort(list);
        for (DonHang donHang : list) {
            System.out.println(donHang);
        }
    }
}
