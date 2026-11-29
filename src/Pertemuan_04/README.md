# Pertemuan 04 — Function and Parameter

## 📖 Deskripsi

Pertemuan keempat membahas konsep modularisasi kode menggunakan **Function (Method)** dan **Parameter** dalam bahasa pemrograman **Java** pada mata kuliah **Pemrograman Berorientasi Objek (CSF308)**.

Pada pertemuan ini dipelajari cara memecah program yang besar menjadi sub-program (method) yang lebih terstruktur dan dapat digunakan kembali (*reusable*), perbedaan antara method bertipe `void` dan method yang mengembalikan nilai (*return value*), mekanisme pengiriman argumen melalui parameter, serta penerapannya pada studi kasus **Sistem Reservasi Studio Pilates (Tahap 1)**.

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep fungsi (*method*) dan manfaat modularisasi dalam pemrograman Java.
2. Membedakan antara method tanpa nilai kembalian (`void`) dan method dengan nilai kembalian (`return`).
3. Mendefinisikan serta memanggil method dengan maupun tanpa parameter (*pass-by-value*).
4. Menerapkan struktur method dan parameter ke dalam studi kasus **Sistem Reservasi Studio Pilates**.

## 1. Apa itu Function (Method) dalam Java?

Dalam pemrograman berorientasi objek (khususnya Java), fungsi dikenal dengan istilah **Method**. **Method** adalah blok kode terpisah di dalam sebuah kelas yang dirancang untuk menjalankan satu tugas spesifik dan hanya dieksekusi ketika dipanggil.

### 2. Manfaat Penggunaan Method:

* **Reusability (Dapat Digunakan Kembali) :** Kode yang sama tidak perlu ditulis berulang kali, cukup dipanggil melalui nama method-nya.
* **Modularity (Modular) :** Memecah program kompleks menjadi bagian-bagian kecil yang lebih mudah dikelola.
* **Readability & Maintenance :** Kode menjadi jauh lebih rapi, mudah dibaca, dan mudah diperbaiki jika terjadi *bug*.

## 3. Struktur dan Jenis Method dalam Java

### Sintaks Dasar Method :

```java
modifier tipeKembalian namaMethod(tipeParameter1 namaParameter1, tipeParameter2 namaParameter2) {
    // Badan method (blok kode yang dijalankan)
    return nilaiKembalian; // Wajib ada jika tipeKembalian bukan void
}
```

### 3.1 Method Tanpa Nilai Kembalian (`void`)

Method yang hanya menjalankan sekumpulan perintah (seperti menampilkan informasi ke layar) tanpa mengembalikan data apa pun ke pemanggilnya.

```Java
public static void tampilkanHeader() {
    System.out.println("=== STUDIO PILATES RESERVATION SYSTEM ===");
}
```

### 3.2 Method Dengan Nilai Kembalian ( *Return Value* )

Method yang memproses data dan mengembalikan hasil akhir bertipe tertentu (`int`,`double`,`String`,`boolean`, dll.) menggunakan kata kunci `return`.

```Java
public static double hitungTotalBiaya(int jumlahSesi, double hargaPerSesi) {
    return jumlahSesi * hargaPerSesi;
}
```

## 4. Parameter dan Argumen (Pass-by-Value)

* Parameter : Variabel yang didefinisikan di dalam tanda kurung () pada deklarasi method sebagai penampung data masukan.
* Argumen : Nilai aktual yang dikirimkan saat method tersebut dipanggil.
* Pass-by-Value : Mekanisme pengiriman data pada Java di mana salinan nilai argumen dikirim ke parameter method, sehingga perubahan nilai parameter bertipe primitif di dalam method tidak mengubah nilai variabel aslinya di luar method.

## 5. Method Overloading (Pengenalan Singkat)

Java mengizinkan pembuatan beberapa method dengan nama yang sama di dalam satu kelas, selama memiliki jumlah atau tipe parameter yang berbeda.

## 6. Contoh Program Sederhana Java

Contoh penerapan method void, method dengan return value, dan parameter pada studi kasus reservasi studio pilates :

```Java
package Pertemuan_04;

public class PilatesReservationPhase1 {

    // Method void tanpa parameter
    public static void tampilkanBanner() {
        System.out.println("=========================================");
        System.out.println("   PILATES STUDIO RESERVATION SYSTEM     ");
        System.out.println("=========================================");
    }

    // Method dengan parameter dan nilai kembalian (return)
    public static double hitungBiayaReservasi(String jenisKelas, int jumlahSesi) {
        double hargaPerSesi = 0;

        if (jenisKelas.equalsIgnoreCase("Reformer")) {
            hargaPerSesi = 250000;
        } else if (jenisKelas.equalsIgnoreCase("Mat")) {
            hargaPerSesi = 150000;
        }

        return hargaPerSesi * jumlahSesi;
    }

    // Method void dengan parameter
    public static void cetakRingkasan(String namaMember, String jenisKelas, int sesi, double total) {
        System.out.println("Nama Member : " + namaMember);
        System.out.println("Jenis Kelas : " + jenisKelas);
        System.out.println("Jumlah Sesi : " + sesi);
        System.out.println("Total Biaya : Rp " + total);
    }

    public static void main(String[] args) {
        tampilkanBanner();

        String member = "Misel Oktaviani";
        String kelas = "Reformer";
        int sesi = 4;

        double totalBayar = hitungBiayaReservasi(kelas, sesi);
        cetakRingkasan(member, kelas, sesi, totalBayar);
    }
}
```

**Output**

```Java
=========================================
   PILATES STUDIO RESERVATION SYSTEM   
=========================================
Nama Member : Misel Oktaviani
Jenis Kelas : Reformer
Jumlah Sesi : 4
Total Biaya : Rp 1000000.0
```

## 📝 Task & Quiz Pertemuan 04

### 1. Task — Implementasi Method & Parameter

Membuat program Java modular yang memisahkan logika input, perhitungan, dan tampilan output ke dalam beberapa method (`void` dan  *return value* ).

### 2. Quiz — Sistem Reservasi Studio Pilates (Tahap 1)

Membangun fondasi awal **Sistem Reservasi Studio Pilates** menggunakan fungsi dan parameter untuk memproses pemilihan kelas pilates, perhitungan biaya sesi, serta pencetakan ringkasan reservasi.

## 🗂️ Struktur File

```Java
Pertemuan_04/
 ├── Laporan/
 ├── Quiz/
 ├── Task/
 ├── README.md
 └── Week 4 - Function and Parameter.pptx
```

## 📚 Kesimpulan

Pada pertemuan keempat telah dipelajari cara menyusun kode program Java yang modular menggunakan **Function (Method)** dan  **Parameter** , mulai dari membedakan method `void` dan method dengan `return value`, mengirimkan argumen ke dalam parameter, hingga menerapkannya pada tahap pertama studi kasus  **Sistem Reservasi Studio Pilates** .
