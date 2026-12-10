
# Pertemuan 10 — Polymorphism (Concept & Case Study)

<p>
  <img src="https://img.shields.io/badge/Topic-Polymorphism-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Quiz-Katalog_Alat_Musik-E07A5F?style=flat-square" alt="Quiz" />
  <img src="https://img.shields.io/badge/Java-25_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan kesepuluh membahas konsep **Polymorphism (Polimorfisme)** dalam mata kuliah **Pemrograman Berorientasi Objek (CSF308)**.

Pada pertemuan ini dipelajari bagaimana satu nama *method* atau variabel referensi kelas induk (*Superclass*) dapat digunakan untuk menjalankan berbagai perilaku spesifik dari kelas-kelas turunannya (*Subclass*) melalui mekanisme **Method Overriding** dan **Dynamic Method Dispatch**, yang diimplementasikan secara langsung dalam studi kasus **Katalog Alat Musik** (`AlatMusik`, `Gitar`, `Piano`, `Drum`, dan `Main`).

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep dan prinsip kerja **Polymorphism** dalam Pemrograman Berorientasi Objek.
2. Menganalisis kelebihan, kekurangan, serta perbedaan mendasar antara **Inheritance** dan **Polymorphism**.
3. Mengimplementasikan **Polymorphism** (gabungan *Encapsulation*, *Inheritance*, dan *Method Overriding*) ke dalam proyek pemrograman Java.

## 1. Apa itu Polymorphism?

**Polymorphism** berasal dari kata *poly* (banyak) dan *morph* (bentuk), yaitu kemampuan suatu objek atau nama *method* yang sama untuk memiliki beragam bentuk perilaku berbeda sesuai dengan tipe objek aslinya saat program berjalan (*runtime*).

Dalam proyek studi kasus **Katalog Alat Musik**, kelas induk `AlatMusik` mendefinisikan kerangka perilaku umum melalui *method* `dimainkan()`, kemudian setiap kelas turunan (`Gitar`, `Piano`, dan `Drum`) menimpanya (`@Override`) untuk menghasilkan bunyi dan cara memainkan alat musik yang berbeda-beda.

```Java
               +-----------------------------+
               |      class AlatMusik        |  <-- Superclass
               |      + dimainkan()          |
               +--------------+--------------+
                              │
        ┌─────────────────────┼─────────────────────┐
        ▼                     ▼                     ▼
+---------------+     +---------------+     +---------------+
|  class Gitar  |     |  class Piano  |     |  class Drum   |  <-- Subclass
| + dimainkan() |     | + dimainkan() |     | + dimainkan() |
| ("Jrengg...") |     | ("Ting...")   |     | ("Dug...tak") |
+---------------+     +---------------+     +---------------+
```

## 2. Kelebihan dan Kekurangan Polymorphism di Java

### 2.1 Kelebihan (Advantages)

1. M eningkatkan Code Reusability : Objek dari kelas turunan yang berbeda (Gitar, Piano, Drum) dapat disimpan dan diproses melalui satu tipe referensi kelas induk yang sama (AlatMusik).

2. Keterbacaan & Pemeliharaan Kode Lebih Baik : Mengurangi duplikasi kode saat mencetak informasi atau menjalankan perilaku umum.

3. Mendukung Pengikatan Dinamis (Dynamic Binding) : Java secara otomatis mengeksekusi method dimainkan() milik objek spesifik pada saat runtime.

## 2.2 Kekurangan (Disadvantages)

* **Alur Perilaku Objek Lebih Kompleks :** Pada hierarki kelas yang besar, penelusuran implementasi *method* yang dijalankan membutuhkan pemahaman struktur pewarisan.
* **Overhead Performa Saat *Runtime* :** Penentuan *method* secara dinamis memerlukan sedikit komputasi tambahan saat program dieksekusi.

## 3. Perbedaan antara Inheritance dan Polymorphism


