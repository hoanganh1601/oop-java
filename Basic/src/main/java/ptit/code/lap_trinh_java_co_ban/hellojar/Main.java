//package ptit.code.lap_trinh_java_co_ban.hellojar;
//
//import java.util.*;
//import view.InvoiceView;
//import vn.edu.ptit.*;
//
//class PaymentController {
//    private Invoice invoice;
//
//    public PaymentController() {
//        Scanner sc = new Scanner(System.in);
//
//        Student st = new Student(sc.nextLine(), sc.nextLine());
//
//        int n = Integer.parseInt(sc.nextLine());
//        ArrayList<Subject> list = new ArrayList<>();
//
//        for(int i = 0; i < n; i++) {
//            String code = sc.nextLine();
//            String name = sc.nextLine();
//            int credit = Integer.parseInt(sc.nextLine());
//
//            list.add(new Subject(name, code, credit));
//        }
//
//        Rule rule = new Rule(
//                sc.nextLine(),
//                sc.nextLine(),
//                Double.parseDouble(sc.nextLine())
//        );
//
//        double amount = 0;
//
//        for(Subject sj : list) {
//            amount += sj.getCredit() * rule.getCreditPrice();
//        }
//
//        this.invoice = new Invoice(rule);
//        invoice.setSt(st);
//        invoice.setAlSubject(list);
//        invoice.setAmount(amount);
//    }
//
//    public Invoice getInvoice() {
//        return invoice;
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        PaymentController pc = new PaymentController();
//        //Output for test
//        Invoice invoice = pc.getInvoice();
//        InvoiceView.show(invoice);
//    }
//}