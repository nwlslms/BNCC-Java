import java.util.*;

public class StringManip {
	
	public static void main(String[] args) {
		// length()
		System.out.println("\nlength()");
		String nama = "Budi Santoso";
		System.out.println(nama.length());
		
		// startsWith(String substr, int index)
		System.out.println("\nstartsWith(String substr, int index)");
		String str = "BNCC Programming";
		System.out.println(str.startsWith("BNCC"));
		System.out.println(str.startsWith("C Prog", 3));
		
		// endsWith(String substr)
		System.out.println("\nendsWith(String substr)");
		System.out.println(str.endsWith("Programming"));
		System.out.println(str.endsWith("BNCC"));
		
		// equals(String substr)
		System.out.println("\nequals(String substr)");
		if (str.equals("BNCC")) {
			System.out.println("TRUE");
		} else {
			System.out.println("False");
		}
		
		// toLowerCase()
		System.out.println("\ntoLowerCase()");
		System.out.println(str.toLowerCase());
		
		// toUpperCase()
		System.out.println("\ntoUpperCase()");
		System.out.println(str.toUpperCase());
		
		// contains(String substr)
		System.out.println("\ncontains(String substr)");
		System.out.println(str.contains("Pr"));
		
		// concat(String substr)
		System.out.println("\nconcat(String substr)");
		System.out.println(str.concat(" Hebat dan Keren"));
		
		String temp = "";
		// substring(int first, int last)
		System.out.println("\nsubstring(int first, int last)");
		System.out.println(str.substring(5));
		System.out.println(str.substring(0, 5));
		
		// .isEmpty()
		String kosong ="";
		if (kosong.isEmpty()) {
			System.out.println("True");
		}
	}

}
