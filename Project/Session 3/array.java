import java.util.ArrayList;

public class array {
    public static void main(String[] args) {
        ArrayList<String> nama = new ArrayList<>();

        nama.add("Budi");
        nama.add("Andi");
        nama.add("Citra");
        System.out.println(nama);          // [Budi, Andi, Citra]
        System.out.println(nama.size());   // 3

        nama.set(1, "Dewi");
        System.out.println(nama.get(1));   // Dewi

        nama.remove("Budi");
        System.out.println(nama);          // [Dewi, Citra]

        nama.clear();
        System.out.println(nama);  
    }
}