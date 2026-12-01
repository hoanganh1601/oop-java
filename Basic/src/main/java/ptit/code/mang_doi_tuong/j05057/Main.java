package ptit.code.mang_doi_tuong.j05057;

import java.util.Scanner;

class ThiSinh {
    private String ma, ten;
    private double toan, ly, hoa;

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

    private String getTrangThai() {
        if(getTongDiem() + getDiemUuTien() >= 24) {
            return "TRUNG TUYEN";
        }
        return "TRUOT";
    }

    private String formatDiem(double score) {
        return String.format("%.1f", score).replaceAll("\\.0$", "");
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + formatDiem(getDiemUuTien()) + " " + formatDiem(getTongDiem()) + " " + getTrangThai();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; ++i) {
            ThiSinh thiSinh = new ThiSinh(sc.nextLine(), sc.nextLine(),
                    Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
            System.out.println(thiSinh);
        }
    }
}
