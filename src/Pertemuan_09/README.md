# Pertemuan 09 — Polymorphism (Overloading & Overriding)

<p>
  <img src="https://img.shields.io/badge/Topic-Polymorphism-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Case_Study-Pilates_Studio_System-E07A5F?style=flat-square" alt="Case Study" />
  <img src="https://img.shields.io/badge/Java-25_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan kesembilan membahas konsep **Polymorphism (Polimorfisme)** pada mata kuliah **Pemrograman Berorientasi Objek**.

Pada pertemuan ini dipelajari bagaimana satu nama *method* atau referensi kelas induk dapat memiliki berbagai bentuk perilaku yang berbeda, pembagian antara **Compile-Time Polymorphism (Method Overloading)** dan **Runtime Polymorphism (Method Overriding)**, penggunaan anotasi `@Override`, mekanisme *Dynamic Method Dispatch*, serta penerapannya pada studi kasus **Sistem Reservasi Studio Pilates**.

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep **Polymorphism** sebagai salah satu pilar utama Pemrograman Berorientasi Objek.
2. Membedakan cara kerja **Method Overloading** (*Static/Compile-Time*) dan **Method Overriding** (*Dynamic/Runtime*).
3. Mengimplementasikan *Method Overloading* dengan variasi jumlah maupun tipe parameter.
4. Mengimplementasikan *Method Overriding* menggunakan anotasi `@Override` serta *Dynamic Method Dispatch* pada hierarki kelas.

## 1. Apa itu Polymorphism (Polimorfisme)?

**Polymorphism** berasal dari bahasa Yunani (*poly* = banyak, *morph* = bentuk) yang berarti kemampuan suatu objek atau *method* untuk memiliki banyak bentuk dan perilaku berbeda meskipun diakses melalui satu antarmuka atau nama *method* yang sama.

Dalam bahasa Java, polimorfisme terbagi menjadi dua jenis utama :

```Java
                   POLYMORPHISM
                        │
        ┌───────────────┴───────────────┐
        ▼                               ▼
 Compile-Time (Static)          Runtime (Dynamic)
  Method Overloading            Method Overriding
 (Parameter Berbeda)           (Subclass @Override)
```

## 2. Method Overloading vs. Method Overriding

Method Overloading (Compile-Time Polymorphism) :
 Membuat beberapa method dengan nama yang sama di dalam satu class yang sama, tetapi memiliki parameter yang berbeda (baik dari segi jumlah parameter, tipe data, maupun urutan parameternya).

Method Overriding (Runtime Polymorphism) :
Mendefinisikan ulang method milik kelas induk (Superclass) di dalam kelas turunan (Subclass) dengan nama, parameter, dan tipe kembalian (return type) yang persis sama, namun dengan isi/perilaku yang disesuaikan untuk kebutuhan subclass tersebut.

Dynamic Method Dispatch :
Mekanisme Java di mana pemanggilan method yang di-override ditentukan secara dinamis saat program berjalan (runtime) berdasarkan tipe objek aslinya di Heap, meskipun menggunakan variabel referensi bertipe Superclass.

## 3. Contoh Program Java (Polymorphism — Studio Pilates)

   Berikut adalah penerapan Method Overloading (untuk variasi cara booking kelas) dan Method Overriding (untuk perhitungan biaya berdasarkan tipe keanggotaan):

### 3.1 Class PilatesBooking.java `(Method Overloading)`

```Java
package Pertemuan_09;

public class PilatesBooking {
    // Overloading 1: Booking standar (1 sesi tanpa alat tambahan)
    public void bookClass(String memberName, String className) {
        System.out.println("[Booking Reguler] " + memberName + " memesan kelas " + className + " (1 sesi).");
    }

    // Overloading 2: Booking beberapa sesi sekaligus
    public void bookClass(String memberName, String className, int totalSessions) {
        System.out.println("[Booking Paket]   " + memberName + " memesan kelas " + className + " (" + totalSessions + " sesi).");
    }

    // Overloading 3: Booking dengan tambahan private coach
    public void bookClass(String memberName, String className, String coachName) {
        System.out.println("[Booking Private] " + memberName + " memesan kelas " + className + " bersama " + coachName + ".");
    }
}
```

### 3.2 Superclass & Subclass `MembershipFee.java` (Method Overriding)

```Java
package Pertemuan_09;

class Membership {
    protected String name;

    public Membership(String name) {
        this.name = name;
    }

    public double calculateSessionFee() {
        return 250000; // Tarif dasar per sesi
    }
}

class RegularMembership extends Membership {
    public RegularMembership(String name) {
        super(name);
    }

    @Override
    public double calculateSessionFee() {
        return 250000; // Tarif penuh
    }
}

class VIPMembership extends Membership {
    public VIPMembership(String name) {
        super(name);
    }

    @Override
    public double calculateSessionFee() {
        return 250000 * 0.8; // Diskon khusus VIP 20%
    }
}
```

### 3.3 Main Program `Main.java`

```Java
package Pertemuan_09;

public class Main {
    public static void main(String[] args) {
        // 1. Demonstrasi Method Overloading
        System.out.println("=== DEMONSTRASI METHOD OVERLOADING ===");
        PilatesBooking booking = new PilatesBooking();
        booking.bookClass("Laura Putri", "Mat Pilates");
        booking.bookClass("Misel Oktaviani", "Reformer Pilates", 4);
        booking.bookClass("Misel Oktaviani", "Cadillac Pilates", "Coach Nadya");

        // 2. Demonstrasi Method Overriding & Dynamic Method Dispatch
        System.out.println("\n=== DEMONSTRASI METHOD OVERRIDING ===");
        Membership m1 = new RegularMembership("Laura Putri");
        Membership m2 = new VIPMembership("Misel Oktaviani");

        System.out.println("Tarif Sesi " + m1.name + " (Regular) : Rp" + (int) m1.calculateSessionFee());
        System.out.println("Tarif Sesi " + m2.name + " (VIP)     : Rp" + (int) m2.calculateSessionFee());
    }
}
```

**Output** :

```Java
=== DEMONSTRASI METHOD OVERLOADING ===
[Booking Reguler] Laura Putri memesan kelas Mat Pilates (1 sesi).
[Booking Paket]   Misel Oktaviani memesan kelas Reformer Pilates (4 sesi).
[Booking Private] Misel Oktaviani memesan kelas Cadillac Pilates bersama Coach Nadya.

=== DEMONSTRASI METHOD OVERRIDING ===
Tarif Sesi Laura Putri (Regular) : Rp250000
Tarif Sesi Misel Oktaviani (VIP)     : Rp200000
```

## 📝 Task & Quiz Pertemuan 09

1. Implementasi Overloading & Overriding pada Studi Kasus
   Menerapkan fleksibilitas pemanggilan method melalui Method Overloading serta penyesuaian perilaku kelas turunan menggunakan Method Overriding (@Override) pada hierarki kelas di Java.

## 🗂️ Struktur File

```Java
Pertemuan_09/
 |__ Laporan
 ├── Project
 ├── Versi_Keseluruhan_Project
 |__ README.md
 └── Week 8-9 - Inheritance (Basic & Case Study)
```

## 📚 Kesimpulan

Pada pertemuan kesembilan telah dipelajari konsep **Polymorphism (Polimorfisme)** dalam Pemrograman Berorientasi Objek, yaitu **Method Overloading** yang memungkinkan satu nama *method* menerima beragam variasi parameter pada saat kompilasi, serta **Method Overriding** yang memungkinkan kelas turunan menyesuaikan implementasi *method* dari kelas induk secara dinamis saat program dijalankan.
