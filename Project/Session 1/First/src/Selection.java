import java.util.*;
public class Selection {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a;
		a = sc.nextInt();
		if (a > 100) {
			System.out.println("Lebih dari 100");
		}
		
		a = sc.nextInt();
		if (a % 2 == 0) {
			System.out.println(a + " adalah bilangan genap");
		} else {
			System.out.println(a + " adalah bilangan ganjil");
		}
		
		a = sc.nextInt();
		if (a == 0) {
			System.out.println("Minggu");
		} else if (a == 1) {
			System.out.println("Senin");
		} else if (a == 2) {
			System.out.println("Selasa");
		} else {
			System.out.println("Tidak ada hari " + a);
		}
		
		// Nested If
		a = sc.nextInt();
		if (a < 0) {
			System.out.println(a + " bilangan negatif");
			if (a % 2 == 0) {
				System.out.println("dan bilangan genap");
			} else {
				System.out.println("dan bilangan ganjil");
			}
		} else {
			System.out.println(a + " bilangan positif");
			String jenis = (a % 2 == 0) ? "genap":"ganjil";
			System.out.println("dan bilangan " + jenis);
		}
		
		a = sc.nextInt();
		
		switch(a) {
		case 0:
			System.out.println("Minggu");
			break;
		case 1:
			System.out.println("Senin");
			break;
		case 2:
			System.out.println("Selasa");
			break;
		default:
			System.out.println("Tidak ada hari " + a);
			break;
		}
	}

}
