package ptit.code.khai_bao_lop_va_doi_tuong.j05063;

import java.util.Scanner;
import java.util.TreeMap;
import java.util.Map;
import java.util.Collections;

class DaThuc {
    private TreeMap<Integer, Long> map;

    private DaThuc() {
        this.map = new TreeMap<>(Collections.reverseOrder());
    }

    public DaThuc(String s) {
        this();

        String[] arr = s.trim().split("\\s*\\+\\s*");

        for(String x : arr) {
            String[] tmp = x.replace("*", "").split("x\\^");

            long heSo = Long.parseLong(tmp[0].trim());
            int soMu = Integer.parseInt(tmp[1].trim());

            map.put(soMu, map.getOrDefault(soMu, 0L) + heSo);
        }
    }

    public DaThuc cong(DaThuc other) {
        DaThuc res = new DaThuc();

        res.map.putAll(this.map);

        for(Map.Entry<Integer, Long> entry : other.map.entrySet()) {
            int soMu = entry.getKey();
            long heSo = entry.getValue();

            res.map.put(soMu, res.map.getOrDefault(soMu, 0L) + heSo);
        }

        return res;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for(Map.Entry<Integer, Long> entry : map.entrySet()) {
            if(entry.getValue() == 0) continue;

            if(sb.length() > 0) {
                sb.append(" + ");
            }

            sb.append(entry.getValue())
                    .append("*x^")
                    .append(entry.getKey());
        }

        return sb.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            DaThuc p = new DaThuc(sc.nextLine());
            DaThuc q = new DaThuc(sc.nextLine());
            DaThuc r = p.cong(q);
            System.out.println(r);
        }
    }
}