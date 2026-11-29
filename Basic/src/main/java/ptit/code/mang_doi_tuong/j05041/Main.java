package ptit.code.mang_doi_tuong.j05041;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class NhanVien implements Comparable<NhanVien> {
    private String ma, ten, chucVu;
    private long luongNgay, soNgayCong;

    public NhanVien(int ma, String ten, long luongNgay, long soNgayCong, String chucVu) {
        this.ma = String.format("NV%02d", ma);
        this.ten = ten;
        this.chucVu = chucVu;
        this.luongNgay = luongNgay;
        this.soNgayCong = soNgayCong;
    }

    public long getLuongThang() {
        return luongNgay * soNgayCong;
    }

    public long getThuong() {
        if(soNgayCong >= 25) {
            return (long) (getLuongThang() * 0.2);
        }
        else if(soNgayCong >= 22) {
            return (long) (getLuongThang() * 0.1);
        }
        return 0;
    }

    public long getPhuCap() {
        switch(chucVu) {
            case "GD":
                return 250000;
            case "PGD":
                return 200000;
            case "TP":
                return 180000;
            case "NV":
                return 150000;
            default:
                return 0;
        }
    }

    public long getThucLinh() {
        return getLuongThang() + getThuong() + getPhuCap();
    }

    @Override
    public int compareTo(NhanVien other) {
        return Long.compare(other.getThucLinh(), this.getThucLinh());
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getLuongThang() + " " + getThuong() + " " + getPhuCap() + " " + getThucLinh();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<NhanVien> list = new ArrayList<>();

        for (int i = 1; i <= n; ++i) {
            NhanVien nhanVien = new NhanVien(i, sc.nextLine(), Long.parseLong(sc.nextLine()),
                    Long.parseLong(sc.nextLine()), sc.nextLine());
            list.add(nhanVien);
        }
        Collections.sort(list);
        for (NhanVien nhanVien : list) {
            System.out.println(nhanVien);
        }
    }
}
