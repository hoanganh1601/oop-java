package ptit.code.mang_doi_tuong.j05042;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class SinhVien implements Comparable<SinhVien> {
    private String ten;
    private int soBaiDung, soLuotSubmit;

    public SinhVien(String ten, int soBaiDung, int soLuotSubmit) {
        this.ten = ten;
        this.soBaiDung = soBaiDung;
        this.soLuotSubmit = soLuotSubmit;
    }

    @Override
    public int compareTo(SinhVien other) {
        if(this.soBaiDung != other.soBaiDung) {
            return other.soBaiDung - this.soBaiDung;
        }
        if(this.soLuotSubmit != other.soLuotSubmit) {
            return this.soLuotSubmit - other.soLuotSubmit;
        }
        return this.ten.compareTo(other.ten);
    }

    @Override
    public String toString() {
        return ten + " " + soBaiDung + " " + soLuotSubmit;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<SinhVien> list = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; ++i) {
            list.add(new SinhVien(sc.nextLine(), Integer.parseInt(sc.next()), Integer.parseInt(sc.next())));
            sc.nextLine();
        }
        Collections.sort(list);
        for (SinhVien sinhVien : list) {
            System.out.println(sinhVien);
        }
    }
}
