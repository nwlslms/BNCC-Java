# Java - A: Session 2

> Review
- [x] Struktur Kontrol Program
    - If condition
        ```java
        if (syarat) {
            statement
        }

        if (syarat1) {
            statement1;
        } else {
            statementalternatif
        }

        if (syarat1) {
            statement1;
        } else if (syarat2) {
            statement2;
        } else {
            statementalternatif;
        }
        ```
    - Switch condition
        ```java
        switch(variabel) {
            case 1: statement1;break;
            case 2: statement2; break;
            default: alternatif; break;
        }
        ```

- [x] Struktur Perulangan
    - For loop
        ```java
        for(inisialisasi; syarat; linecode) {
            code loop;
        }

        String [] j;
        for(TipeData i : j) {

        }
        ```
    - Do-While loop
        > Pasti tereksekusi minimal sekali (Masuk loop terlebih dahulu, baru dicek syarat)
        ```java
        inisialisasi;
        int i = 0;
        do {
            System.output.println(i);
            i++;
        } while (syarat);
        ```
    - While Loop
        > Dicek syarat terlebih dahulu, baru masuk loop.
        ```java
        inisialisasi;
        int i = 0;
        while(syarat) {
            System.output.println(i);
            i++;
        }
        ```

> Main Course
- [x] String Manipulation
    Fungsi yang digunakan dalam manipulasi string:
    - `str.length();`
        > Return panjang string
        ```java
        String nama = "Budi Santoso";
        System.output.println(nama.length()); // 12
        ```
    - `str.startsWith(String Substr, int index);`
        > Return true | false dari substring akhir
        ```java
        String str = "BNCC Programming";
        System.out.println(str.startsWith("BNCC")); // True
        System.out.println(str.startsWith("Programming", 5)); // True
        ```
    - `str.endsWith(String str);`
        > Return true | false dari substring akhir
        ```java
        String str = "BNCC Programming";
        System.out.println(str.endsWith("Programming"));
        ```
    - `str.equals(String substr);`
        > Return true | false dari nilai str == substr
        ```java
        String str = "BNCC Programming";
        System.out.println(str.equals("BNCC Programming"));
        ```
    - `str.toLowerCase();`
        > Convert string menjadi huruf kecil
        ```java
        String str = "BNCC PROGRAMMING";
        System.out.println(str.toLowerCase()); // bncc programming
        ```
    - `str.toUpperCase();`
        > Convert string menjadi huruf besar
        ```java
        String str = "bncc programming";
        System.out.println(str.toUpperCase()); // BNCC PROGRAMMING
        ```
    - `str.contains(String substr);`
        > Mencari substr di dalam str
        ```java
        String str = "BNCC PROGRAMMING";
        System.out.println(str.contains("BNCC")); // True
        ```
    - `str.concat(String substr);`
        > Menggabungkan substr di belakang str
        ```java
        String str = "BNCC";
        System.out.println(str.concat(" Programming")); // BNCC Programming
        ```
    - `str.substring(int first, int last);`
        > Menampilkan string dari index first - last.
        ```java
        String str = "BNCC Programming";
        System.out.println(str.substring(0, 5)); // BNCC 
        System.out.println(str.substring(5)); // Programming
        ```

- [x] Math Function
    Fungsi matematika dalam java:
    - `Math.sqrt(int x)`
        > Menghasilkan akar kuadrat dari x
        ```java
        Math.sqrt(16); // 4
        ```
    - `Math.pow(int a, int b)`
        > Menghasilkan a ^ b
        ```java
        Math.pow(2, 3); // 8
        ```
    - `Math.ceil(float x)`
        > Menghasilkan pembulatan ke atas
        ```java
        Math.ceil(7.3); // 8
        ```
    - `Math.floor(float x)`
        > Menghasilkan pembulatan ke bawah
        ```java
        Math.ceil(7.8); // 7
        ```
    - `Math.round(float x);`
        > Menghasilkan pembulatan ke bilangan terdekat
        ```java
        Math.ceil(7.8); // 8
        // x >= 5 ke atas
        // x <= 4 ke bawah

        // 4.789 -> 4.79 -> 4.8 -> 5
        // 4.4 -> 4
        // 12.378 -> 12
        ```
    - `Math.rint(double x)`
        > Menghasilkan pembulatan ke bilangan terdekat
        ```java
        Math.rint(7.8); // 8
        // 12422.1235234624515
        ```
    - `Math.sin(double x)`
        > Menghasilkan nilai sin(x)
        ```java
        Math.sin(30); // 0
        ```
    - `Math.cos(double x)`
        > Menghasilkan nilai cos(x)
        ```java
        Math.cos(30); // 1
        ```
    - `Math.tan(double x)`
        > Menghasilkan nilai tan(x)
        ```java
        Math.tan(30); // 0
        ```
    - `Math.random()`
        > Menghasilkan nilai acak antara 0.0 - 1
        ```java
        Math.random(); //0.1234...
        ```
- [ ] Mini Project
    - Mini Calculator
        - Menu Loop
            ```txt
            1. Kalkulator sederhana [+, -, /, *, %, ^]
            2. Kalkulator fungsi [sin, cos, tan, ceil, floor, round, rint]
            3. Exit
            >> 1
            Kalkulator - i
            Masukkan a: 
            Masukkan OPERATOR:
            Masukkan b:
            Hasil: 

            1. Kalkulator sederhana
            2. Kalkulator fungsi
            >> 2
            Masukkan Operasi: 
            Masukkan a: 
            Hasil: 
            ```
> Next Session
Array, ArrayList, Vector