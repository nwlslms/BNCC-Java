import java.util.*;
public class Loop {
	static Scanner sc = new Scanner (System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = sc.nextInt();
		for(int i = 0; i < a; i++) {
			for(int j = 0; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		int A[] = {10, 11, 21, 30};
		for(int i = 0; i < 4; i++) {
			System.out.println(A[i]);
		}
		for(int i : A) {
			System.out.print(i + ", ");
		}
		String nama;
		sc.nextLine();
		do {
			nama = sc.nextLine();
			
		} while (nama.isEmpty());
		System.out.println(nama);
		
		int i = 0;
		while(i <= 10) {
			System.out.print(i + ", ");
			i++;
		}
		System.out.println();
	}

}
