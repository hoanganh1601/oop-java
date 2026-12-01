package ptit.code.string.j03030;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();

        int[] dpA = new int[n + 1];
        int[] dpB = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            if (s.charAt(i - 1) == 'A') {
                dpA[i] = dpA[i - 1];
                dpB[i] = Math.min(dpA[i - 1], dpB[i - 1]) + 1;
            } else {
                dpA[i] = Math.min(dpA[i - 1], dpB[i - 1]) + 1;
                dpB[i] = dpB[i - 1];
            }
        }

        System.out.println(dpA[n]);
    }
}
