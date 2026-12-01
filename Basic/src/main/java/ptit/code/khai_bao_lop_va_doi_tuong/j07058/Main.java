package ptit.code.khai_bao_lop_va_doi_tuong.j07058;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class MonHoc implements Comparable<MonHoc> {
    private String ma, ten, hinhThucThi;

    public MonHoc(String ma, String ten, String hinhThucThi) {
        this.ma = ma;
        this.ten = ten;
        this.hinhThucThi = hinhThucThi;
    }

    @Override
    public int compareTo(MonHoc other) {
        return this.ma.compareTo(other.ma);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + hinhThucThi;
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONHOC.in"));

        int n = Integer.parseInt(sc.nextLine());

        ArrayList<MonHoc> list = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            list.add(new MonHoc(
                    sc.nextLine(),
                    sc.nextLine(),
                    sc.nextLine()
            ));
        }

        Collections.sort(list);

        for(MonHoc x : list) {
            System.out.println(x);
        }

        sc.close();
    }
}