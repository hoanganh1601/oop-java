package ptit.code.mang_doi_tuong.j05054;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class HocSinh {
    private String ma, ten;
    private double diemTrungBinh;
    private int xepHang;

    public HocSinh(int ma, String ten, double diemTrungBinh) {
        this.ma = String.format("HS%02d", ma);
        this.ten = ten;
        this.diemTrungBinh = diemTrungBinh;
    }

    public String getXepLoai() {
        if (diemTrungBinh >= 9) return "Gioi";
        else if(diemTrungBinh >= 7) return "Kha";
        else if(diemTrungBinh >= 5) return "Trung Binh";
        return "Yeu";
    }

    public void setXepHang(List<HocSinh> list) {
        this.xepHang = 1;
        for (HocSinh hocSinh : list) {
            if(this.diemTrungBinh < hocSinh.diemTrungBinh) {
                this.xepHang += 1;
            }
        }
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + diemTrungBinh + " " + getXepLoai() + " " + xepHang;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<HocSinh> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; ++i) {
            list.add(new HocSinh(i, sc.nextLine(), Double.parseDouble(sc.nextLine())));
        }

        for (HocSinh hocSinh : list) {
            hocSinh.setXepHang(list);
        }

        for (HocSinh hocSinh : list) {
            System.out.println(hocSinh);
        }
    }
}
