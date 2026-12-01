package ptit.code.mang_doi_tuong.j05061;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class ThiSinh implements Comparable<ThiSinh> {
    private String ma, ten, ngaySinh;
    private double diemLyThuyet, diemThucHanh;
    private static final int NAM_XET = 2021;

    public ThiSinh(int ma, String ten, String ngaySinh, double diemLyThuyet, double diemThucHanh) {
        this.ma = String.format("PH%02d", ma);
        this.ten = ten;
        this.ngaySinh = ngaySinh;
        this.diemLyThuyet = diemLyThuyet;
        this.diemThucHanh = diemThucHanh;
    }

    public double getDiemThuong() {
        if(diemLyThuyet >= 8 && diemThucHanh >= 8) return 1.0;
        else if(diemLyThuyet >= 7.5 && diemThucHanh >= 7.5) return 0.5;
        return 0;
    }

    public long getDiemXetTuyen() {
        long res = Math.round((diemLyThuyet + diemThucHanh) / 2 + getDiemThuong());
        if(res >= 10) return 10;
        return res;
    }

    public int getTuoi() {
        return NAM_XET - Integer.parseInt(ngaySinh.substring(6));
    }

    public String getXepLoai() {
        long score = getDiemXetTuyen();
        if(score < 5) return "Truot";
        else if(score <= 6) return "Trung binh";
        else if(score <= 7) return "Kha";
        else if(score <= 8) return "Gioi";
        return "Xuat sac";
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getTuoi() + " " + getDiemXetTuyen() + " " + getXepLoai();
    }

    @Override
    public int compareTo(ThiSinh other) {
        if(this.getDiemXetTuyen() != other.getDiemXetTuyen()) {
            return Double.compare(other.getDiemXetTuyen(), this.getDiemXetTuyen());
        }
        return this.ma.compareTo(other.ma);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<ThiSinh> list = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            ThiSinh thiSinh = new ThiSinh(i, sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
            list.add(thiSinh);
        }
        Collections.sort(list);
        for (ThiSinh thiSinh : list) {
            System.out.println(thiSinh);
        }
    }
}
