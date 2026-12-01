package ptit.code.khai_bao_lop_va_doi_tuong.j04022;

import java.util.Scanner;
import java.util.TreeSet;

class WordSet {
    private TreeSet<String> set;

    public WordSet() {
        this.set = new TreeSet<>();
    }

    public WordSet(String s) {
        this();

        String[] words = s.toLowerCase().trim().split("\\s+");

        for(String word : words) {
            if(!word.isEmpty()) {
                set.add(word);
            }
        }
    }

    public WordSet union(WordSet other) {
        WordSet res = new WordSet();

        res.set.addAll(this.set);
        res.set.addAll(other.set);

        return res;
    }

    public WordSet intersection(WordSet other) {
        WordSet res = new WordSet();

        res.set.addAll(this.set);
        res.set.retainAll(other.set);

        return res;
    }

    @Override
    public String toString() {
        return String.join(" ", set);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WordSet s1 = new WordSet(sc.nextLine());
        WordSet s2 = new WordSet(sc.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}