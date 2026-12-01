package ptit.code.khai_bao_lop_va_doi_tuong.j04020;

import java.util.Scanner;

class Pair <T extends Number, U extends Number> {
    private T p1;
    private U p2;

    public Pair(T p1, U p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    private boolean checkPrime(int num) {
        if(num < 2) return false;
        else if(num == 2 || num == 3) return true;
        else if(num % 2 == 0 || num % 3 == 0) return false;
        else {
            for (int i = 5; i * i  <= num; i += 6) {
                if(num % i == 0 || num % (i + 2) == 0) return false;
            }
        }
        return true;
    }

    public boolean isPrime() {
        return checkPrime(p1.intValue()) && checkPrime(p2.intValue());
    }

    @Override
    public String toString() {
        return p1 + " " + p2;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            boolean check = false;
            for(int i = 2; i <= 2*Math.sqrt(n); i++){
                Pair<Integer, Integer> p = new Pair<>(i, n-i);
                if(p.isPrime()){
                    System.out.println(p);
                    check = true;
                    break;
                }
            }
            if(!check) System.out.println(-1);
        }
    }
}
