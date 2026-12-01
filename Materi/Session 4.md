# Java - A: Session 4

> Review
- [x] Array
    > Kumpulan data dengan tipe yang sama dan ukuran tetap.
    - Index dimulai dari **0**.
    - Panjang array diakses dengan `array.length`.
    ```java
    int[] nilai = {80, 90, 70};
    System.out.println(nilai[1]); // 90
    ```
- [x] ArrayList
    > Array dinamis yang terdapat pada `java.util`.
    - Hanya dapat menyimpan object (wrapper).
    - Method: `add()`, `set()`, `get()`, `remove()`, `clear()`, `size()`.
    ```java
    ArrayList<String> nama = new ArrayList<>();
    nama.add("Budi");
    System.out.println(nama.get(0)); // Budi
    ```
- [x] Vector
    > Array dinamis yang synchronized (thread-safe).
    - Method mirip ArrayList.
    - Memiliki `removeAllElements()` dan `capacity()`.
    ```java
    Vector<String> nama = new Vector<>();
    nama.add("Budi");
    nama.removeAllElements();
    System.out.println(nama); // []
    ```
- [x] Perbedaan Array, ArrayList, Vector
    |Aspek|Array|ArrayList|Vector|
    |:-:|:-:|:-:|:-:|
    |Ukuran|Tetap|Dinamis|Dinamis|
    |Tipe elemen|Primitive & object|Object (wrapper)|Object (wrapper)|
    |Sinkronisasi|Tidak|Tidak|Ya|
    |Kecepatan|Paling cepat|Cepat|Lebih lambat|

> Main Course
- [x] Object Oriented Programming (OOP)
    > Paradigma pemrograman yang mengorganisir code ke dalam **class** dan **object**.

    - Class
        Blueprint / cetakan untuk membuat object. Berisi attribute (data) dan method (perilaku).
    - Object
        Hasil nyata (instance) yang dibuat dari class.
    - Analogi
        Class `Mahasiswa` seperti cetakan, sedangkan object `budi` dan `andi` adalah hasil cetakannya.
    - 4 Pilar OOP
        - Encapsulation
            Membungkus data dan method dalam satu class, serta membatasi akses data menggunakan access modifier dan getter/setter.
        - Inheritance
            Class anak mewarisi attribute dan method dari class induk menggunakan `extends`.
        - Polymorphism
            Satu method atau perintah dapat memiliki banyak bentuk (overloading dan overriding).
        - Abstraction
            Menyembunyikan detail implementasi dan hanya menampilkan hal yang penting (abstract class dan interface).
    - Keuntungan OOP
        - Code lebih rapi dan modular.
        - Mudah digunakan ulang (reusable).
        - Mudah dikembangkan dan dirawat.

