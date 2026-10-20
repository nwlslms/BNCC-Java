import java.util.*;
public class Kalkulator {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        for(;;) {
            System.out.print("1. Kalkulator Sederhana [+, -, /, *, %, ^]\n2. Kalkulator Fungsi [sin, cos, tan, ceil, floor, round, rint]\n3. Keluar\n>> ");
            int pilihan = sc.nextInt();

            if (pilihan == 1) {
                int a, b;
                String operators;
                System.out.print("Masukkan a: ");
                a = sc.nextInt();
                System.out.print("Masukkan OPERATOR: ");
                operators = sc.next();
                System.out.print("Masukkan b: ");
                b = sc.nextInt();

                System.out.print("Hasil: ");
                switch (operators) {
                    case "+": System.out.println(a + b); break;
                    case "-": System.out.println(a - b); break;
                    case "/": System.out.println(a / (float)b); break;
                    case "*": System.out.println(a * b); break;
                    case "%": System.out.println(a % b); break;
                    case "^": System.out.println(Math.pow(a, b)); break;
                    default: System.out.println("OPERATOR SALAH!");
                }

            } else if (pilihan == 2) {
                int a;
                String fungsi;
                System.out.print("Masukkan operasi: ");
                fungsi = sc.next();
                System.out.print("Masukkan a: ");
                a = sc.nextInt();

                System.out.print("Hasil: ");
                switch (fungsi) {
                    case "sin": System.out.println(Math.sin(a)); break;
                    case "cos": System.out.println(Math.cos(a)); break;
                    case "tan": System.out.println(Math.tan(a)); break;
                    case "ceil": System.out.println(Math.ceil(a)); break;
                    case "floor": System.out.println(Math.floor(a)); break;
                    case "round": System.out.println(Math.round(a)); break;
                    case "rint": System.out.println(Math.rint(a)); break;
                    default: System.out.println("Operator Salah!");
                }

            } else if (pilihan == 3) {
                System.out.println("GOOD BYE! XOXO");
                break;
            } else {
                System.out.println("OPSI SALAH!\n");
            }
        }
    }
}
