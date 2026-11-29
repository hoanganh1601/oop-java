package ptit.code.mang_doi_tuong.j05032;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

class Person implements Comparable<Person>{
    private String name;
    private Date dob;

    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public Person(String name, String dob) throws ParseException {
        this.name = name;
        this.dob = sdf.parse(dob);
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Person other) {
        return other.dob.compareTo(this.dob);
    }
}

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Person> arr = new ArrayList<>();

        for (int i = 1; i <= n; ++i) {
            String name = sc.next();
            String dob = sc.next();

            arr.add(new Person(name, dob));
        }

        Collections.sort(arr);
        System.out.println(arr.get(0).getName());
        System.out.print(arr.get(n - 1).getName());
    }
}