| **Aspek**                      | **Inheritance (Pewarisan)**                                                                 | **Polymorphism (Polimorfisme)**                                                                                       |
| -------------------------------- | --------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| **Fokus Utama**                | Membentuk kelas baru berdasarkan kelas yang sudah ada untuk mewarisi atribut dan *method* . | Menggunakan nama*method*atau referensi induk yang sama untuk menjalankan perilaku berbeda.                            |
| **Tujuan**                     | Berbagi struktur data dan fungsi umum dari induk ke anak ( *code sharing* ).                | Memberikan fleksibilitas perilaku spesifik pada masing-masing objek turunan.                                          |
| **Penerapan pada Studi Kasus** | `Gitar`,`Piano`, dan`Drum`mewarisi`nama`,`bahan`, dan`harga`dari`AlatMusik`(`extends`).     | Variabel`AlatMusik alat`memanggil`alat.getInfoLengkap()`yang otomatis mengeksekusi`dimainkan()`sesuai jenis objeknya. |

## 4. Implementasi Kode Program (`Pertemuan_10.Quiz`)

### 4.1 Superclass `AlatMusik.java`

   Menerapkan Encapsulation (private atribut, getter/setter), method protected (getBahan(), cekSuara()), serta method dimainkan() yang akan di-override oleh subclass :

```Java
package Pertemuan_10.Quiz;

public class AlatMusik {
    private String nama;
    private String bahan;
    private int harga;

    public AlatMusik(String nama, String bahan, int harga) {
        this.nama = nama;
        this.bahan = bahan;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public int getHarga() { return harga; }
    public void setHarga(int harga) { this.harga = harga; }

    public void setBahan(String bahan) { this.bahan = bahan; }

    protected String getBahan() {
        return bahan;
    }

    protected String cekSuara(String nada) {
        return "Bunyi      : " + nada + "\n";
    }

    public String dimainkan() {
        return cekSuara("bunyi alat musik");
    }

    public String getInfoLengkap() {
        return "Alat Musik : " + nama + "\n" +
               "Bahan      : " + bahan + "\n" +
               "Harga      : Rp " + String.format("%,d", harga) + "\n" +
               dimainkan();
    }
}
```

### 4.2 Subclass `Gitar.java`, `Piano.java`, dan `Drum.java`

Mewarisi `AlatMusik` menggunakan `extends`, memanggil `super(...)`, dan melakukan **Method Overriding** pada `dimainkan()`:

```Java
package Pertemuan_10.Quiz;

// 1. Subclass Gitar
public class Gitar extends AlatMusik {
    private int jumlahSenar;

    public Gitar(String nama, String bahan, int harga, int jumlahSenar) {
        super(nama, bahan, harga);
        this.jumlahSenar = jumlahSenar;
    }

    public int getJumlahSenar() { return jumlahSenar; }
    public void setJumlahSenar(int jumlahSenar) { this.jumlahSenar = jumlahSenar; }

    @Override
    public String dimainkan() {
        return super.cekSuara("Jrengg... jrengg...") +
               "Cara Main  : Dipetik pada " + jumlahSenar + " senar (bahan " + super.getBahan() + ")";
    }
}

// 2. Subclass Piano
class Piano extends AlatMusik {
    private int jumlahTuts;

    public Piano(String nama, String bahan, int harga, int jumlahTuts) {
        super(nama, bahan, harga);
        this.jumlahTuts = jumlahTuts;
    }

    public int getJumlahTuts() { return jumlahTuts; }
    public void setJumlahTuts(int jumlahTuts) { this.jumlahTuts = jumlahTuts; }

    @Override
    public String dimainkan() {
        return super.cekSuara("Ting... tung... tang...") +
               "Cara Main  : Ditekan pada " + jumlahTuts + " tuts";
    }
}

// 3. Subclass Drum
class Drum extends AlatMusik {
    private String jenisStik;

    public Drum(String nama, String bahan, int harga, String jenisStik) {
        super(nama, bahan, harga);
        this.jenisStik = jenisStik;
    }

    public String getJenisStik() { return jenisStik; }
    public void setJenisStik(String jenisStik) { this.jenisStik = jenisStik; }

    @Override
    public String dimainkan() {
        return super.cekSuara("Dug... tak... cess...") +
               "Cara Main  : Dipukul menggunakan " + jenisStik;
    }
}
```

