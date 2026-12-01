package ptit.code.mang_doi_tuong.j05059;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class ThiSinh implements Comparable<ThiSinh> {
    private String ma, ten;
    private double toan, ly, hoa;
    private static double diemChuan;

    public ThiSinh(String ma, String ten, double toan, double ly, double hoa) {
        this.ma = ma;
        this.ten = ten;
        this.toan = toan;
        this.ly = ly;
        this.hoa = hoa;
    }

    public double getDiemUuTien() {
        String check = ma.substring(0, 3);
        switch(check) {
            case "KV1":
                return 0.5;
            case "KV2":
                return 1.0;
            case "KV3":
                return 2.5;
            default:
                return 0;
        }
    }

    public double getTongDiem() {
        return toan * 2 + ly + hoa;
    }

    public double getDiemXetTuyen() {
        return getTongDiem() + getDiemUuTien();
    }

    public String getTrangThai() {
        if(getDiemXetTuyen() >= diemChuan) {
            return "TRUNG TUYEN";
        }
        return "TRUOT";
    }

    public static void setDiemChuan(double diemChuan) {
        ThiSinh.diemChuan = diemChuan;
    }

    private String formatDiem(double score) {
        return String.format("%.1f", score).replaceAll("\\.0$", "");
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + formatDiem(getDiemUuTien()) + " " + formatDiem(getDiemXetTuyen()) + " " + getTrangThai();
    }

    @Override
    public int compareTo(ThiSinh other) {
        if(this.getDiemXetTuyen() != other.getDiemXetTuyen()) {
            return Double.compare(other.getDiemXetTuyen(), this.getDiemXetTuyen());
        }
        return this.ma.compareTo(other.ma);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<ThiSinh> list = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            ThiSinh thiSinh = new ThiSinh(sc.nextLine(), sc.nextLine(),
                    Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
            list.add(thiSinh);
        }

        Collections.sort(list);
        int chiTieu = sc.nextInt();
        double diemChuan = list.get(chiTieu - 1).getDiemXetTuyen();

        ThiSinh.setDiemChuan(diemChuan);
        System.out.printf("%.1f\n", diemChuan);
        for(ThiSinh thiSinh : list) {
            System.out.println(thiSinh);
        }
    }
}

