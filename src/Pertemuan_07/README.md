
# Pertemuan 07 — Pointer and Memory Management

<p>
  <img src="https://img.shields.io/badge/Topic-Memory_Management-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Focus-Stack_vs_Heap-E07A5F?style=flat-square" alt="Focus" />
  <img src="https://img.shields.io/badge/Java-25_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan ketujuh membahas konsep **Pointer (Object Reference) dan Manajemen Memori** pada Java dalam mata kuliah **Pemrograman Berorientasi Objek**.

Pada pertemuan ini dipelajari bagaimana Java mengelola alokasi memori saat program dijalankan (*runtime*), pembagian area memori antara **Call Stack** dan **Heap**, cara kerja variabel referensi (*object reference*), mekanisme *pass-by-value* pada tipe primitif maupun objek, serta evaluasi pemahaman **Class dan Object** melalui latihan dan kuis.

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami perbedaan mendasar antara memori **Stack** dan **Heap** dalam Java Virtual Machine (JVM).
2. Menjelaskan cara kerja *object reference* (pengganti pointer eksplisit di Java) saat instansiasi objek menggunakan *keyword* `new`.
3. Menganalisis perilaku referensi objek (*aliasing* dan `null` reference) serta mekanisme *Garbage Collection*.
4. Mengimplementasikan pembuatan *Class* dan *Object* secara mandiri dalam studi kasus kuis.

## 1. Manajemen Memori Java: Stack vs. Heap

Meskipun Java tidak memiliki manipulasi *pointer* secara manual seperti C/C++, Java tetap menggunakan **referensi memori** di balik layar yang terbagi ke dalam dua area utama:

* **Stack Memory (Call Stack) :** Menyimpan variabel lokal bertipe primitif (`int`, `double`, `boolean`), urutan pemanggilan *method*, serta alamat referensi (*reference variable*) yang menunjuk ke objek di Heap. Bersifat cepat dan otomatis dibersihkan saat *method* selesai dieksekusi (*LIFO*).
* **Heap Memory :** Area memori dinamis tempat seluruh instansiasi **Object** (yang dibuat dengan *keyword* `new`) beserta atributnya disimpan selama aplikasi berjalan.

```Java
      STACK MEMORY                         HEAP MEMORY
+-----------------------+          +-------------------------+
| int kuota = 4         |          |   Object: Member        |
| Member m1 (0x1A2B) ───┼─────────►|   - name: "Misel"       |
| Member m2 (0x1A2B) ───┼─────────►|   - sessions: 4         |
+-----------------------+          +-------------------------+
```

## 2. Object Reference, Aliasing, dan Garbage Collection

 Object Reference : Variabel yang menyimpan alamat lokasi objek di dalam Heap, bukan menyimpan isi objeknya secara langsung.

Reference Aliasing : Kondisi ketika dua atau lebih variabel referensi menunjuk ke alamat objek yang sama di Heap (Member m2 = m1;). Jika data diubah melalui m2, perubahan tersebut juga terlihat pada m1.

null Reference : Variabel referensi yang belum atau tidak lagi menunjuk ke objek mana pun di Heap. Mengakses method pada referensi null akan memicu NullPointerException.

Garbage Collection (GC) : Fitur otomatis JVM yang mendeteksi dan menghapus objek di Heap yang sudah tidak memiliki referensi aktif agar memori tidak penuh (memory leak).

## 3. Contoh Program Java (Stack, Heap & Object Reference)

   Berikut adalah simulasi bagaimana variabel primitif dan object reference berperilaku di dalam memori :

```Java
package Pertemuan_07;

class SessionTicket {
    String memberName;
    int quota;

    SessionTicket(String memberName, int quota) {
        this.memberName = memberName;
        this.quota = quota;
    }
}

public class MemoryDemo {
    public static void main(String[] args) {
        // 1. Tipe primitif (disimpan langsung di Stack)
        int a = 10;
        int b = a;
        b = 20; // Tidak mengubah nilai a

        // 2. Object Reference (objek di Heap, referensi di Stack)
        SessionTicket ticket1 = new SessionTicket("Misel Oktaviani", 5);
        SessionTicket ticket2 = ticket1; // Aliasing: menunjuk objek yang sama di Heap

        ticket2.quota = 3; // Mengubah data objek melalui ticket2

        System.out.println("=== SIMULASI MEMORI STACK & HEAP ===");
        System.out.println("Primitif a        : " + a);
        System.out.println("Primitif b        : " + b);
        System.out.println("------------------------------------");
        System.out.println("Kuota via ticket1 : " + ticket1.quota + " sesi");
        System.out.println("Kuota via ticket2 : " + ticket2.quota + " sesi");
    }
}
```

**Output :**

```Java
=== SIMULASI MEMORI STACK & HEAP ===
Primitif a        : 10
Primitif b        : 20
------------------------------------
Kuota via ticket1 : 3 sesi
Kuota via ticket2 : 3 sesi
```

## 📝 Task & Quiz Pertemuan 07

### 1. Quiz — Implementasi Class, Object & Instansiasi

   Mengerjakan studi kasus pemodelan Class, atribut, constructor, dan instansiasi beberapa Object untuk menguji pemahaman alokasi objek serta interaksi antar-objek di dalam program Java.

## 🗂️ Struktur File

```Java
Pertemuan_07/
 ├── Laporan/
 ├── Quiz/
 ├── Task/
 ├── README.md
 └── Week 7 - Memory Management.pptx
```

## 📚 Kesimpulan

Pada pertemuan ketujuh telah dipelajari cara kerja **Manajemen Memori dan Object Reference** di Java, termasuk pembagian tugas antara **Stack** untuk variabel lokal/referensi dan **Heap** untuk penyimpanan objek, dampak *reference aliasing* pada perubahan data objek, serta evaluasi implementasi *Class* dan *Object* melalui kuis.
