package ptit.code.mang_doi_tuong.j05024;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class SinhVien {
    private String ma, ten, lop, email;

    public SinhVien(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
    }

    public boolean thuocNganh(String nganh) {
        switch (nganh) {
            case "KE TOAN":
                return ma.contains("DCKT");
            case "CONG NGHE THONG TIN":
                return ma.contains("DCCN") && !lop.startsWith("E");
            case "AN TOAN THONG TIN":
                return ma.contains("DCAT") && !lop.startsWith("E");
            case "VIEN THONG":
                return ma.contains("DCVT");
            case "DIEN TU":
                return ma.contains("DCDT");
            default:
                return false;
        }
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + email;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<SinhVien> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; ++i) {
            String ma = sc.nextLine(), ten = sc.nextLine(), lop = sc.nextLine(), email = sc.nextLine();
            SinhVien sinhVien = new SinhVien(ma, ten, lop, email);
            list.add(sinhVien);
        }

        int query = Integer.parseInt(sc.nextLine());
        while(query-- > 0) {
            String tmp = sc.nextLine().toUpperCase();
            System.out.println("DANH SACH SINH VIEN NGANH " + tmp + ":");
            for (SinhVien sinhVien : list) {
                if(sinhVien.thuocNganh(tmp)) {
                    System.out.println(sinhVien);
                }
            }
        }
    }
}
