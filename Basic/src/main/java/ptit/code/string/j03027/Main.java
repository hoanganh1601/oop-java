package ptit.code.string.j03027;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        Stack<Character> st = new Stack<>();

        for (char c : s.toCharArray()) {
            if (!st.isEmpty() && st.peek() == c) {
                st.pop();
            }
            else {
                st.push(c);
            }
        }

        if (st.isEmpty()) {
            System.out.println("Empty String");
        }
        else {
            for (char c : st) {
                System.out.print(c);
            }
        }
    }
}