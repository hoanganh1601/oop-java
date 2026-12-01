package ptit.code.mang_doi_tuong.j05051;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class KhachHang implements Comparable<KhachHang> {
    private String ma, loaiSuDung;
    private long chiSoCu, chiSoMoi;

    public KhachHang(int ma, String loaiSuDung, long chiSoCu, long chiSoMoi) {
        this.ma = String.format("KH%02d", ma);
        this.loaiSuDung = loaiSuDung;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
    }

    public int getHeSo() {
        switch(loaiSuDung) {
            case "KD":
                return 3;
            case "NN":
                return 5;
            case "TT":
                return 4;
            case "CN":
                return 2;
            default:
                return 0;
        }
    }

    public long getThanhTien() {
        return (chiSoMoi - chiSoCu) * getHeSo() * 550;
    }

    public long getPhuTroi() {
        long check = chiSoMoi - chiSoCu;
        if(check > 100) return getThanhTien();
        else if(check >= 50) return Math.round(getThanhTien() * 35 / 100.0);
        return 0;
    }

    public long getTongTienPhaiTra() {
        return getPhuTroi() + getThanhTien();
    }

    @Override
    public String toString() {
        return ma + " " + getHeSo() + " " + getThanhTien() + " " + getPhuTroi() + " " + getTongTienPhaiTra();
    }

    @Override
    public int compareTo(KhachHang other) {
        return Long.compare(other.getTongTienPhaiTra(), this.getTongTienPhaiTra());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<KhachHang> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; ++i) {
            KhachHang khachHang = new KhachHang(i, sc.nextLine(), Long.parseLong(sc.nextLine()), Long.parseLong(sc.nextLine()));
            list.add(khachHang);
        }

        Collections.sort(list);
        for (KhachHang khachHang : list) {
            System.out.println(khachHang);
        }
    }
}
