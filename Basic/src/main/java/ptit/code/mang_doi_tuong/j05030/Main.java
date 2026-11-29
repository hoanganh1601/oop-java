package ptit.code.mang_doi_tuong.j05030;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class SinhVien implements Comparable<SinhVien>{
    private String ma, ten, lop;
    private double diem1, diem2, diem3;

    public SinhVien(String ma, String ten, String lop, double diem1, double diem2, double diem3) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + diem1 + " " + diem2 + " " + diem3;
    }

    @Override
    public int compareTo(SinhVien other) {
        return this.ma.compareTo(other.ma);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<SinhVien> arr = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; ++i) {
            SinhVien sinhVien = new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextLine(),
                        Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
            arr.add(sinhVien);
        }

        Collections.sort(arr);
        for (int i = 0; i < n; ++i) {
            System.out.println(i + 1 + " " + arr.get(i));
        }
    }
}
