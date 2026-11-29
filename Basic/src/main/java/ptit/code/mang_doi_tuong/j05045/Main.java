package ptit.code.mang_doi_tuong.j05045;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class NhanVien implements Comparable<NhanVien> {
    private String ma, ten, chucVu;
    private long luongCoBan, soNgayCong;

    public NhanVien(int ma, String ten, String chucVu, long luongCoBan, long soNgayCong) {
        this.ma = String.format("NV%02d", ma);
        this.chucVu = chucVu;
        this.ten = ten;
        this.luongCoBan = luongCoBan;
        this.soNgayCong = soNgayCong;
    }

    public long getLuongChinh() {
        return luongCoBan * soNgayCong;
    }

    public int getPhuCapChucVu() {
        switch(chucVu) {
            case "GD":
                return 500;
            case "PGD":
                return 400;
            case "TP":
                return 300;
            case "KT":
                return 250;
            default:
                return 100;
        }
    }

    public long getTamUng() {
        double check = (getPhuCapChucVu() + getLuongChinh()) * 2.0 / 3;

        if (check < 25000) {
            return Math.round(check / 1000) * 1000;
        }

        return 25000;
    }

    public long getConLai() {
        return getLuongChinh() + getPhuCapChucVu()- getTamUng();
    }

    private long getThuNhap() {
        return getLuongChinh() + getPhuCapChucVu();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getPhuCapChucVu() + " " + getLuongChinh() + " " + getTamUng() + " " + getConLai();
    }

    @Override
    public int compareTo(NhanVien other) {
        if(this.getThuNhap() != other.getThuNhap()) {
            return Long.compare(other.getThuNhap(), this.getThuNhap());
        }
        return this.ma.compareTo(other.ma);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<NhanVien> list = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            NhanVien nhanVien = new NhanVien(i, sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine()));
            list.add(nhanVien);
        }
        Collections.sort(list);
        for (NhanVien nhanVien : list) {
            System.out.println(nhanVien);
        }
    }
}
