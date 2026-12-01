package ptit.code.mang_doi_tuong.j05049;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class MatHang implements Comparable<MatHang> {
    private String ma;
    private long soLuongNhap;
    private Character kiTuDau, kiTuCuoi;

    public MatHang(String ma, int soLuongNhap) {
        this.ma = ma;
        this.soLuongNhap = soLuongNhap;
        this.kiTuDau = ma.charAt(0);
        this.kiTuCuoi = ma.charAt(4);
    }

    public Character getKiTuDau() {
        return kiTuDau;
    }

    public long getSoLuongXuat() {
        if(kiTuDau == 'A') return Math.round(soLuongNhap * 0.6);
        else if(kiTuDau == 'B') return Math.round(soLuongNhap * 0.7);
        return 0;
    }

    public long getDonGia() {
        if(kiTuCuoi == 'Y') return 110000;
        else if(kiTuCuoi == 'N') return 135000;
        return 0;
    }

    public long getThanhTien() {
        return getSoLuongXuat() * getDonGia();
    }

    public long getThue() {
        long total = getThanhTien();
        if(kiTuDau == 'A' && kiTuCuoi == 'Y') return Math.round(total * 8 / 100);
        else if(kiTuDau == 'A' && kiTuCuoi == 'N') return Math.round(total * 11 / 100);
        else if(kiTuDau == 'B' && kiTuCuoi == 'Y') return Math.round(total * 17 / 100);
        else if(kiTuDau == 'B' && kiTuCuoi == 'N') return Math.round(total * 22 / 100);
        return 0;
    }

    @Override
    public String toString() {
        return ma + " " + soLuongNhap + " " + getSoLuongXuat() + " " + getDonGia() + " " + getThanhTien() + " " + getThue();
    }

    @Override
    public int compareTo(MatHang other) {
        return Long.compare(other.getThue(), this.getThue());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<MatHang> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; ++i) {
            MatHang matHang = new MatHang(sc.nextLine(), Integer.parseInt(sc.nextLine()));
            list.add(matHang);
        }

        Character check = sc.next().charAt(0);

        Collections.sort(list);
        for(MatHang matHang : list) {
            if(matHang.getKiTuDau().equals(check)) {
                System.out.println(matHang);
            }
        }
    }
}
