package ptit.code.mang_doi_tuong.j05026;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class GiangVien {
    private String ma, ten, boMon;

    public GiangVien(int id, String ten, String boMon) {
        this.ma = String.format("GV%02d", id);
        this.ten = ten;
        this.boMon = normalize(boMon);
    }

    private String firstName() {
        String[] words = ten.split("\\s+");
        return words[words.length - 1];
    }

    private String normalize(String boMon) {
        StringBuilder sb = new StringBuilder();
        String[] words = boMon.split("\\s+");
        for (String word : words) {
            sb.append(Character.toUpperCase(word.charAt(0)));
        }
        return sb.toString().trim();
    }

    public String getBoMon() {
        return boMon;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + boMon;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<GiangVien> list = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            GiangVien giangVien = new GiangVien(i, sc.nextLine(), sc.nextLine());
            list.add(giangVien);
        }

        int query = Integer.parseInt(sc.nextLine());
        while(query-- > 0) {
            String tmp = sc.nextLine();
            String[] words = tmp.toUpperCase().split("\\s+");
            StringBuilder sb = new StringBuilder();
            for (String word : words) {
                sb.append(word.charAt(0));
            }

            String check = sb.toString();
            System.out.println("DANH SACH GIANG VIEN BO MON " + check + ":");
            for (GiangVien giangVien : list) {
                if(giangVien.getBoMon().equals(check)) {
                    System.out.println(giangVien);
                }
            }
        }
    }
}