- [x] Access Modifier
    > Keyword yang menentukan siapa saja yang boleh mengakses class, attribute, method, atau constructor.

    - Tipe Access Modifier
        |Modifier|Class|Package|Subclass|Global|
        |:-:|:-:|:-:|:-:|:-:|
        |`private`|Ya|Tidak|Tidak|Tidak|
        |Default|Ya|Ya|Tidak|Tidak|
        |`protected`|Ya|Ya|Ya|Tidak|
        |`public`|Ya|Ya|Ya|Ya|
    - `private`
        > Hanya dapat diakses dari dalam class itu sendiri.
    - Default (tanpa modifier)
        > Hanya dapat diakses dari class lain yang berada dalam package yang sama.
    - `protected`
        > Dapat diakses dari package yang sama dan dari subclass, walaupun subclass berada di package yang berbeda.
    - `public`
        > Dapat diakses dari mana saja.
    - Penggunaan Access Modifier
        - Default
            ```java
            // File: Hewan.java
            package latihan;

            class Hewan {
                String nama = "Kucing"; // default
            }
            ```
            ```java
            // File: Main.java
            package latihan;

            public class Main {
                public static void main(String[] args) {
                    Hewan h = new Hewan();
                    System.out.println(h.nama); // Kucing
                }
            }
            ```
            Class `Hewan` tidak dapat diakses dari package lain karena tidak memiliki modifier `public`.
        - `private`
            ```java
            class Rekening {
                private double saldo = 1000000;

                public double getSaldo() {
                    return saldo;
                }

                public void setSaldo(double saldo) {
                    this.saldo = saldo;
                }
            }
            ```
            ```java
            public class Main {
                public static void main(String[] args) {
                    Rekening r = new Rekening();

                    // System.out.println(r.saldo); // Error: saldo has private access
                    System.out.println(r.getSaldo()); // 1000000.0

                    r.setSaldo(2500000);
                    System.out.println(r.getSaldo()); // 2500000.0
                }
            }
            ```
            Attribute `saldo` tidak bisa diakses langsung, sehingga harus melalui method `getSaldo()` dan `setSaldo()`.
        - `protected`
            ```java
            class Kendaraan {
                protected String merek = "Toyota";
            }
            ```
            ```java
            class Mobil extends Kendaraan {
                void tampil() {
                    System.out.println(merek); // Toyota
                }
            }
            ```
            ```java
            public class Main {
                public static void main(String[] args) {
                    Mobil m = new Mobil();
                    m.tampil(); // Toyota
                }
            }
            ```
        - `public`
            ```java
            // File: Mahasiswa.java
            public class Mahasiswa {
                public String nama = "Budi";

                public void tampil() {
                    System.out.println("Nama: " + nama);
                }
            }
            ```
            ```java
            // File: Main.java
            public class Main {
                public static void main(String[] args) {
                    Mahasiswa m = new Mahasiswa();
                    m.tampil(); // Nama: Budi

                    m.nama = "Andi";
                    m.tampil(); // Nama: Andi
                }
            }
            ```
    - Catatan
        - Access modifier dapat digunakan pada class, attribute, method, dan constructor.
        - Untuk class utama (top-level), hanya `public` dan default yang diperbolehkan.
        - `public class` harus disimpan pada file dengan nama yang sama, misalnya `public class Mahasiswa` disimpan sebagai `Mahasiswa.java`.

- [x] Class dan Object
    > Class adalah blueprint, object adalah instance (hasil nyata) dari class.

    - Struktur class
        ```java
        public class Mahasiswa {
            // Attribute
            String nama;
            int umur;

            // Method
            void perkenalan() {
                System.out.println("Halo, saya " + nama);
            }
        }
        ```
    - Membuat object
        ```java
        public class Main {
            public static void main(String[] args) {
                Mahasiswa budi = new Mahasiswa();

                budi.nama = "Budi";
                budi.umur = 20;
                budi.perkenalan(); // Halo, saya Budi
            }
        }
        ```
        - `Mahasiswa` adalah tipe data (class).
        - `budi` adalah nama variabel object.
        - `new Mahasiswa()` digunakan untuk membuat object.
        - Tanda `.` digunakan untuk mengakses attribute dan method.
    - Satu class dapat membuat banyak object
        ```java
        public class Main {
            public static void main(String[] args) {
                Mahasiswa budi = new Mahasiswa();
                budi.nama = "Budi";
                budi.umur = 20;

                Mahasiswa andi = new Mahasiswa();
                andi.nama = "Andi";
                andi.umur = 22;

                budi.perkenalan(); // Halo, saya Budi
                andi.perkenalan(); // Halo, saya Andi

                System.out.println(budi.umur); // 20
                System.out.println(andi.umur); // 22
            }
        }
        ```
        Setiap object memiliki data (state) sendiri, walaupun dibuat dari class yang sama.

