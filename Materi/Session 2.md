# Java - A: Session 2

> Review

> Main Course
- [ ] String Manipulation
    Fungsi yang digunakan dalam manipulasi string:
    - `str.length();`
        > Return panjang string
        ```java
        String nama = "Budi Santoso";
        System.output.println(nama.length()); // 12
        ```
    - `str.startsWith(String str, int index);`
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

- [ ] Math Function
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
        ```
    - `Math.rint(double x)`
        > Menghasilkan pembulatan ke bilangan terdekat
        ```java
        Math.rint(7.8); // 8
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
        > Menghasilkan nilai acak antara 0.0 - 0.1
        ```java
        Math.random(); //0.1234...
        ```
- [ ] Mini Project
    - Mini Calculator
    - Database archive

> Next Session
Array, ArrayList, Vector