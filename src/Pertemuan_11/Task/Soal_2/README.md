## Soal 2 — Identifikasi Jenis Exception

### Pertanyaan

Sebutkan **nama class Exception** di Java yang akan muncul pada masing-masing potongan kode berikut:

1. `int hasil = 15 / 0;`
2. `String nama = null; System.out.println(nama.length());`
3. `int nilai = Integer.parseInt("sepuluh");`
4. `int[] data = {1, 2}; System.out.println(data[5]);`

### Jawaban


| No. | Potongan Kode                                            | Nama Class Exception             | Penyebab                                                                           |
| ----- | ---------------------------------------------------------- | ---------------------------------- | ------------------------------------------------------------------------------------ |
| 1   | `int hasil = 15 / 0;`                                    | `ArithmeticException`            | Pembagian bilangan bulat dengan nol (`0`).                                         |
| 2   | `String nama = null; System.out.println(nama.length());` | `NullPointerException`           | Memanggil method pada variabel objek yang bernilai`null`.                          |
| 3   | `int nilai = Integer.parseInt("sepuluh");`               | `NumberFormatException`          | Gagal mengonversi teks`"sepuluh"`menjadi tipe bilangan bulat (`int`).              |
| 4   | `int[] data = {1, 2}; System.out.println(data[5]);`      | `ArrayIndexOutOfBoundsException` | Mengakses indeks ke-5 pada array yang panjangnya hanya 2 elemen (indeks`0`dan`1`). |