- [x] Constructor
    > Method khusus yang otomatis dipanggil saat object dibuat.

    - Karakteristik
        - Nama constructor sama dengan nama class.
        - Tidak memiliki return type, tidak menggunakan `void`.
        - Dipanggil otomatis saat membuat object dengan `new`.
        - Dapat memiliki parameter.
        - Dapat lebih dari satu constructor (constructor overloading).
    - Constructor default
        ```java
        public class Mahasiswa {
            String nama;
            int umur;
        }
        ```
        Jika tidak membuat constructor, Java akan membuat constructor default tanpa parameter secara otomatis.
        ```java
        Mahasiswa m = new Mahasiswa(); // memanggil constructor default
        ```
    - Constructor tanpa parameter
        ```java
        public class Mahasiswa {
            String nama;
            int umur;

            public Mahasiswa() {
                nama = "Tanpa Nama";
                umur = 0;
            }
        }
        ```
        ```java
        Mahasiswa m = new Mahasiswa();
        System.out.println(m.nama); // Tanpa Nama
        ```
    - Constructor dengan parameter
        ```java
        public class Mahasiswa {
            String nama;
            int umur;

            public Mahasiswa(String nama, int umur) {
                this.nama = nama;
                this.umur = umur;
            }

            void tampil() {
                System.out.println(nama + " - " + umur);
            }
        }
        ```
        ```java
        Mahasiswa m = new Mahasiswa("Budi", 20);
        m.tampil(); // Budi - 20
        ```
        `this` digunakan untuk merujuk ke attribute milik object saat ini.
    - Constructor overloading
        ```java
        public class Mahasiswa {
            String nama;
            int umur;

            public Mahasiswa() {
                this.nama = "Tanpa Nama";
                this.umur = 0;
            }

            public Mahasiswa(String nama) {
                this.nama = nama;
                this.umur = 0;
            }

            public Mahasiswa(String nama, int umur) {
                this.nama = nama;
                this.umur = umur;
            }

            void tampil() {
                System.out.println(nama + " - " + umur);
            }
        }
        ```
        ```java
        public class Main {
            public static void main(String[] args) {
                Mahasiswa m1 = new Mahasiswa();
                Mahasiswa m2 = new Mahasiswa("Budi");
                Mahasiswa m3 = new Mahasiswa("Andi", 22);

                m1.tampil(); // Tanpa Nama - 0
                m2.tampil(); // Budi - 0
                m3.tampil(); // Andi - 22
            }
        }
        ```
    - Catatan
        Jika sudah membuat constructor sendiri, Java tidak lagi membuat constructor default secara otomatis.

- [x] Package
    > Folder / direktori yang digunakan untuk mengelompokkan class dan menghindari nama class yang sama.

    - Fungsi Package
        - Mengelompokkan class sesuai fitur atau modul.
        - Menghindari bentrok nama class.
        - Mengatur hak akses default dan `protected`.
    - Struktur folder
        ```txt
        src
        └── com
            └── bncc
                ├── model
                │   └── Mahasiswa.java
                └── main
                    └── Main.java
        ```
    - Pembuatan package
        - Klik kanan folder `src` pada IDE.
        - Pilih **New** → **Package**.
        - Isi nama package, misalnya `com.bncc.model`.
        - Buat class di dalam package tersebut.
        - Folder akan otomatis mengikuti nama package.
    - Deklarasi package
        ```java
        package com.bncc.model;
        ```
        Deklarasi package ditulis pada baris paling atas file, sebelum `import`.
    - Import package
        ```java
        import com.bncc.model.Mahasiswa;
        ```
        ```java
        import com.bncc.model.*;
        ```
        Class yang berada dalam package yang sama tidak perlu di-import.
    - Contoh penggunaan
        ```java
        // File: src/com/bncc/model/Mahasiswa.java
        package com.bncc.model;

        public class Mahasiswa {
            public String nama;

            public Mahasiswa(String nama) {
                this.nama = nama;
            }

            public void tampil() {
                System.out.println("Nama: " + nama);
            }
        }
        ```
        ```java
        // File: src/com/bncc/main/Main.java
        package com.bncc.main;

        import com.bncc.model.Mahasiswa;

        public class Main {
            public static void main(String[] args) {
                Mahasiswa m = new Mahasiswa("Budi");
                m.tampil(); // Nama: Budi
            }
        }
        ```
    - Package bawaan Java
        ```java
        import java.util.Scanner;
        import java.util.ArrayList;
        import java.util.Vector;
        ```
        `java.util` adalah contoh package yang sudah disediakan Java.
    - Aturan penamaan
        - Menggunakan huruf kecil.
        - Menggunakan reverse domain, misalnya `com.bncc.model`.
        - Tidak boleh mengandung spasi.

> Next Session
