package ptit.code.mang_doi_tuong.j05025;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class GiangVien implements Comparable<GiangVien>{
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

    @Override
    public String toString() {
        return ma + " " + ten + " " + boMon;
    }

    @Override
    public int compareTo(GiangVien other) {
        String thisFirstName = this.firstName(), otherFirstName = other.firstName();
        if(!thisFirstName.equals(otherFirstName)) {
            return thisFirstName.compareTo(otherFirstName);
        }
        return this.ma.compareTo(other.ma);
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

        Collections.sort(list);
        for (GiangVien giangVien : list) {
            System.out.println(giangVien);
        }
    }
}
