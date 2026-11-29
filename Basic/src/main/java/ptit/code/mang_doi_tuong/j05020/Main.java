package ptit.code.mang_doi_tuong.j05020;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class SinhVien implements Comparable<SinhVien> {
    private String ma, ten, lop, email;

    public SinhVien(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
    }


    @Override
    public int compareTo(SinhVien other) {
        if(other.lop.compareTo(this.lop) != 0) {
            return this.lop.compareTo(other.lop);
        }
        return this.ma.compareTo(other.ma);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + email;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<SinhVien> arr = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            arr.add(new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }

        Collections.sort(arr);
        for (SinhVien sv : arr) {
            System.out.println(sv);
        }
    }
}
