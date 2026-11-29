package ptit.code.mang_doi_tuong.j05033;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Time implements Comparable<Time> {
    private int gio, phut, giay;

    public Time(int gio, int phut, int giay) {
        this.gio = gio;
        this.phut = phut;
        this.giay = giay;
    }

    @Override
    public int compareTo(Time other) {
        if(this.gio != other.gio) {
            return this.gio - other.gio;
        }
        if (this.phut != other.phut) {
            return this.phut - other.phut;
        }
        return this.giay - other.giay;
    }

    @Override
    public String toString() {
        return gio + " " + phut + " " + giay;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Time> arr = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            int gio = sc.nextInt(), phut = sc.nextInt(), giay = sc.nextInt();
            arr.add(new Time(gio, phut, giay));
        }
        Collections.sort(arr);

        for (Time time : arr) {
            System.out.println(time);
        }
    }
}
