package ptit.code.string.j03028;

import java.util.Scanner;

public class Main {

    public static String rotate(String s) {
        int sum = 0;

        for (char c : s.toCharArray()) {
            sum += c - 'A';
        }

        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            sb.append((char) ((c - 'A' + sum) % 26 + 'A'));
        }

        return sb.toString();
    }

    public static String merge(String a, String b) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < a.length(); i++) {
            int x = a.charAt(i) - 'A';
            int y = b.charAt(i) - 'A';

            sb.append((char) ((x + y) % 26 + 'A'));
        }

        return sb.toString();
    }

    public static String encode(String s) {
        // Divide
        int mid = s.length() / 2;
        String a = s.substring(0, mid);
        String b = s.substring(mid);

        // Rotate
        a = rotate(a);
        b = rotate(b);

        // Merge
        return merge(a, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int test = Integer.parseInt(sc.nextLine());

        while (test-- > 0) {
            String s = sc.nextLine();
            System.out.println(encode(s));
        }
    }
}

