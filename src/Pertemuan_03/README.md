# Pertemuan 03 — Control Statement

<p>
  <img src="https://img.shields.io/badge/Topic-Control_Statements-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Focus-Branching_%26_Loops-E07A5F?style=flat-square" alt="Focus" />
  <img src="https://img.shields.io/badge/Java-25_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan ketiga membahas struktur kendali alur program (**Control Statement**) dalam bahasa pemrograman **Java** pada mata kuliah **Pemrograman Berorientasi Objek (CSF308)**.

Pada pertemuan ini dipelajari cara mengatur urutan eksekusi kode berdasarkan kondisi tertentu menggunakan percabangan (*selection/branching*), mengeksekusi blok kode secara berulang menggunakan perulangan (*looping/iteration*), serta mengendalikan jalannya perulangan menggunakan pernyataan lompatan (*jump statements*).

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep alur kendali (*control flow*) dalam pemrograman Java.
2. Menerapkan pernyataan percabangan (`if`, `if-else`, `if-else-if`, dan `switch-case`) untuk pengambilan keputusan.
3. Menerapkan struktur perulangan (`for`, `while`, dan `do-while`) untuk mengeksekusi proses berulang secara efisien.
4. Menggunakan kata kunci pengendali perulangan (`break` dan `continue`).

## 1. Apa itu Control Statement?

Secara default, program Java mengeksekusi baris kode secara berurutan dari atas ke bawah (*sequential*). **Control Statement** adalah struktur perintah yang memungkinkan programmer mengatur alur eksekusi tersebut—baik untuk memilih jalur kode berdasarkan kondisi tertentu maupun mengulang blok kode selama syarat terpenuhi.

Control statement dalam Java terbagi menjadi tiga kategori utama:

* **Selection / Branching (Percabangan)** → memilih blok kode yang akan dijalankan berdasarkan evaluasi kondisi logika (`true` atau `false`).
* **Iteration / Looping (Perulangan)** → menjalankan blok kode secara berulang hingga kondisi berhenti tercapai.
* **Jump Statements (Pernyataan Lompatan)** → memindahkan kendali eksekusi ke bagian lain program (`break`, `continue`, `return`).

## 2. Pernyataan Percabangan (*Selection Statements*)

### 2.1 Pernyataan `if`

Mengeksekusi blok kode hanya jika kondisi bernilai `true`.

```java
if (kondisi) {
    // Kode dijalankan jika kondisi true
}
```

### 2.2 Pernyataan `if-else`

Menyediakan dua jalur eksekusi: satu jika kondisi `true`, dan jalur alternatif jika kondisi `false`.

```Java
if (kondisi) {
    // Kode jika kondisi true
} else {
    // Kode jika kondisi false
}
```

### 2.3 Pernyataan `if-else-if`

Digunakan untuk mengecek beberapa kondisi secara berurutan dari atas ke bawah.

```Java
if (kondisi1) {
    // Kode jika kondisi1 true
} else if (kondisi2) {
    // Kode jika kondisi2 true
} else {
    // Kode jika semua kondisi false
}
```

### 2.4 Pernyataan `switch-case`

Digunakan untuk memilih satu dari banyak blok kode berdasarkan kecocokan nilai suatu variabel/ekspresi (umumnya bertipe `int`,`char`,`String`, atau `enum`).

```Java
switch (ekspresi) {
    case nilai1:
        // Kode untuk nilai1
        break;
    case nilai2:
        // Kode untuk nilai2
        break;
    default:
        // Kode jika tidak ada nilai yang cocok
}
```

## 3. Pernyataan Perulangan (Iteration / Looping)

### 3.1 Perulangan for

 Digunakan ketika jumlah perulangan sudah diketahui secara pasti sejak awal.

```Java
for (inisialisasi; kondisi; increment/decrement) {
    // Blok kode yang diulang
}
```

### 3.2 Perulangan `while`

Mengecek kondisi terlebih dahulu di awal; blok kode akan terus diulang selama kondisi bernilai `true` ( *pre-test loop* ).

```Java
while (kondisi) {
    // Blok kode yang diulang
}
```

### 3.3 Perulangan `do-while`

Menjalankan blok kode minimal **satu kali** terlebih dahulu, kemudian mengecek kondisi di akhir ( *post-test loop* ).

```Java
do {
    // Blok kode yang diulang
} while (kondisi);
```

## 4. Pernyataan Lompatan (Jump Statements)

 break : Menghentikan paksa seluruh proses perulangan atau keluar dari blok switch-case.

continue : Melewati sisa perintah pada iterasi saat ini dan langsung melanjutkan ke iterasi berikutnya.

## 5. Contoh Program Sederhana Java

Contoh penerapan kombinasi percabangan if-else dan perulangan for dalam Java :

```Java
package Pertemuan_03;

public class ControlStatementExample {

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " adalah bilangan Genap");
            } else {
                System.out.println(i + " adalah bilangan Ganjil");
            }
        }
    }
}
```

**Output**

```Java
1 adalah bilangan Ganjil
2 adalah bilangan Genap
3 adalah bilangan Ganjil
4 adalah bilangan Genap
5 adalah bilangan Ganjil
```

## 📝 Task & Quiz Pertemuan 03

### 1. Task — Implementasi Percabangan (`if-else` & `switch-case`)

Membuat program Java untuk menentukan kategori nilai atau menu pilihan berdasarkan kondisi input pengguna menggunakan struktur percabangan.

### 2. Quiz — Program Perulangan & Seleksi Kondisi

Mengimplementasikan perulangan (`for`,`while`,`do-while`) yang dikombinasikan dengan seleksi kondisi untuk menyelesaikan studi kasus perhitungan dan pola deret angka.

## 🗂️ Struktur File

```Java
Pertemuan_03/
 ├── Laporan/
 ├── Quiz/
 ├── Task/
 ├── README.md
 └── Week 3 - Control Statement.pptx
```

## 📚 Kesimpulan

Pada pertemuan ketiga telah dipelajari cara mengendalikan alur eksekusi program Java menggunakan  **Control Statement** , mulai dari pengambilan keputusan melalui percabangan (`if`,`if-else`,`if-else-if`,`switch-case`), pengulangan proses dengan `for`,`while`, dan `do-while`, hingga pengaturan alur iterasi menggunakan `break` dan `continue`.

```java
if (kondisi) {
    // Kode dijalankan jika kondisi true
}
```
