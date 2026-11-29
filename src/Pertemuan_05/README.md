# Pertemuan 05 — Function, Array & Looping

## 📖 Deskripsi

Pertemuan kelima membahas penggabungan antara **Function (Method)**, **Array**, dan **Looping** dalam bahasa pemrograman **Java** pada mata kuliah **Pemrograman Berorientasi Objek (CSF308)**.

Pada pertemuan ini dipelajari cara menyimpan sekumpulan data bertipe sama dalam struktur **Array** satu dimensi maupun multidimensi, menelusuri dan memanipulasi elemen array menggunakan perulangan (`for` dan `for-each`), mengirimkan array sebagai parameter ke dalam method, serta menerapkannya untuk mengelola daftar jadwal, menu, dan kuota kelas pada studi kasus **Sistem Reservasi Studio Pilates**.

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep struktur data **Array** (indeks, ukuran tetap, dan pengaksesan elemen) dalam Java.
2. Mendeklarasikan, menginisialisasi, serta menelusuri elemen array menggunakan perulangan `for` dan *enhanced for loop* (`for-each`).
3. Mengirimkan array sebagai parameter maupun nilai kembalian (*return value*) pada sebuah method.
4. Mengintegrasikan fungsi, array, dan perulangan ke dalam studi kasus **Sistem Reservasi Studio Pilates (Menu & Kuota)**.

## 1. Apa itu Array dalam Java?

**Array** adalah struktur data yang digunakan untuk menyimpan sekumpulan elemen dengan **tipe data yang sama** dalam satu nama variabel yang tersusun secara berurutan di memori.

### Karakteristik Utama Array:

* **Homogen:** Seluruh elemen di dalam satu array harus memiliki tipe data yang sama (misalnya semuanya `String` atau semuanya `int`).
* **Berbasis Indeks (*Zero-Based Indexing*):** Pengaksesan elemen dimulai dari indeks ke-`0` hingga indeks ke-`(length - 1)`.
* **Ukuran Tetap (*Fixed Size*):** Kapasitas atau panjang array ditentukan saat pertama kali dibuat dan diakses melalui properti `.length`.

### Deklarasi & Inisialisasi Array:

```java
// Cara 1: Deklarasi dengan menentukan kapasitas terlebih dahulu
int[] kuotaKelas = new int[3];
kuotaKelas[0] = 10;
kuotaKelas[1] = 8;
kuotaKelas[2] = 6;

// Cara 2: Deklarasi langsung dengan nilai awal
String[] daftarKelas = {"Mat Pilates", "Reformer Pilates", "Cadillac Pilates"};
```

## 2. Mengolah Array dengan Perulangan (Looping)

Untuk menampilkan, mencari, atau memperbarui seluruh isi array secara efisien, digunakan struktur perulangan:

### 2.1 Menggunakan for Loop Standar

Digunakan ketika membutuhkan nomor indeks secara eksplisit (misalnya untuk penomoran menu atau mengubah nilai elemen).

```Java
for (int i = 0; i < daftarKelas.length; i++) {
    System.out.println((i + 1) + ". " + daftarKelas[i] + " (Kuota: " + kuotaKelas[i] + ")");
}
```

### 2.2 Menggunakan *Enhanced `for` Loop* (`for-each`)

Digunakan untuk membaca seluruh elemen array secara berurutan tanpa perlu mengelola indeks secara manual.

```Java
for (String kelas : daftarKelas) {
    System.out.println("- " + kelas);
}
```

## 3. Mengintegrasikan Array ke dalam Method

Array dapat dikirimkan ke dalam method sebagai parameter untuk memproses data secara modular—misalnya untuk menampilkan daftar jadwal kelas, mengecek ketersediaan kuota, atau memperbarui sisa slot reservasi setelah member melakukan pemesanan.

```Java
public static boolean cekKetersediaan(int[] kuota, int indeksKelas) {
    return kuota[indeksKelas] > 0;
}
```

## 📝 Task & Quiz Pertemuan 05

### 1. Task — Pengolahan Data dengan Array & Method

Membuat program Java yang menyimpan sekumpulan data menggunakan array, menelusurinya dengan perulangan, serta memproses perhitungan data melalui method terpisah.

### 2. Quiz — Sistem Reservasi Studio Pilates (Menu & Kuota)

Mengembangkan **Sistem Reservasi Studio Pilates** dengan menambahkan array untuk daftar jenis kelas, harga, dan kuota peserta, disertai menu interaktif berulang untuk memproses pemesanan serta memperbarui sisa kuota secara dinamis.

## 🗂️ Struktur File

```Java
Pertemuan_05/
 ├── Laporan/
 ├── Quiz/
 ├── Task/
 └── README.md
```

## 📚 Kesimpulan

Pada pertemuan kelima telah dipelajari cara mengintegrasikan  **Function (Method)** , **Array** , dan **Looping** dalam bahasa Java untuk menyimpan, menelusuri, dan memperbarui sekumpulan data secara terstruktur, yang diterapkan langsung pada pengelolaan menu dan kuota kelas dalam studi kasus  **Sistem Reservasi Studio Pilates**.
