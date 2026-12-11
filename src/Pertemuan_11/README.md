# Pertemuan 11 — Exception Handling

<p>
  <img src="https://img.shields.io/badge/Topic-Exception_Handling-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Case_Study-Pilates_Studio_System-E07A5F?style=flat-square" alt="Case Study" />
  <img src="https://img.shields.io/badge/Java-25_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan kesebelas membahas konsep **Exception Handling (Penanganan Eksepsi)** dalam mata kuliah **Pemrograman Berorientasi Objek (CSF308)**.

Pada pertemuan ini dipelajari bagaimana Java menangani kesalahan yang terjadi saat program dieksekusi (*runtime*) agar aplikasi tidak langsung berhenti secara paksa (*crash*), hierarki kelas `Throwable` (`Error` vs `Exception`), jenis-jenis eksepsi umum di Java, mekanisme blok `try`, `catch`, *multi-catch*, `finally`, serta pelontaran eksepsi secara eksplisit menggunakan *keyword* `throw` dan `throws`.

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep dan hierarki **Exception Handling** di Java.
2. Mengidentifikasi berbagai jenis eksepsi umum (*RuntimeException* maupun *Checked Exception*).
3. Menerapkan blok `try...catch`, *multi-catch*, `finally`, serta *keyword* `throw` dan `throws` untuk validasi *input* dan penanganan galat.
4. Mengimplementasikan **Exception Handling** ke dalam proyek studi kasus pemrograman Java.

## 1. Apa itu Exception Handling?

**Exception** adalah objek yang diciptakan oleh Java ketika terjadi kondisi kesalahan (*error*) pada saat program berjalan (*runtime*), yang secara *default* akan menghentikan eksekusi program dan menampilkan pesan galat.

**Exception Handling** merupakan mekanisme untuk menangkap dan menangani kesalahan tersebut secara terkendali sehingga program tetap berjalan stabil dan dapat memberikan umpan balik yang jelas kepada pengguna.

```Java
                 +--------------------+
                 |   java.lang.Object |
                 +---------+----------+
                           │
                 +---------▼----------+
                 |     Throwable      |
                 +---------+----------+
                           │
            ┌──────────────┴──────────────┐
            ▼                             ▼
   +-----------------+           +-----------------+
   |      Error      |           |    Exception    |
   | (Sistem/Memori) |           | (Dapat Ditangani)
   +-----------------+           +--------+--------+
                                          │
                                 +--------▼--------+
                                 | RuntimeException|
                                 +-----------------+
```


## 2. Jenis-Jenis Exception Umum pada Java

 Beberapa kelas Exception yang sering dijumpai saat pengembangan program Java meliputi :


| **Nama Exception**                         | **Keterangan Penyebab**                                                                                                                    |
| -------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| **`NullPointerException`**                 | Mengakses atribut atau*method*dari variabel referensi objek yang bernilai`null`.                                                           |
| **`ArrayIndexOutOfBoundsException`**       | Mengakses indeks*array*di luar batas ukuran yang tersedia (misal indeks negatif atau**$\ge$**panjang *array* ).                            |
| **`InputMismatchException`**               | Tipe data*input*yang dimasukkan pengguna melalui`Scanner`tidak sesuai dengan tipe yang diminta (misal memasukkan huruf saat diminta`int`). |
| **`NumberFormatException`**                | Kegagalan konversi tipe`String`menjadi tipe numerik (`Integer.parseInt()`).                                                                |
| **`ArithmeticException`**                  | Kesalahan operasi aritmatika, seperti pembagian bilangan bulat dengan angka nol (`10 / 0`).                                                |
| **`IllegalArgumentException`**             | Argumen yang dikirimkan ke suatu*method*tidak memenuhi syarat atau nilai yang diharapkan.                                                  |
| **`IllegalStateException`**                | Pemanggilan operasi pada kondisi objek yang tidak valid (misal membaca dari objek`Scanner`yang sudah ditutup).                             |
| **`IOException`&`ClassNotFoundException`** | Kesalahan pada operasi pembacaan/penulisan berkas ( *file* ) atau kelas yang dipanggil tidak ditemukan.                                    |

## 3. Mekanisme Penanganan Exception (try, catch, finally, throw)

 try { ... } : Blok kode yang berpotensi memunculkan eksepsi saat dijalankan.

