# Java - A: Session 1

> Review

> Main Course
- [x] Java Programming Language: Introduction
    *Write Once, Run Everywhere*
    - Java merupakan bahasa pemrograman yang ditemukan oleh **James Gosling**.
    - Merupakan pengembangan dari C dan C++.
    - Java merupakan bahasa yang digunakan dalam Object Oriented Programming (OOP).
    - C: Function and Struct
    - C++/Java/Python: Class dan Object
    - Proses Java: Code (.java) -> Compiling bytecode (.class) -> Execute (Java Virtual Machine)

- [x] Installing JDK & IDE
    - [Java 27](https://www.oracle.com/java/technologies/downloads/)
    - [Eclipse](https://www.eclipse.org/)

- [x] File Structure
    - Project
        File tempat kita menyimpan projek Java.
    - Class
        File tempat kita menulis code.

- [x] Data Types
    > Jenis data yang disimpan.
    - Primitive
        |Primitive|Wrapper|Rentang|Bit|
        |:-:|:-:|:-:|:-:|
        |char|Character|-128 s/d 127 (ASCII)|1|
        |byte|Byte|-128 s/d 127|8|
        |short|Short|-32768 s/d 32767|16|
        |int|Integer|-2147483648 s/d 2147483647|32|
        |long|Long|-9223372036854775808 s/d -9223372036854775807|64|
        |float|Float|6-7 digit presisi|32|
        |double|Double|15 digit presisi|64|
        |boolean|Boolean|true/false|1|

    - Abstract
        |Jenis|Konsep|
        |:-:|:-:|
        |Stack|Last In First Out|
        |Queue|First In First Out|
        |Set|Kumpulan data tanpa duplikat|
        |Map|Data pair key-value|

    - Typecasting
        > Convert antar tipe data
        - Autoboxing
            Primitive diubah menjadi Wrapper
            ```java
            char ch = 'a';
            Character chs = ch;
            ```
        - Unboxing
            Wrapper diubah menjadi Primitive
            ```java
            Character ch = 'a';
            char chs = ch;
            ```
        - Convert
            Mengubah antar tipe data
            ```java
            float A = 9.8;
            int B = (int) A; // 9
            ```
- [x] Variable
    > Nama suatu penyimpan data.
    - Tidak boleh spasi.
    - Diawali alphabet.
    - Tidak boleh karakter khusus.
    - Tidak boleh reserved keyword.
    - Tidak boleh identik.
    - Camel Case
        ```java
        Integer iniAdalahCamelCase.
        ```
    - Global & Local Variable
        Hak akses penggunaan variabel.

- [x] I/O
    ```java.util.*;```
    - Input
        ```java
        Scanner sc = new Scanner(System.in);
        sc.nextLine(); //String
        sc.nextInt(); //Int
        sc.nextFloat(); //Float
        sc.nextDouble(); //Double
        sc.nextByte(); //Byte
        sc.nextLong(); //Long
        sc.nextShort(); //Short
        ```
    - Output
        ```java
        System.out.println(); //Text + \n
        System.out.print(); //Text
        System.out.printf(); //Output format C
        ```
- [x] Operator
    - Arithmetic
        ```java
        total = A + B; // Penjumlahan
        total = A - B; // Pengurangan
        total = A * B; // Perkalian
        total = A / B; // Pembagian
        total = A % B; // Sisa bagi dari A / B
        total++; // total = total + 1;
        total--; // total = total - 1;
        ```
    - Relational
        ```java
        hasil = A == B; // Sama dengan
        hasil = A != B; // Bukan sama dengan
        hasil = A > B; // Lebih dari
        hasil = A < B; // Kurang dari
        hasil = A >= B; // Lebih sama dengan dari
        hasil = A <= B; // Kurang sama dengan dari
        ```
    - Logical
        |Operator|Deskripsi|
        |:-:|:-:|
        |&&|1 jika kedua bit 1|
        |$\|\|$|1 jika salah satu bit 1|
        |!|Mengubah bitt 1 menjadi 0|

    - Bitwise
        |Operator|Deskripsi|
        |:-:|:-:|
        |&|1 jika kedua bit adalah 1|
        |$\|$|1 jika salah satu bit adalah 1|
        |^|1 jika jumlah 1 ganjil|
        |~|Mengubah bit 1 menjadi 0|
        |<<|Menggeser bit ke kiri|
        |>>|Menggeser bit ke kanan|
   
    - Assignment
        ```java
        hasil = b; // Menugaskan b disimpan hasil
        hasil += b; // hasil = hasil + b;
        hasil -= b; // hasil = hasil - b;
        hasil /= b; // hasil = hasil / b;
        hasil *= b; // hasil = hasil * b;
        hasil %= b; // hasil = hasil % b;
        ```
- [x] Selection
    > Struktur cabang alternatif pemrograman
    - If condition
        ```java
        if (syarat) {
            aksi1;
        }

        // if-else
        if (syarat1) {
            aksi1;
        } else {
            aksiAlternatif;
        }

        // if-else if-else
        if (syarat1) {
            aksi1;
        } else if (syaratn) {
            aksiN;
        } else {
            aksiAlternatif;
        }

        // Nested if
        if (syarat1) {
            if (syarat11) {
                aksi11;
            } else if (syarat12) {
                aksi12;
            }
        }
        ```
    - Ternary
        ```java
        if (syarat1) {
            aksi1;
        } else {
            alternatif;
        }

        String status = (syarat1) ? aksi1 : alternatif;
        ```
    - Switch
        ```java
        switch(variable){
            case 1:
                aksi1;
                break;
            case 2:
                aksi2;
                break;
            case 3:
                aksi3;
                break;
            default;
                alternatif;
                break;
        }
        ```
- [x] Repetition
    > Konsep proses perulangan dalam pemrograman
    - For loop
        ```java
        for(inisialisasi; syarat; code) {
            statement;
        }

        String[] nama = {"A", "B", "C"};
        for(String i : nama) {
            System.out.println(i);
        }
        ```
    - Do While
        ```java
        inisialisasi;
        do {
            statement;
            increment/decrement;
        } while (syarat);
        ```
    - While
        ```java
        inisialisasi;
        while (syarat) {
            statement;
            increment/decrement;
        }
        ```
- [x] Review
    - Menghitung nilai rata-rata
        - Input Nama
        - Jumlah nilai yang diinput
        - Input semua nilainya
        - Tampilkan rata-rata
        ```java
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
        ```
> Next Session