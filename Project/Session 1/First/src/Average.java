import java.util.*;
public class Average {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String nama = sc.nextLine();
		System.out.print("Masukkan jumlah nilai yang ingin dimasukkan: ");
		int n = sc.nextInt();
		float total = 0;
		for(int i = 0; i < n; i++) {
			System.out.print("Nilai ke-" + (i+1) + ": ");
			float nilai = sc.nextFloat();
			total += nilai;
		}
		System.out.println("Rata-rata " + n + " nilai " + nama + " adalah: " + (total / n));
	}

}
