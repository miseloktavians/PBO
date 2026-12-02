# Pertemuan 02 — Data Type, Variable, Expression, and Assignment

<p>
  <img src="https://img.shields.io/badge/Topic-Data_Types_%26_Variables-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Focus-Operators_%26_Casting-E07A5F?style=flat-square" alt="Focus" />
  <img src="https://img.shields.io/badge/Java-25_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan kedua membahas elemen-elemen dasar pembentuk kode program dalam bahasa **Java** pada mata kuliah **Pemrograman Berorientasi Objek (CSF308)**, yaitu **tipe data (*data type*)**, **variabel (*variable*)**, **ekspresi (*expression*)**, dan **penugasan (*assignment*)**.

Pada pertemuan ini dipelajari jenis-jenis tipe data primitif dan non-primitif dalam Java, aturan penamaan variabel (*identifier*), penggunaan operator aritmatika, relasional, dan logika, serta cara mengambil input dari pengguna menggunakan `Scanner`.

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami dan memilih tipe data yang tepat sesuai kebutuhan program Java.
2. Mendeklarasikan serta menginisialisasi variabel dan konstanta sesuai aturan penamaan Java.
3. Menyusun ekspresi menggunakan operator aritmatika, penugasan, perbandingan, dan logika.
4. Membuat program Java interaktif dengan menerima input dari pengguna.

## 1. Tipe Data (*Data Type*) dalam Java

**Tipe data** menentukan jenis nilai yang dapat disimpan oleh suatu variabel beserta ukuran memori dan operasi yang dapat dilakukan padanya. Dalam Java, tipe data dibagi menjadi dua kelompok utama:

### 1.1 Tipe Data Primitif (*Primitive Data Types*)

Tipe data dasar yang menyimpan nilai secara langsung di memori:

* **`byte`:** Bilangan bulat berukuran 8-bit (rentang `-128` hingga `127`).
* **`short`:** Bilangan bulat berukuran 16-bit (rentang `-32.768` hingga `32.767`).
* **`int`:** Bilangan bulat standar berukuran 32-bit (paling umum digunakan untuk angka bulat).
* **`long`:** Bilangan bulat berukuran 64-bit untuk angka yang sangat besar (diakhiri huruf `L`, contoh: `1000000L`).
* **`float`:** Bilangan desimal/pecahan presisi tunggal berukuran 32-bit (diakhiri huruf `f`, contoh: `3.14f`).
* **`double`:** Bilangan desimal/pecahan presisi ganda berukuran 64-bit (paling umum untuk angka berkoma, contoh: `3.14159`).
* **`char`:** Menyimpan satu karakter tunggal Unicode yang diapit tanda petik tunggal (contoh: `'A'`).
* **`boolean`:** Menyimpan nilai kebenaran logika yang hanya terdiri dari `true` atau `false`.

### 1.2 Tipe Data Non-Primitif (*Reference Data Types*)

Tipe data yang merujuk pada suatu objek di memori:

* **`String`:** Menyimpan kumpulan karakter atau teks yang diapit tanda petik ganda (contoh: `"Pemrograman Berorientasi Objek"`).
* **Array, Class, & Interface :** Struktur data bentukan yang menyimpan sekumpulan nilai atau memodelkan objek.

## 2. Variabel (*Variable*) dan Konstanta

### 2.1 Variabel

**Variabel** adalah tempat penyimpanan data di memori yang nilainya dapat berubah selama program berjalan. Setiap variabel di Java harus memiliki tipe data dan nama (*identifier*).

**Sintaks Deklarasi & Inisialisasi :**

```java
tipeData namaVariabel = nilaiAwal;
```

**Contoh :**

```Java
String nama = "Misel Oktaviani";
int semester = 3;
double ipk = 3.95;
boolean aktif = true;
```

### 2.2 Aturan Penamaan Variabel ( *Identifier Rules* )

* Diawali dengan huruf, tanda garis bawah (`_`), atau tanda dolar (`$`), tidak boleh diawali angka.
* Tidak boleh mengandung spasi (gunakan format  *camelCase* , contoh:`nilaiAkhir`).
* Bersifat *case-sensitive* (`jumlahData` berbeda dengan `jumlahdata`).
* Tidak boleh menggunakan kata kunci bawaan Java ( *reserved keywords* ) seperti `class`,`int`,`public`, atau `void`.

### 2.3 Konstanta (`final`)

**Konstanta** adalah variabel yang nilainya bersifat tetap dan tidak dapat diubah setelah pertama kali diisi, ditandai dengan kata kunci `final` (umumnya ditulis dengan huruf kapital) :

```Java
final double PHI = 3.14;
```

## 3. Ekspresi (Expression) dan Penugasan (Assignment)

* Assignment (=): Proses memberikan atau menyimpan suatu nilai ke dalam variabel menggunakan operator sama dengan (=).
* Expression: Kombinasi antara variabel, nilai konstan, dan operator yang menghasilkan suatu nilai baru.

## 4. Jenis-Jenis Operator dalam Java

Operator Aritmatika : Melakukan operasi matematika dasar :

* +(Penjumlahan)
* -(Pengurangan)
* x (Perkalian)
* / (Pembagian)
* % (Modulus / sisa hasil bagi)
* Operator Penugasan (Assignment): Memberikan sekaligus memperbarui nilai variabel

  (=, +=, -=, *=, /=, %=).
* Operator Perbandingan (Relational): Membandingkan dua nilai dan menghasilkan nilai boolean (==, !=, >, <, >=, <=).
* Operator Logika: Menggabungkan beberapa kondisi logika (&& untuk AND, || untuk OR, dan ! untuk NOT).

## 5. Contoh Program Sederhana Java

   Contoh penerapan tipe data, variabel, ekspresi aritmatika, dan penugasan dalam Java :

```Java
package Pertemuan_02;

public class DataTypeExample {

    public static void main(String[] args) {
        String namaMahasiswa = "Misel Oktaviani Putri";
        int nilaiTugas = 85;
        int nilaiUjian = 90;

        // Ekspresi perhitungan rata-rata
        double rataRata = (nilaiTugas + nilaiUjian) / 2.0;
        boolean lulus = rataRata >= 75;

        System.out.println("Nama      : " + namaMahasiswa);
        System.out.println("Rata-rata : " + rataRata);
        System.out.println("Lulus     : " + lulus);
    }
}
```

**Output**

```Java
Nama      : Misel Oktaviani Putri
Rata-rata : 87.5
Lulus     : true
```

## 📝 Task & Quiz Pertemuan 02

### 1. Task — Implementasi Tipe Data & Operator

Membuat program Java yang menerapkan berbagai tipe data primitif (`int`,`double`,`char`,`boolean`), tipe data `String`, serta operasi aritmatika dan penugasan.

### 2. Quiz — Program Perhitungan & Input Pengguna

Mengimplementasikan ekspresi matematika dan pembacaan input (`Scanner`) untuk menghitung nilai berdasarkan data yang dimasukkan pengguna.

## 🗂️ Struktur File

```Java
Pertemuan_02/
 ├── Laporan/
 ├── Quiz/
 ├── Task/
 ├── README.md
 └── Week 2 - Data Type, Variable, Expression, and Assignment.pptx
```

## 📚 Kesimpulan

Pada pertemuan kedua telah dipelajari komponen dasar penyusun program Java, meliputi pemilihan tipe data primitif dan non-primitif, deklarasi variabel serta konstanta sesuai aturan penamaan, dan penyusunan ekspresi menggunakan operator aritmatika, penugasan, perbandingan, maupun logika untuk mengolah data dalam program.
