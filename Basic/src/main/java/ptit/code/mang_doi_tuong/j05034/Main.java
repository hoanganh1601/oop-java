package ptit.code.mang_doi_tuong.j05034;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class SinhVien implements Comparable <SinhVien> {
    private String msv, ten, lop, email, doanhNghiep;
    private int stt;

    public SinhVien(int stt, String msv, String ten, String lop, String email, String doanhNghiep) {
        this.stt = stt;
        this.msv = msv;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
        this.doanhNghiep = doanhNghiep;
    }

    public String getDoanhNghiep() {
        return doanhNghiep;
    }

    @Override
    public int compareTo(SinhVien other) {
        return this.ten.compareTo(other.ten);
    }

    @Override
    public String toString() {
        return stt + " " + msv + " " + ten + " " + lop + " " + email + " " + doanhNghiep;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<SinhVien> list = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            list.add(new SinhVien(i, sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        Collections.sort(list);

        int query = sc.nextInt();
        while(query-- > 0) {
            String company = sc.next();
            for (SinhVien sv : list) {
                if(sv.getDoanhNghiep().equals(company)) {
                    System.out.println(sv);
                }
            }
        }
    }
}
