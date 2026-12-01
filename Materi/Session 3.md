# Java - A: Session 3

> Review
- [ ] String Manipulation
    |Method|Deskripsi|Contoh|
    |:-:|:-:|:-:|
    |`str.length()`|Panjang string|`"BNCC".length(); // 4`|
    |`str.startsWith(String substr)`|Cek awalan string|`"BNCC".startsWith("BN"); // true`|
    |`str.endsWith(String substr)`|Cek akhiran string|`"BNCC".endsWith("CC"); // true`|
    |`str.equals(String str)`|Bandingkan isi string|`"BNCC".equals("BNCC"); // true`|
    |`str.toLowerCase()`|Ubah ke huruf kecil|`"BNCC".toLowerCase(); // bncc`|
    |`str.toUpperCase()`|Ubah ke huruf besar|`"bncc".toUpperCase(); // BNCC`|
    |`str.contains(String substr)`|Cari substring|`"BNCC".contains("NC"); // true`|
    |`str.concat(String str)`|Gabung string|`"BNCC".concat(" Java"); // BNCC Java`|
    |`str.substring(int first, int last)`|Ambil sebagian string|`"BNCC".substring(1, 3); // NC`|

- [ ] Math Function
    |Method|Deskripsi|Contoh|
    |:-:|:-:|:-:|
    |`Math.sqrt(double x)`|Akar kuadrat|`Math.sqrt(16); // 4.0`|
    |`Math.pow(double a, double b)`|a pangkat b|`Math.pow(2, 3); // 8.0`|
    |`Math.ceil(double x)`|Pembulatan ke atas|`Math.ceil(7.3); // 8.0`|
    |`Math.floor(double x)`|Pembulatan ke bawah|`Math.floor(7.8); // 7.0`|
    |`Math.round(double x)`|Pembulatan ke bilangan terdekat|`Math.round(7.8); // 8`|
    |`Math.rint(double x)`|Pembulatan ke bilangan terdekat|`Math.rint(7.8); // 8.0`|
    |`Math.sin(double x)`|Nilai sin(x)|`Math.sin(30); // -0.988...`|
    |`Math.cos(double x)`|Nilai cos(x)|`Math.cos(30); // 0.154...`|
    |`Math.tan(double x)`|Nilai tan(x)|`Math.tan(30); // -6.405...`|
    |`Math.random()`|Nilai acak 0.0 - 1.0|`Math.random(); // 0.1234...`|

