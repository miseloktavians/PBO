# Pertemuan 08 — Inheritance Basics

<p>
  <img src="https://img.shields.io/badge/Topic-Inheritance-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Case_Study-Pilates_Studio_System-E07A5F?style=flat-square" alt="Case Study" />
  <img src="https://img.shields.io/badge/Java-25_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan kedelapan membahas konsep **Inheritance (Pewarisan)** pada mata kuliah **Pemrograman Berorientasi Objek**.

Pada pertemuan ini dipelajari mekanisme penurunan sifat dan perilaku dari kelas induk (**Superclass**) ke kelas turunan (**Subclass**) menggunakan *keyword* `extends` dan `super`, jenis-jenis hierarki pewarisan di Java (*Single*, *Multilevel*, *Hierarchical*, serta *Hybrid* melalui `interface`), hingga penerapannya pada pengembangan studi kasus **Sistem Reservasi Studio Pilates** untuk membedakan tipe keanggotaan (`RegularMember` dan `VIPMember`).

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep **Inheritance (Pewarisan)** untuk meningkatkan *code reusability* (penggunaan ulang kode).
2. Menggunakan *keyword* `extends` untuk membentuk hubungan *is-a* antara *Superclass* dan *Subclass*.
3. Memanfaatkan *keyword* `super` untuk memanggil *constructor* maupun *method* milik kelas induk.
4. Mengimplementasikan berbagai bentuk pewarisan (*Multilevel*, *Hierarchical*, dan *Hybrid Inheritance*) di Java.

## 1. Apa itu Inheritance (Pewarisan)?

**Inheritance (Pewarisan)** adalah mekanisme dalam PBO di mana sebuah kelas baru (**Subclass / Child Class**) mewarisi atribut dan *method* dari kelas yang sudah ada sebelumnya (**Superclass / Parent Class**).

Dengan pewarisan, atribut umum cukup ditulis satu kali pada kelas induk, sedangkan kelas turunan hanya perlu menambahkan atribut atau perilaku spesifik yang membedakannya.

```Java
          +-----------------------------+
          |       class Member          |  <-- Superclass (Parent)
          |  - memberId, name           |
          +--------------+--------------+
                         │
            ┌────────────┴────────────┐
            ▼                         ▼
+-----------------------+   +-----------------------+
|  class RegularMember  |   |    class VIPMember    |  <-- Subclass (Child)
|  - sessionQuota       |   |  - privateTrainer     |
+-----------------------+   +-----------------------+
```

## 2. Jenis-Jenis Inheritance pada Java

Single Inheritance : Satu subclass mewarisi langsung dari satu superclass (Class B extends Class A).

Multilevel Inheritance : Pewarisan berantai di mana sebuah subclass menjadi superclass bagi kelas lain di bawahnya (Class C extends Class B, Class B extends Class A).

Hierarchical Inheritance : Satu superclass diwarisi oleh beberapa subclass berbeda secara bersamaan (RegularMember dan VIPMember sama-sama mewarisi Member).

Hybrid Inheritance : Kombinasi antara pewarisan kelas (extends) dan kontrak interface (implements), karena Java tidak mendukung multiple inheritance antar-kelas secara langsung.

## 3. Keyword extends dan super

 extends : Kata kunci yang digunakan pada deklarasi kelas turunan untuk menunjuk kelas induknya.

super() : Digunakan di dalam constructor kelas turunan untuk memanggil constructor milik kelas induk (wajib ditempatkan pada baris pertama constructor).

super.namaMethod() : Digunakan untuk mengakses method atau atribut milik kelas induk yang tertimpa (overridden) di kelas turunan.

## 4. Contoh Program Java (Hierarchical Inheritance — Studio Pilates)

   Berikut adalah contoh penerapan Hierarchical Inheritance dengan Member sebagai kelas induk, serta RegularMember dan VIPMember sebagai kelas turunan:

### 4.1 Superclass `Member.java`

```Java
package Pertemuan_08;

public class Member {
    protected String memberId;
    protected String name;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("ID Member : " + memberId);
        System.out.println("Nama      : " + name);
    }
}
```

### 4.2 Subclass `RegularMember.java` & `VIPMember.java`

```Java
package Pertemuan_08;

class RegularMember extends Member {
    private int sessionQuota;

    public RegularMember(String memberId, String name, int sessionQuota) {
        super(memberId, name);
        this.sessionQuota = sessionQuota;
    }

    public void displayRegular() {
        displayInfo();
        System.out.println("Tipe      : Regular Member");
        System.out.println("Kuota     : " + sessionQuota + " sesi kelompok");
    }
}

class VIPMember extends Member {
    private String personalTrainer;

    public VIPMember(String memberId, String name, String personalTrainer) {
        super(memberId, name);
        this.personalTrainer = personalTrainer;
    }

    public void displayVIP() {
        displayInfo();
        System.out.println("Tipe      : VIP Member (Unlimited)");
        System.out.println("Trainer   : " + personalTrainer);
    }
}
```

### 4.3 Main Program `Main.java`

```Java
package Pertemuan_08;

public class Main {
    public static void main(String[] args) {
        RegularMember reg = new RegularMember("PLT-101", "Laura Putri", 4);
        VIPMember vip = new VIPMember("PLT-201", "Misel Oktaviani", "Coach Nadya");

        System.out.println("=== DATA KEANGGOTAAN PILATES STUDIO ===");
        reg.displayRegular();
        System.out.println("----------------------------------------");
        vip.displayVIP();
    }
}
```

**Output** :

```Java
=== DATA KEANGGOTAAN PILATES STUDIO ===
ID Member : PLT-101
Nama      : Laura Putri
Tipe      : Regular Member
Kuota     : 4 sesi kelompok
----------------------------------------
ID Member : PLT-201
Nama      : Misel Oktaviani
Tipe      : VIP Member (Unlimited)
Trainer   : Coach Nadya
```

## 📝 Task & Quiz Pertemuan 08

1. Implementasi Hierarki Pewarisan (Multilevel, Hierarchical & Hybrid)
   Membangun struktur kelas induk dan kelas turunan di Java untuk mempraktikkan pewarisan atribut, pemanggilan super(), serta kombinasi extends dan implements menggunakan interface.

## 🗂️ Struktur File

```Java
Pertemuan_08/
 ├── Laporan
 ├── Quiz
 ├── README.md
 └── Week 8-9 - Inheritance (Basic & Case Study)
```

## 📚 Kesimpulan

Pada pertemuan kedelapan telah dipelajari konsep **Inheritance (Pewarisan)** di Java menggunakan *keyword* `extends` dan `super`, perbedaan pola pewarisan  *Multilevel* ,  *Hierarchical* , serta *Hybrid* (dengan bantuan `interface`), yang memungkinkan pengelompokan atribut umum pada *Superclass* sehingga kode program menjadi lebih terstruktur dan mudah dikembangkan.
