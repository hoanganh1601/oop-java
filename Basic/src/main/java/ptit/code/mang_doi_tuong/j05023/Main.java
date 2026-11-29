package ptit.code.mang_doi_tuong.j05023;

import java.util.*;

class SinhVien {
    private String ma, ten, lop, email;

    public SinhVien(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
    }

    public String getLop() {
        return lop;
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
        for (int i = 0; i < query; ++i) {
            String tmp = sc.nextLine();
            System.out.println("DANH SACH SINH VIEN KHOA " + tmp + ":");

            for (SinhVien sinhVien : list) {
                String check = "20" + sinhVien.getLop().substring(1, 3);
                if(check.equals(tmp)) {
                    System.out.println(sinhVien);
                }
            }
        }
    }
}