> Main Course
- [ ] Array
    > Kumpulan data dengan tipe yang sama yang disimpan dalam satu variabel.

    - Elemen Array
        - Tipe data
            Jenis data yang disimpan di dalam array.
        - Nama variabel
            Nama untuk menyimpan array.
        - Index
            Posisi elemen di dalam array, dimulai dari **0**.
        - Length
            Jumlah elemen di dalam array, diakses dengan `array.length`.
        ```java
        int[] nilai = {80, 90, 70};

        // index:   0    1    2
        // nilai:  80   90   70
        ```
    - Karakteristik
        - Ukuran array **tetap** setelah dibuat, tidak bisa bertambah atau berkurang.
        - Semua elemen harus memiliki tipe data yang sama.
        - Dapat menyimpan tipe data primitive maupun object.
        - Jika array dibuat tanpa nilai awal, elemen akan berisi nilai default (`0` untuk angka, `false` untuk boolean, `null` untuk object).
    - Cara pendeklarasian
        ```java
        // Deklarasi saja
        int[] nilai;
        int nilai[]; // alternatif, cara lama

        // Deklarasi + ukuran array
        int[] nilai = new int[5]; // {0, 0, 0, 0, 0}

        // Deklarasi + nilai awal
        int[] nilai = {80, 90, 70};

        // Deklarasi + nilai awal (new)
        int[] nilai = new int[]{80, 90, 70};

        // Array of String
        String[] nama = {"Budi", "Andi", "Citra"};
        ```
    - Mengakses dan mengubah elemen
        ```java
        int[] nilai = {80, 90, 70};

        System.out.println(nilai[0]);    // 80
        System.out.println(nilai[1]);    // 90
        System.out.println(nilai.length); // 3

        nilai[1] = 95;
        System.out.println(nilai[1]);    // 95
        ```
    - Menampilkan seluruh elemen
        ```java
        import java.util.Arrays;

        int[] nilai = {80, 90, 70};
        System.out.println(Arrays.toString(nilai)); // [80, 90, 70]
        ```
    - Perulangan pada array
        ```java
        int[] nilai = {80, 90, 70};

        // For loop
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai ke-" + i + ": " + nilai[i]);
        }

        // For-each
        for (int n : nilai) {
            System.out.println(n);
        }
        ```
    - Array 2 dimensi
        ```java
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };

        System.out.println(matrix[0][2]);    // 3
        System.out.println(matrix[1][0]);    // 4
        System.out.println(matrix.length);   // 2
        System.out.println(matrix[0].length); // 3
        ```
    - Kesalahan umum
        ```java
        int[] nilai = {80, 90, 70};
        System.out.println(nilai[3]); // ArrayIndexOutOfBoundsException
        ```
        Index yang valid hanya `0` sampai `length - 1`.
    - Contoh program
        ```java
        import java.util.Scanner;

        public class ContohArray {
            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                System.out.print("Jumlah nilai: ");
                int n = sc.nextInt();

                int[] nilai = new int[n];
                int total = 0;

                for (int i = 0; i < n; i++) {
                    System.out.print("Nilai ke-" + (i + 1) + ": ");
                    nilai[i] = sc.nextInt();
                    total += nilai[i];
                }

                System.out.println("Rata-rata: " + ((double) total / n));
            }
        }
        ```

- [x] ArrayList
    > Array dinamis (resizable array) yang terdapat pada `java.util`.

    - Karakteristik
        - Ukuran menyesuaikan otomatis, tidak perlu menentukan panjang di awal.
        - Hanya dapat menyimpan object, bukan primitive.
            Gunakan wrapper: `Integer`, `Double`, `Character`, `Boolean`.
        - Menggunakan generic `<Tipe>` untuk menentukan tipe elemen.
        - Urutan elemen sesuai urutan penambahan.
        - Duplikat diperbolehkan.
        - Tidak synchronized (tidak thread-safe), tetapi lebih cepat untuk single thread.
        - Kapasitas bertambah sekitar 50% saat array internal penuh.
    - Elemen ArrayList
        - Tipe data (generic)
            Tipe object yang disimpan, ditulis di dalam `< >`.
        - Index
            Posisi elemen, dimulai dari **0** sampai `size() - 1`.
        - Size
            Jumlah elemen saat ini, diakses dengan `list.size()`.
    - Cara pendeklarasian
        ```java
        import java.util.ArrayList;

        ArrayList<String> nama = new ArrayList<>();
        ArrayList<Integer> angka = new ArrayList<>();
        ArrayList<Double> nilai = new ArrayList<>();
        ArrayList<Character> huruf = new ArrayList<>();
        ```
        ```java
        // Salah: ArrayList hanya menerima object
        ArrayList<int> nilai = new ArrayList<>(); // Error

        // Benar: gunakan wrapper
        ArrayList<Integer> nilai = new ArrayList<>();
        ```
    - Method / function
        - `list.add(T element);`
            > Menambahkan elemen di akhir list
            ```java
            ArrayList<String> nama = new ArrayList<>();
            nama.add("Budi");
            nama.add("Andi");
            System.out.println(nama); // [Budi, Andi]
            ```
        - `list.add(int index, T element);`
            > Menambahkan elemen pada index tertentu
            ```java
            ArrayList<String> nama = new ArrayList<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.add(1, "Citra");
            System.out.println(nama); // [Budi, Citra, Andi]
            ```
        - `list.set(int index, T element);`
            > Mengganti elemen pada index tertentu
            ```java
            ArrayList<String> nama = new ArrayList<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.set(0, "Dewi");
            System.out.println(nama); // [Dewi, Andi]
            ```
        - `list.get(int index);`
            > Mengambil elemen pada index tertentu
            ```java
            ArrayList<String> nama = new ArrayList<>();
            nama.add("Budi");
            nama.add("Andi");
            System.out.println(nama.get(1)); // Andi
            ```
        - `list.remove(int index);`
            > Menghapus elemen berdasarkan index
            ```java
            ArrayList<String> nama = new ArrayList<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.add("Citra");
            nama.remove(1);
            System.out.println(nama); // [Budi, Citra]
            ```
        - `list.remove(Object element);`
            > Menghapus elemen berdasarkan nilainya
            ```java
            ArrayList<String> nama = new ArrayList<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.add("Citra");
            nama.remove("Andi");
            System.out.println(nama); // [Budi, Citra]
            ```
            > Hati-hati untuk `ArrayList<Integer>`: `remove(1)` menghapus index, `remove(Integer.valueOf(1))` menghapus nilai.
            ```java
            ArrayList<Integer> angka = new ArrayList<>();
            angka.add(10);
            angka.add(20);

            angka.remove(0);                   // hapus index 0 (nilai 10)
            angka.remove(Integer.valueOf(20)); // hapus nilai 20
            System.out.println(angka);         // []
            ```
        - `list.clear();`
            > Menghapus semua elemen di dalam list
            ```java
            ArrayList<String> nama = new ArrayList<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.clear();
            System.out.println(nama); // []
            ```
            > ArrayList tidak memiliki method `removeAllElements()`, padanannya adalah `clear()`.
        - `list.size();`
            > Mengembalikan jumlah elemen di dalam list
            ```java
            ArrayList<String> nama = new ArrayList<>();
            nama.add("Budi");
            nama.add("Andi");
            System.out.println(nama.size()); // 2
            ```
    - Contoh program
        ```java
        import java.util.ArrayList;

        public class ContohArrayList {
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
                System.out.println(nama);          // []
            }
        }
        ```

