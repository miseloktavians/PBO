
# Pertemuan 06 — Encapsulation (Concept & Case Study)

<p>
  <img src="https://img.shields.io/badge/Topic-Encapsulation-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Case_Study-Pilates_Studio_System-E07A5F?style=flat-square" alt="Case Study" />
  <img src="https://img.shields.io/badge/Java-25_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan keenam membahas konsep **Encapsulation (Pembungkusan / Enkapsulasi)** pada mata kuliah **Pemrograman Berorientasi Objek**.

Pada pertemuan ini dipelajari mekanisme penyembunyian data (*information hiding*), penggunaan *access modifier* (`private`, `public`, `protected`, *default*), penerapan *method* **Getter (Accessor)** dan **Setter (Mutator)** beserta validasi data, serta penerapannya dalam studi kasus berkelanjutan **Sistem Reservasi Studio Pilates** (`class Member`).

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep dan manfaat **Encapsulation** dalam menjaga keamanan data pada suatu *class*.
2. Membedakan fungsi dan jangkauan *access modifier* (`private`, `public`, `protected`, dan *default*) di Java.
3. Membuat dan mengimplementasikan *method* **Getter** dan **Setter** dengan validasi logika.
4. Mengubah struktur program prosedural studi kasus **Studio Pilates** menjadi berbasis objek melalui `class Member`.

## 1. Apa itu Encapsulation (Enkapsulasi)?

**Encapsulation (Enkapsulasi)** merupakan salah satu dari empat pilar utama Pemrograman Berorientasi Objek yang membungkus **data (attribute)** dan **fungsi (method)** ke dalam satu kesatuan unit yang disebut **class**, sekaligus membatasi akses langsung dari luar kelas tersebut.

Tujuan utama dari enkapsulasi adalah **Information Hiding (Penyembunyian Informasi)** agar data penting di dalam objek tidak dapat diubah secara sembarangan atau diisi dengan nilai yang tidak valid.

```Java
+-------------------------------------------+
|               class Member                |
|  +-------------------------------------+  |
|  |  private attributes (Data Terkunci) |  |
|  +-------------------------------------+  |
|                     ▲                     |
|                     │ (Akses Terkontrol)  |
|                     ▼                     |
|  +-------------------------------------+  |
|  |   public Getter & Setter Methods    |  |
|  +-------------------------------------+  |
+-------------------------------------------+
```

## 2. Access Modifier pada Java

 Untuk mengatur hak akses atribut maupun method di dalam sebuah class, Java menyediakan empat jenis access modifier:

private : Hanya dapat diakses dari dalam class itu sendiri (paling umum digunakan untuk atribut).

default (tanpa keyword) : Hanya dapat diakses oleh class-class yang berada dalam satu package yang sama.

protected : Dapat diakses dalam satu package yang sama serta oleh subclass (kelas turunan) di package lain.

public : Dapat diakses secara bebas dari seluruh class dan package mana pun (umum digunakan untuk constructor, getter, dan setter).

## 3. Getter (Accessor) dan Setter (Mutator)

Karena atribut dideklarasikan sebagai private, kelas lain membutuhkan perantara berupa method public untuk membaca maupun mengubah nilainya:

Getter (Accessor) : Method yang berfungsi untuk mengambil atau membaca nilai dari atribut private (biasanya diawali kata get...).

Setter (Mutator) : Method yang berfungsi untuk mengubah atau menetapkan nilai baru ke atribut private sekaligus menyertakan aturan validasi (biasanya diawali kata set).

```Java
External Class ──► setRemainingSessions(4) ──► [ Validasi >= 0 ] ──► private remainingSessions
External Class ◄── getRemainingSessions()  ◄──────────────────────── private remainingSessions
```

## 4. Contoh Program Java (Encapsulation — Studio Pilates)

   Berikut adalah implementasi enkapsulasi pada class Member beserta program utamanya (Main.java):

### 4.1 Class `Member.java`

```Java
package Pertemuan_06;

public class Member {
    private String memberId;
    private String name;
    private String classType;
    private int remainingSessions;

    public Member(String memberId, String name, String classType, int remainingSessions) {
        this.memberId = memberId;
        this.name = name;
        this.classType = classType;
        setRemainingSessions(remainingSessions);
    }

    // Getter (Accessor)
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getClassType() {
        return classType;
    }

    public int getRemainingSessions() {
        return remainingSessions;
    }

    // Setter (Mutator) dengan validasi
    public void setRemainingSessions(int sessions) {
        if (sessions >= 0) {
            this.remainingSessions = sessions;
        } else {
            System.out.println("Jumlah sesi tidak boleh negatif!");
        }
    }

    public void bookSession() {
        if (remainingSessions > 0) {
            remainingSessions--;
            System.out.println("Reservasi berhasil untuk " + name + ". Sisa kuota: " + remainingSessions + " sesi.");
        } else {
            System.out.println("Reservasi gagal: Kuota sesi " + name + " sudah habis.");
        }
    }
}
```

### 4.2 Class `Main.java`

```Java
package Pertemuan_06;

public class Main {
    public static void main(String[] args) {
        Member member1 = new Member("PLT-001", "Misel Oktaviani", "Reformer Pilates", 4);

        System.out.println("=== DATA MEMBER PILATES STUDIO ===");
        System.out.println("ID Member  : " + member1.getMemberId());
        System.out.println("Nama       : " + member1.getName());
        System.out.println("Jenis Kelas: " + member1.getClassType());
        System.out.println("Sisa Kuota : " + member1.getRemainingSessions() + " sesi");
        System.out.println("----------------------------------");

        member1.bookSession();
    }
}
```

**Output** :

```Java
=== DATA MEMBER PILATES STUDIO ===
ID Member  : PLT-001
Nama       : Misel Oktaviani
Jenis Kelas: Reformer Pilates
Sisa Kuota : 4 sesi
----------------------------------
Reservasi berhasil untuk Misel Oktaviani. Sisa kuota: 3 sesi.
```

## 📝 Task & Quiz Pertemuan 06

1. Case Study — Refactoring Sistem Reservasi Studio Pilates (class Member)
   Mengubah pengelolaan data member yang sebelumnya menggunakan array terpisah menjadi objek dari class Member dengan atribut private, constructor, serta method getter, setter, dan transaksi reservasi kelas.

## 🗂️ Struktur File

```Java
Pertemuan_06/
 ├── Laporan/
 ├── Task/
 └── README.md
```

## 📚 Kesimpulan

Pada pertemuan keenam telah dipelajari konsep **Encapsulation (Enkapsulasi)** sebagai mekanisme untuk melindungi integritas data di dalam suatu *class* dengan menjadikan atribut bersifat `private` dan menyediakan akses terkontrol melalui *method* **Getter** dan  **Setter** , yang berhasil diterapkan pada perancangan `class Member` untuk studi kasus  **Sistem Reservasi Studio Pilates** .
