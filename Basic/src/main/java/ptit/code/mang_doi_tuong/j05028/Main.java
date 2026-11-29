package ptit.code.mang_doi_tuong.j05028;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class DoanhNghiep implements Comparable<DoanhNghiep> {
    private String ma, ten;
    private int soLuong;

    public DoanhNghiep(String ma, String ten, int soLuong) {
        this.ma = ma;
        this.ten = ten;
        this.soLuong = soLuong;
    }

    @Override
    public int compareTo(DoanhNghiep other) {
        if(other.soLuong != this.soLuong) {
            return other.soLuong - this.soLuong;
        }
        return this.ma.compareTo(other.ma);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + soLuong;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<DoanhNghiep> list = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            DoanhNghiep doanhNghiep = new DoanhNghiep(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()));
            list.add(doanhNghiep);
        }

        Collections.sort(list);
        for (DoanhNghiep doanhNghiep : list) {
            System.out.println(doanhNghiep);
        }
    }
}
