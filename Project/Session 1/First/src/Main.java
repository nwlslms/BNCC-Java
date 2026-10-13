import java.util.*;

public class Main {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		String nama;
		Integer umur;
		String NIM;
		Float tinggiBadan;
		
		nama = sc.nextLine();
		System.out.println("Nama: " + nama);
		umur = sc.nextInt();
		sc.nextLine();
		System.out.println("Umur: " + umur);
		NIM = sc.nextLine();
		System.out.println("NIM: " + NIM);
		tinggiBadan = sc.nextFloat();
		System.out.println("Tinggi badan: " + tinggiBadan);
		
	}

}