- [x] Vector
    > Array dinamis seperti ArrayList, tetapi method-nya synchronized (thread-safe).

    - Karakteristik
        - Ukuran menyesuaikan otomatis.
        - Hanya dapat menyimpan object (gunakan wrapper), sama seperti ArrayList.
        - Menggunakan generic `<Tipe>`.
        - Method synchronized, sehingga aman digunakan oleh banyak thread.
        - Karena synchronized, performanya lebih lambat dibanding ArrayList.
        - Merupakan class lama (Java 1.0). Pada kode baru, ArrayList lebih disarankan.
        - Kapasitas bertambah 100% saat penuh (atau sesuai `capacityIncrement`).
    - Elemen Vector
        - Tipe data (generic)
            Tipe object yang disimpan, ditulis di dalam `< >`.
        - Index
            Posisi elemen, dimulai dari **0** sampai `size() - 1`.
        - Size
            Jumlah elemen saat ini, diakses dengan `vector.size()`.
    - Cara pendeklarasian
        ```java
        import java.util.Vector;

        Vector<String> nama = new Vector<>();
        Vector<Integer> angka = new Vector<>();

        // Kapasitas awal 10
        Vector<String> nama2 = new Vector<>(10);

        // Kapasitas awal 10, bertambah 5 setiap penuh
        Vector<String> nama3 = new Vector<>(10, 5);
        ```
    - Method / function
        - `vector.add(T element);`
            > Menambahkan elemen di akhir vector
            ```java
            Vector<String> nama = new Vector<>();
            nama.add("Budi");
            nama.add("Andi");
            System.out.println(nama); // [Budi, Andi]
            ```
        - `vector.add(int index, T element);`
            > Menambahkan elemen pada index tertentu
            ```java
            Vector<String> nama = new Vector<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.add(1, "Citra");
            System.out.println(nama); // [Budi, Citra, Andi]
            ```
        - `vector.set(int index, T element);`
            > Mengganti elemen pada index tertentu
            ```java
            Vector<String> nama = new Vector<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.set(0, "Dewi");
            System.out.println(nama); // [Dewi, Andi]
            ```
        - `vector.get(int index);`
            > Mengambil elemen pada index tertentu
            ```java
            Vector<String> nama = new Vector<>();
            nama.add("Budi");
            nama.add("Andi");
            System.out.println(nama.get(1)); // Andi
            ```
        - `vector.remove(int index);`
            > Menghapus elemen berdasarkan index
            ```java
            Vector<String> nama = new Vector<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.add("Citra");
            nama.remove(1);
            System.out.println(nama); // [Budi, Citra]
            ```
        - `vector.remove(Object element);`
            > Menghapus elemen berdasarkan nilainya
            ```java
            Vector<String> nama = new Vector<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.add("Citra");
            nama.remove("Andi");
            System.out.println(nama); // [Budi, Citra]
            ```
        - `vector.removeAllElements();`
            > Menghapus semua elemen di dalam vector
            ```java
            Vector<String> nama = new Vector<>();
            nama.add("Budi");
            nama.add("Andi");
            nama.removeAllElements();
            System.out.println(nama); // []
            ```
        - `vector.size();`
            > Mengembalikan jumlah elemen di dalam vector
            ```java
            Vector<String> nama = new Vector<>();
            nama.add("Budi");
            nama.add("Andi");
            System.out.println(nama.size()); // 2
            ```
        - `vector.capacity();`
            > Mengembalikan kapasitas penyimpanan vector saat ini
            ```java
            Vector<String> nama = new Vector<>(10);
            nama.add("Budi");
            System.out.println(nama.size());     // 1
            System.out.println(nama.capacity()); // 10
            ```
        - Catatan
            Vector juga memiliki method lama seperti `elementAt(int index)`, `firstElement()`, dan `lastElement()`.
    - Contoh program
        ```java
        import java.util.Vector;

        public class ContohVector {
            public static void main(String[] args) {
                Vector<String> nama = new Vector<>();

                nama.add("Budi");
                nama.add("Andi");
                nama.add("Citra");
                System.out.println(nama);          // [Budi, Andi, Citra]
                System.out.println(nama.size());   // 3

                nama.set(1, "Dewi");
                System.out.println(nama.get(1));   // Dewi

                nama.remove("Budi");
                System.out.println(nama);          // [Dewi, Citra]

                nama.removeAllElements();
                System.out.println(nama);          // []
            }
        }
        ```

