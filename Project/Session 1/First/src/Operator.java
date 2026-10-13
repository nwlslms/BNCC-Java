import java.util.*;

public class Operator {
	
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		// Arithmetic
		int a, b;
		a = sc.nextInt();
		b = sc.nextInt();
		System.out.println(a + " + " + b + ": " + (a + b));
		System.out.println(a + " - " + b + ": " + (a - b));
		System.out.println(a + " * " + b + ": " + (a * b));
		System.out.println(a + " / " + b + ": " + (a / b));
		System.out.println(a + " % " + b + ": " + (a % b));
		
		a = sc.nextInt();
		b = sc.nextInt();
		System.err.println(a + " == " + b + ": " + (a==b));
		System.err.println(a + " != " + b + ": " + (a!=b));
		System.err.println(a + " > " + b + ": " + (a>b));
		System.err.println(a + " < " + b + ": " + (a<b));
		System.err.println(a + " >= " + b + ": " + (a>=b));
		System.err.println(a + " <= " + b + ": " + (a<=b));
		
		int hasil = 0;
		a = sc.nextInt();
		b = sc.nextInt();
		hasil += a;
		System.out.println("hasil += a: " +hasil);
		hasil -= b;
		System.out.println("hasil -= b: "+ hasil);
		
	}

}
