package ptit.code.mang_doi_tuong.j05064;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class GiaoVien{
    private String ma, ten;
    private long luongCoBan;

    public GiaoVien(String ma, String ten, long luongCoBan) {
        this.ma = ma;
        this.ten = ten;
        this.luongCoBan = luongCoBan;
    }

    public String getChucVu() {
        return ma.substring(0, 2);
    }

    public int getBacLuong() {
        return Integer.parseInt(ma.substring(2));
    }

    public long getPhuCap() {
        switch (getChucVu()) {
            case "HT":
                return 2000000;
            case "HP":
                return 900000;
            case "GV":
                return 500000;
            default:
                return 0;
        }
    }

    public long getThuNhap() {
        return luongCoBan * getBacLuong() + getPhuCap();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getBacLuong() + " " + getPhuCap() + " " + getThuNhap();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<GiaoVien> list = new ArrayList<>();

        int cntHT = 0, cntHP = 0;
        for (int i = 1; i <= n; ++i) {
            GiaoVien giaoVien = new GiaoVien(sc.nextLine(), sc.nextLine(), Long.parseLong(sc.nextLine()));
            if(giaoVien.getChucVu().equals("HT")) {
                if(cntHT >= 1) continue;
                ++cntHT;
            }
            if(giaoVien.getChucVu().equals("HP")) {
                if(cntHP >= 2) continue;
                ++cntHP;
            }
            list.add(giaoVien);
        }

        for(GiaoVien giaoVien : list) {
            System.out.println(giaoVien);
        }
    }
}
