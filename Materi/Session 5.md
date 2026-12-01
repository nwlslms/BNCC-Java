# Java - A: Session 5

> Review
- [x] OOP
    > Paradigma pemrograman berbasis class dan object.
    - Class adalah blueprint, object adalah instance dari class.
    - Object dibuat menggunakan keyword `new`.
    - 4 pilar OOP
        |Pilar|Deskripsi|
        |:-:|:-:|
        |Encapsulation|Membungkus data dan method, membatasi akses data|
        |Inheritance|Mewarisi attribute dan method dari class induk|
        |Polymorphism|Satu method dapat memiliki banyak bentuk|
        |Abstraction|Menyembunyikan detail implementasi|
- [x] Access Modifier
    |Modifier|Class|Package|Subclass|Global|
    |:-:|:-:|:-:|:-:|:-:|
    |`private`|Ya|Tidak|Tidak|Tidak|
    |Default|Ya|Ya|Tidak|Tidak|
    |`protected`|Ya|Ya|Ya|Tidak|
    |`public`|Ya|Ya|Ya|Ya|
- [x] Constructor
    - Nama sama dengan nama class.
    - Tidak memiliki return type.
    - Dipanggil otomatis saat object dibuat.
    - Dapat memiliki parameter dan dapat di-overload.
    ```java
    public class Mahasiswa {
        String nama;

        public Mahasiswa(String nama) {
            this.nama = nama;
        }

        public Mahasiswa() {
            this.nama = "";
        }
    }
    ```
- [x] Package
    - Deklarasi `package` ditulis di baris paling atas file.
    - Class dari package lain diakses dengan `import`.
    - Class dalam package yang sama tidak perlu di-import.
    ```java
    package com.bncc.model;

    import java.util.ArrayList;
    ```

> Main Course
- [x] Encapsulation
    > Membungkus data dan method dalam satu class, serta membatasi akses langsung terhadap data.

    - Konsep
        - Attribute dibuat `private` agar tidak dapat diubah langsung dari luar class.
        - Akses data dilakukan melalui method `public`, yaitu getter dan setter.
        - Getter digunakan untuk mengambil nilai attribute.
        - Setter digunakan untuk mengubah nilai attribute.
        - Setter dapat digunakan untuk melakukan validasi sebelum data disimpan.
    - Tanpa Encapsulation
        ```java
        class Mahasiswa {
            public String nama;
            public int umur;
        }
        ```
        ```java
        public class Main {
            public static void main(String[] args) {
                Mahasiswa m = new Mahasiswa();

                m.nama = "Budi";
                m.umur = -5; // langsung diubah tanpa validasi

                System.out.println(m.umur); // -5
            }
        }
        ```
    - Dengan Encapsulation
        ```java
        // File: Mahasiswa.java
        public class Mahasiswa {
            private String nama;
            private int umur;

            public String getNama() {
                return nama;
            }

            public void setNama(String nama) {
                this.nama = nama;
            }

            public int getUmur() {
                return umur;
            }

            public void setUmur(int umur) {
                if (umur > 0) {
                    this.umur = umur;
                } else {
                    System.out.println("Umur tidak valid");
                }
            }
        }
        ```
        ```java
        // File: Main.java
        public class Main {
            public static void main(String[] args) {
                Mahasiswa m = new Mahasiswa();

                m.setNama("Budi");
                m.setUmur(20);

                System.out.println(m.getNama()); // Budi
                System.out.println(m.getUmur()); // 20

                // m.nama = "Andi"; // Error: nama has private access
                m.setUmur(-5); // Umur tidak valid
                System.out.println(m.getUmur()); // 20
            }
        }
        ```
    - Manfaat Encapsulation
        - Data terlindungi dari perubahan sembarangan.
        - Validasi data terpusat di dalam setter.
        - Implementasi internal dapat diubah tanpa memengaruhi class lain.
        - Class lain hanya bergantung pada method `public` yang tersedia.
    - Analogi
        Saldo ATM tidak dapat diubah secara langsung. Perubahan harus melalui proses setor atau tarik yang sudah ditentukan.