catch (JenisException e) { ... } : Blok penangkap dan penangan kesalahan apabila eksepsi di dalam blok try benar-benar terjadi. Dapat disusun secara bertingkat (Multi-catch) untuk menangani beberapa jenis eksepsi berbeda.

finally { ... } : Blok opsional yang selalu dieksekusi baik terjadi eksepsi maupun tidak (umumnya digunakan untuk menutup resource seperti Scanner atau koneksi berkas).

throw & throws : throw new Exception("pesan") digunakan untuk melontarkan eksepsi secara manual ketika validasi logika gagal, sedangkan throws dideklarasikan pada tanda tangan method (method signature) untuk meneruskan tanggung jawab penanganan eksepsi ke pemanggilnya.

## 4. Contoh Program Java

### 4.1 Validasi Input dengan Multi-Catch & finally

 Contoh penanganan kesalahan indeks array dan kesalahan tipe input menggunakan perulangan while (true) :

```java
package Pertemuan_11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionArrayDemo {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);
        int[] data = {2, 4, 1, 5, 6};

        while (true) {
            try {
                System.out.print("Masukkan satu index array (0-4) : ");
                int index = kbd.nextInt();
                System.out.println("Data pada index " + index + " = " + data[index]);
                break; // Keluar dari loop jika input valid
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Index di luar batas array!");
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat!");
                kbd.nextLine(); // Membersihkan buffer Scanner
            } finally {
                System.out.println("--- Pengecekan input selesai ---\n");
            }
        }
        kbd.close();
    }
}
```

### 4.2 Implementasi Studi Kasus — Validasi Reservasi Studio Pilates (`throw` & `throws`)

Penerapan *Exception Handling* pada **Sistem Reservasi Studio Pilates** untuk mencegah pemesanan kelas dengan jumlah sesi nol/negatif atau salah format  *input* :

```java
package Pertemuan_11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PilatesBookingValidation {
    public static void validateBooking(String memberName, int sessions) throws Exception {
        if (sessions <= 0) {
            throw new Exception("Jumlah sesi reservasi minimal harus 1 sesi!");
        }
        System.out.println("Reservasi berhasil: " + memberName + " memesan " + sessions + " sesi Pilates.");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Nama Member        : ");
                String name = input.nextLine();

                System.out.print("Jumlah Sesi (angka): ");
                int sessions = input.nextInt();

                validateBooking(name, sessions);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harap masukkan angka untuk jumlah sesi.\n");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Gagal Reservasi: " + e.getMessage() + "\n");
                input.nextLine();
            }
        }
        input.close();
    }
}
```

**Output** :

```java
Nama Member        : Misel Oktaviani
Jumlah Sesi (angka): -2
Gagal Reservasi: Jumlah sesi reservasi minimal harus 1 sesi!

Nama Member        : Misel Oktaviani
Jumlah Sesi (angka): dua
Input tidak valid! Harap masukkan angka untuk jumlah sesi.

Nama Member        : Misel Oktaviani
Jumlah Sesi (angka): 4
Reservasi berhasil: Misel Oktaviani memesan 4 sesi Pilates.
```

## 📝 Task Pertemuan 11

### Demo Program — Implementasi Exception Handling pada Proyek Studi Kasus

Menerapkan penanganan eksepsi (`try...catch`,  *multi-catch* , `finally`, dan `throw`) pada proyek studi kasus **Sistem Reservasi Studio Pilates** agar program tahan terhadap kesalahan *input* pengguna (*invalid input* maupun nilai di luar batas aturan bisnis).

## 🗂️ Struktur File

```java
Pertemuan_11/
 ├── Laporan
 ├── Project
 ├── Task
 ├── Versi_Keseluruhan_Project
 ├── Week 11 - Exception Handling.pptx
 └── README.md
```

## 📚 Kesimpulan

Pada pertemuan kesebelas telah dipelajari mekanisme **Exception Handling** di Java untuk mengantisipasi dan menangani galat saat *runtime* menggunakan blok `try...catch`,  *multi-catch* , `finally`, serta pelontaran eksepsi kustom melalui `throw` dan `throws`, sehingga program menjadi lebih andal ( *robust* ) dan ramah terhadap kesalahan input pengguna.