### 4.3 Main Program `Main.java`

Menggunakan satu referensi `AlatMusik alat` untuk menampung objek turunan sesuai pilihan *input* pengguna secara dinamis :

```Java
package Pertemuan_10.Quiz;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String hasilKatalog = "";

        System.out.println("=========================================");
        System.out.println("      INPUT DATA KATALOG ALAT MUSIK      ");
        System.out.println("=========================================");
        System.out.print("Mau input berapa alat musik? ");
        int jumlah = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= jumlah; i++) {
            System.out.println("\n--- Data Alat Musik ke-" + i + " ---");
            System.out.println("Pilih Jenis: 1. Gitar | 2. Piano | 3. Drum");
            System.out.print("Pilihan (1-3)    : ");
            int pilihan = input.nextInt();
            input.nextLine();

            System.out.print("Nama Alat Musik  : ");
            String nama = input.nextLine();
            System.out.print("Bahan            : ");
            String bahan = input.nextLine();
            System.out.print("Harga (Rp)       : ");
            int harga = input.nextInt();

            AlatMusik alat = null;

            if (pilihan == 1) {
                System.out.print("Jumlah Senar     : ");
                int senar = input.nextInt();
                input.nextLine();
                alat = new Gitar(nama, bahan, harga, senar);
            } else if (pilihan == 2) {
                System.out.print("Jumlah Tuts      : ");
                int tuts = input.nextInt();
                input.nextLine();
                alat = new Piano(nama, bahan, harga, tuts);
            } else if (pilihan == 3) {
                input.nextLine();
                System.out.print("Jenis Stik       : ");
                String stik = input.nextLine();
                alat = new Drum(nama, bahan, harga, stik);
            } else {
                System.out.println("Pilihan tidak valid!");
                input.nextLine();
                continue;
            }

            hasilKatalog += alat.getInfoLengkap() + "\n";
            hasilKatalog += "-----------------------------------------\n";
        }

        System.out.println("\n=========================================");
        System.out.println("        DAFTAR KATALOG ALAT MUSIK        ");
        System.out.println("=========================================");
        System.out.print(hasilKatalog);
        System.out.println("=========================================");

        input.close();
    }
}
```

## 📝 Quiz Pertemuan 10

### Quiz — Konsep Polymorphism dalam Studi Kasus Katalog Alat Musik

Membangun program interaktif berbasis konsol menggunakan `Scanner` untuk mengelola daftar katalog alat musik (`Gitar`, `Piano`, dan `Drum`) dengan memadukan konsep  **Encapsulation** ,  **Inheritance** , dan  **Polymorphism (Method Overriding)**.

## 🗂️ Struktur File

```Java
Pertemuan_10/
 ├── Laporan/
 ├── Quiz/
 │    ├── AlatMusik.java
 │    ├── Gitar.java
 │    ├── Piano.java
 │    ├── Drum.java
 │    └── Main.java
 |── README.md
 |__ Week 10 - Polymorphism.pptx.pdf
```

## 📚 Kesimpulan

Pada pertemuan kesepuluh telah diimplementasikan konsep **Polymorphism** di Java melalui studi kasus  **Katalog Alat Musik** , di mana satu variabel referensi kelas induk (`AlatMusik`) mampu menampung berbagai objek turunan (`Gitar`, `Piano`, `Drum`) dan mengeksekusi perilaku spesifik masing-masing melalui *Method Overriding* (`@Override`) pada *method* `dimainkan()` secara dinamis.