- [x] Perbedaan Array, ArrayList, Vector
    |Aspek|Array|ArrayList|Vector|
    |:-:|:-:|:-:|:-:|
    |Ukuran|Tetap|Dinamis|Dinamis|
    |Tipe elemen|Primitive & object|Object (wrapper)|Object (wrapper)|
    |Package|-|`java.util`|`java.util`|
    |Panjang|`array.length`|`list.size()`|`vector.size()`|
    |Akses elemen|`array[index]`|`list.get(index)`|`vector.get(index)`|
    |Tambah / hapus|Manual (buat array baru)|`add()` / `remove()`|`add()` / `remove()`|
    |Sinkronisasi|Tidak|Tidak|Ya (synchronized)|
    |Kecepatan|Paling cepat|Cepat|Lebih lambat|
    |Kapasitas|Ditentukan saat dibuat|Bertambah ±50%|Bertambah 100%|
    |Sejak|Java 1.0|Java 1.2|Java 1.0|

    - Kapan menggunakan
        - Array
            Jumlah data sudah diketahui pasti, butuh tipe primitive, atau performa menjadi prioritas.
        - ArrayList
            Jumlah data berubah-ubah dan aplikasi berjalan pada single thread. Pilihan paling umum.
        - Vector
            Butuh operasi yang thread-safe. Untuk kode baru, lebih disarankan `Collections.synchronizedList(new ArrayList<>())` atau `CopyOnWriteArrayList`.

> Next Session