- [x] Inheritance
    > Mekanisme pewarisan attribute dan method dari class induk ke class anak.

    - Istilah
        - Superclass / parent / base class: class induk.
        - Subclass / child / derived class: class anak.
        - Subclass dibuat menggunakan keyword `extends`.
        - Hubungan inheritance adalah hubungan **is-a**.
            Contoh: `Kucing` is-a `Hewan`.
    - Contoh dasar
        ```java
        // File: Hewan.java
        class Hewan {
            String nama = "Hewan";

            void makan() {
                System.out.println(nama + " sedang makan");
            }
        }
        ```
        ```java
        // File: Kucing.java
        class Kucing extends Hewan {
            String warna = "Putih";

            void suara() {
                System.out.println("Meong");
            }
        }
        ```
        ```java
        // File: Main.java
        public class Main {
            public static void main(String[] args) {
                Kucing k = new Kucing();

                k.nama = "Kucing";
                k.makan(); // Kucing sedang makan
                k.suara(); // Meong

                System.out.println(k.warna); // Putih
            }
        }
        ```
        `Kucing` dapat menggunakan attribute `nama` dan method `makan()` milik `Hewan`.
    - Constructor pada Inheritance
        ```java
        class Hewan {
            String nama;

            Hewan(String nama) {
                this.nama = nama;
            }

            void makan() {
                System.out.println(nama + " sedang makan");
            }
        }
        ```
        ```java
        class Kucing extends Hewan {
            Kucing(String nama) {
                super(nama); // memanggil constructor milik Hewan
            }
        }
        ```
        ```java
        public class Main {
            public static void main(String[] args) {
                Kucing k = new Kucing("Kucing");
                k.makan(); // Kucing sedang makan
            }
        }
        ```
        `super(...)` digunakan untuk memanggil constructor superclass dan harus berada pada baris pertama constructor subclass.
    - Method Overriding
        > Subclass mendefinisikan ulang method yang sudah ada pada superclass.
        ```java
        class Hewan {
            void suara() {
                System.out.println("Suara hewan");
            }
        }
        ```
        ```java
        class Kucing extends Hewan {
            @Override
            void suara() {
                super.suara(); // memanggil method milik Hewan
                System.out.println("Meong");
            }
        }
        ```
        ```java
        public class Main {
            public static void main(String[] args) {
                Kucing k = new Kucing();
                k.suara();
                // Suara hewan
                // Meong
            }
        }
        ```
        - `@Override` bersifat opsional, tetapi disarankan agar kesalahan penulisan method terdeteksi.
        - Signature method harus sama: nama, parameter, dan return type.
        - Method `final` tidak dapat di-override.
        - Overloading berbeda dengan overriding: overloading memiliki nama method sama tetapi parameter berbeda, sedangkan overriding memiliki signature yang sama pada subclass.
    - Access Modifier pada Inheritance
        ```java
        class Hewan {
            private String rahasia = "rahasia";
            protected String nama = "Hewan";
            public int umur = 3;
            String jenis = "Mamalia"; // default

            public String getRahasia() {
                return rahasia;
            }
        }
        ```
        ```java
        class Kucing extends Hewan {
            void tampil() {
                // System.out.println(rahasia); // Error: private tidak dapat diakses
                System.out.println(nama);        // protected
                System.out.println(umur);        // public
                System.out.println(jenis);       // default (package sama)
                System.out.println(getRahasia()); // akses melalui getter
            }
        }
        ```
        - `private` tidak dapat diakses langsung oleh subclass.
        - `protected` dapat diakses oleh subclass.
        - `public` dapat diakses dari mana saja.
        - Default hanya dapat diakses jika subclass berada dalam package yang sama.
    - Catatan
        - Java hanya mendukung single inheritance untuk class, yaitu satu subclass hanya memiliki satu superclass.
        - Semua class di Java secara otomatis merupakan turunan dari class `Object`.

- [x] final Class dan Method
    > Keyword `final` digunakan untuk mencegah perubahan pada class, method, atau variable.

    - final Class
        > Class yang tidak dapat diwariskan (tidak dapat di-extends).
        ```java
        final class Kendaraan {
            void tampil() {
                System.out.println("Kendaraan");
            }
        }
        ```
        ```java
        // Error: cannot inherit from final Kendaraan
        class Mobil extends Kendaraan {
        }
        ```
        Contoh class bawaan Java yang bersifat final adalah `String`.
    - final Method
        > Method yang tidak dapat di-override oleh subclass.
        ```java
        class Kendaraan {
            final void tampil() {
                System.out.println("Kendaraan");
            }
        }
        ```
        ```java
        class Mobil extends Kendaraan {
            // Error: tampil() in Mobil cannot override tampil() in Kendaraan
            // @Override
            // void tampil() {
            //     System.out.println("Mobil");
            // }
        }
        ```
        Method `final` tetap dapat dipanggil oleh subclass.
        ```java
        class Mobil extends Kendaraan {
            void info() {
                tampil(); // Kendaraan
                System.out.println("Mobil");
            }
        }
        ```
    - final Variable
        > Variable yang nilainya tidak dapat diubah setelah diberi nilai.
        ```java
        final double PI = 3.14;
        // PI = 3.15; // Error: cannot assign a value to final variable PI
        ```
    - Kapan menggunakan `final`
        - Class: mencegah perubahan perilaku class inti.
        - Method: menjaga implementasi method agar tidak diubah oleh subclass.
        - Variable: membuat nilai konstanta.
    - Contoh gabungan Encapsulation, Inheritance, dan final
        ```java
        // File: Karyawan.java
        class Karyawan {
            private String nama;
            private double gaji;

            public Karyawan(String nama, double gaji) {
                this.nama = nama;
                setGaji(gaji);
            }

            public String getNama() {
                return nama;
            }

            public double getGaji() {
                return gaji;
            }

            public void setGaji(double gaji) {
                if (gaji >= 0) {
                    this.gaji = gaji;
                } else {
                    System.out.println("Gaji tidak valid");
                }
            }

            public void tampil() {
                System.out.println("Nama: " + nama);
                System.out.println("Gaji: " + gaji);
            }
        }
        ```
        ```java
        // File: Manager.java
        final class Manager extends Karyawan {
            private double bonus;

            public Manager(String nama, double gaji, double bonus) {
                super(nama, gaji);
                this.bonus = bonus;
            }

            @Override
            public void tampil() {
                super.tampil();
                System.out.println("Bonus: " + bonus);
            }
        }
        ```
        ```java
        // File: Main.java
        public class Main {
            public static void main(String[] args) {
                Manager m = new Manager("Budi", 5000000, 1000000);

                m.tampil();
                // Nama: Budi
                // Gaji: 5000000.0
                // Bonus: 1000000.0

                m.setGaji(-100); // Gaji tidak valid
            }
        }
        ```
        Class `Manager` dibuat `final` sehingga tidak dapat diturunkan lagi. Data `nama` dan `gaji` tetap diakses melalui getter/setter (encapsulation) dan diwarisi dari `Karyawan` (inheritance).

> Next Session
