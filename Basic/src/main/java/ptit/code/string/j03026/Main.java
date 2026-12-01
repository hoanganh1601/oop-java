package ptit.code.string.j03026;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int test = Integer.parseInt(sc.nextLine());

        while (test-- > 0) {
            String a = sc.nextLine();
            String b = sc.nextLine();

            if (a.equals(b)) {
                System.out.println(-1);
            }
            else {
                System.out.println(Math.max(a.length(), b.length()));
            }
        }
    }
}
