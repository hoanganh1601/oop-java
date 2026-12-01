package ptit.code.mang_doi_tuong.j05047;

import java.util.*;

class MatHang implements Comparable<MatHang>{
    private String ma, ten;
    private long soLuong, donGia;

    private static final Map<String, Integer> mp = new HashMap<>();

    public MatHang(String ten, long soLuong, long donGia) {
        this.ten = ten;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.ma = genMa();
    }

    private String genMa() {
        String[] words = ten.trim().toUpperCase().split("\\s+");
        String prefix = "" + words[0].charAt(0) + words[1].charAt(0);

        int stt = mp.getOrDefault(prefix, 0) + 1;
        mp.put(prefix, stt);
        return prefix + String.format("%02d", stt);
    }

    private int getPhanTramChietKhau() {
        if(soLuong > 10) return 5;
        else if(soLuong >= 8) return 2;
        else if(soLuong >= 5) return 1;
        return 0;
    }

    private long getTienChietKhau() {
        return donGia * soLuong *  getPhanTramChietKhau() / 100;
    }

    private long getThanhTien() {
        return donGia * soLuong - getTienChietKhau();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getTienChietKhau() + " " + getThanhTien();
    }

    @Override
    public int compareTo(MatHang other) {
        return Long.compare(other.getTienChietKhau(), this.getTienChietKhau());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<MatHang> list = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; ++i) {
            MatHang matHang = new MatHang(sc.nextLine(), Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine()));
            list.add(matHang);
        }
        Collections.sort(list);
        for(MatHang matHang : list) {
            System.out.println(matHang);
        }
    }
}
