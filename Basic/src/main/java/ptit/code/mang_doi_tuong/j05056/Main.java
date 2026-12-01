package ptit.code.mang_doi_tuong.j05056;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class VanDongVien implements Comparable<VanDongVien>{
    private String ma, ten;
    private int tuoi, xepHang;
    private long thanhTichThucTe;
    private static final int NAM_THI_DAU = 2021;

    private final SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");

    public VanDongVien(int ma, String ten, String ngaySinh, String xuatPhat, String denDich) throws ParseException {
        this.ma = String.format("VDV%02d", ma);
        this.ten = ten;
        this.tuoi = NAM_THI_DAU - Integer.parseInt(ngaySinh.substring(6));
        this.thanhTichThucTe = (sdf.parse(denDich).getTime() - sdf.parse(xuatPhat).getTime()) / 1000;
    }

    public int getUuTien() {
        if (tuoi > 32) return 3;
        else if(tuoi >= 25) return 2;
        else if(tuoi >= 18) return 1;
        return 0;
    }

    public long getThanhTichXepHang() {
        return thanhTichThucTe - getUuTien();
    }

    public void setXepHang(List<VanDongVien> list) {
        this.xepHang = 1;

        for (VanDongVien vanDongVien : list) {
            if(this.getThanhTichXepHang() > vanDongVien.getThanhTichXepHang()) {
                this.xepHang += 1;
            }
        }
    }

    private String formatTime(long second) {
        return String.format("%02d:%02d:%02d",
                second / 3600, second % 3600 / 60, second % 60);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + formatTime(thanhTichThucTe) + " " +
                formatTime(getUuTien()) + " " + formatTime(getThanhTichXepHang()) + " " + xepHang;
    }

    @Override
    public int compareTo(VanDongVien other) {
        return this.xepHang - other.xepHang;
    }
}

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<VanDongVien> list = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            list.add(new VanDongVien(i, sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }

        for (VanDongVien vanDongVien : list) {
            vanDongVien.setXepHang(list);
        }

        Collections.sort(list);
        for (VanDongVien vanDongVien : list) {
            System.out.println(vanDongVien);
        }
    }
}
