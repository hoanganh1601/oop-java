package ptit.code.string.j03029;

import java.util.Scanner;

public class Main {

    public static String normalize(String s) {
        s = s.trim().toLowerCase();
        s = s.replaceAll("\\s+", " ");

        if (s.isEmpty()) return "";

        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    public static boolean isEnd(char c) {
        return c == '.' || c == '!' || c == '?';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String s = sc.nextLine();
            StringBuilder sb = new StringBuilder();

            for (char c : s.toCharArray()) {
                if (isEnd(c)) {
                    String tmp = normalize(sb.toString());

                    if (!tmp.isEmpty()) {
                        System.out.println(tmp + c);
                    }

                    sb.setLength(0);
                } else {
                    sb.append(c);
                }
            }

            // Xuống dòng nhưng chưa có dấu ngắt câu
            String tmp = normalize(sb.toString());

            if (!tmp.isEmpty()) {
                System.out.println(tmp + ".");
            }
        }
    }
}
