package ptit.code.mang_doi_tuong.j05048;

import java.util.Scanner;

class MatHang {
    private String ma;
    private long soLuongNhap;
    private Character kiTuDau, kiTuCuoi;

    public MatHang(String ma, int soLuongNhap) {
        this.ma = ma;
        this.soLuongNhap = soLuongNhap;
        this.kiTuDau = ma.charAt(0);
        this.kiTuCuoi = ma.charAt(4);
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
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; ++i) {
            MatHang matHang = new MatHang(sc.nextLine(), Integer.parseInt(sc.nextLine()));
            System.out.println(matHang);
        }
    }
}
