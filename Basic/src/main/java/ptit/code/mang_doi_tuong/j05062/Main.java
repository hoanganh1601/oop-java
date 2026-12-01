package ptit.code.mang_doi_tuong.j05062;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class SinhVien implements Comparable<SinhVien>{
    private String ten;
    private double diemTrungBinh;
    private int diemRenLuyen, xepHang;

    public SinhVien(String ten, double diemTrungBinh, int diemRenLuyen) {
        this.ten = ten;
        this.diemTrungBinh = diemTrungBinh;
        this.diemRenLuyen = diemRenLuyen;
    }

    public String getTrangThai() {
        if(diemTrungBinh >= 3.6 && diemRenLuyen >= 90) return "XUATSAC";
        else if(diemTrungBinh >= 3.2 && diemRenLuyen >= 80) return "GIOI";
        else if(diemTrungBinh >= 2.5 && diemRenLuyen >= 70) return "KHA";
        return "KHONG";
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setXepHang(int xepHang) {
        this.xepHang = xepHang;
    }

    public boolean duDieuKien() {
        return diemTrungBinh >= 2.5 && diemRenLuyen >= 70;
    }

    public String getKetQua(int m) {
        if (duDieuKien() && xepHang <= m) {
            return ten + ": " + getTrangThai();
        }
        return ten + ": KHONG";
    }

    @Override
    public int compareTo(SinhVien other) {
        return Double.compare(other.diemTrungBinh, this.diemTrungBinh);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine();

        List<SinhVien> list = new ArrayList<>();
        List<SinhVien> duDieuKien = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            String ten = sc.nextLine();
            double diemTrungBinh = sc.nextDouble();
            int diemRenLuyen = sc.nextInt();
            sc.nextLine();
            SinhVien sv = new SinhVien(ten, diemTrungBinh, diemRenLuyen);
            list.add(sv);

            if(sv.duDieuKien()) {
                duDieuKien.add(sv);
            }
        }
        Collections.sort(duDieuKien);
        int ranking = 1;

        for (int i = 0; i < duDieuKien.size(); ++i) {
            if(i > 0 && duDieuKien.get(i).getDiemTrungBinh() != duDieuKien.get(i - 1).getDiemTrungBinh()) {
                ranking = i + 1;
            }
            duDieuKien.get(i).setXepHang(ranking);
        }

        for (SinhVien sinhVien : list) {
            System.out.println(sinhVien.getKetQua(m));
        }
    }
}
