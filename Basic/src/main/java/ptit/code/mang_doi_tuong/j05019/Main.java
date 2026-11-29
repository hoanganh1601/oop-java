package ptit.code.mang_doi_tuong.j05019;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

class TramDoMua {
    private String ma, ten;
    private long tongThoiGian;
    private int tongLuongMua;

    private final SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");

    public TramDoMua(int ma, String ten) {
        this.ma = String.format("T%02d", ma);
        this.ten = ten;
        this.tongThoiGian = 0;
        this.tongLuongMua = 0;
    }

    public void themLanDo(String batDau, String ketThuc, int luongMua) throws ParseException {
        Date start = sdf.parse(batDau);
        Date end = sdf.parse(ketThuc);

        this.tongThoiGian += (end.getTime() - start.getTime()) / (1000 * 60);
        this.tongLuongMua += luongMua;
    }

    private double luongMuaTrungBinh() {
        return tongLuongMua * 60.0 / tongThoiGian;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + String.format("%.2f", luongMuaTrungBinh());
    }
}

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        Map<String, TramDoMua> mp = new LinkedHashMap<>();
        for (int i = 0; i < n; ++i) {
            String ten = sc.nextLine();
            String batDau = sc.nextLine();
            String ketThuc = sc.nextLine();
            int luongMua = Integer.parseInt(sc.nextLine());

            if(!mp.containsKey(ten)) {
                mp.put(ten, new TramDoMua(mp.size() + 1, ten));
            }
            mp.get(ten).themLanDo(batDau, ketThuc, luongMua);
        }

        for (Map.Entry<String, TramDoMua> entry : mp.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}
