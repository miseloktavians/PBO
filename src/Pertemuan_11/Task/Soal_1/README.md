## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

### Pertanyaan

Perhatikan potongan kode berikut. Tuliskan **output lengkap** yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris `"B"` ikut tercetak atau tidak beserta alasannya.

```
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Jawaban

**Output lengkap di console:**

```
A
C
D
E
```

**Penjelasan mengenai baris `"B"`:**
Baris `"B"`  **tidak ikut tercetak** . Hal ini terjadi karena pada baris `System.out.println(angka[3]);`, program mencoba mengakses indeks ke-3 pada array `angka` yang hanya memiliki 3 elemen (indeks valid: `0`, `1`, dan `2`). Akses indeks di luar batas tersebut langsung memicu `ArrayIndexOutOfBoundsException`, sehingga eksekusi di dalam blok `try` seketika terhenti dan alur program langsung melompat ke blok `catch`, melewati baris `"B"`.
