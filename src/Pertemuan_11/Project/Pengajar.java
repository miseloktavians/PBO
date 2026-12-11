package Pertemuan_11.Project;

// SUPERCLASS: Kelas induk yang menyimpan data umum dan kerangka Polymorphism
public class Pengajar {
    // Atribut protected agar bisa diakses langsung oleh kelas anak (InstrukturMat & InstrukturReformer)
    protected String namaPengajar;
    protected String hari;
    protected String jam;
    protected int kuota;
    protected int maxKapasitas;
    protected double hargaKelas;

    // Constructor Superclass: mengisi data awal saat objek jadwal dibuat
    public Pengajar(String namaPengajar, String hari, String jam, int maxKapasitas, double hargaKelas) {
        this.namaPengajar = namaPengajar;
        this.hari = hari;
        this.jam = jam;
        this.kuota = maxKapasitas; // Sisa kuota awal sama dengan kapasitas maksimal
        this.maxKapasitas = maxKapasitas;
        this.hargaKelas = hargaKelas;
    }

    // Method Getter untuk mengambil nilai atribut
    public String getNamaPengajar() { return namaPengajar; }
    public String getHari() { return hari; }
    public String getJam() { return jam; }
    public int getKuota() { return kuota; }
    public double getHargaKelas() { return hargaKelas; }

    // Mengurangi sisa kuota saat ada yang booking
    public void kurangiKuota(int jumlahSesi) {
        this.kuota -= jumlahSesi;
    }

    // Mengembalikan sisa kuota saat booking dibatalkan
    public void tambahKuota(int jumlahSesi) {
        this.kuota += jumlahSesi;
    }

    // DYNAMIC POLYMORPHISM (Overriding 1): Kerangka fasilitas yang akan ditimpa tiap subclass
    public String getFasilitas() {
        return "Fasilitas standar studio";
    }

    // DYNAMIC POLYMORPHISM (Overriding 2): Rumus biaya dasar yang akan diubah aturannya oleh tiap subclass
    public double hitungBiaya(int sesi) {
        return sesi * hargaKelas;
    }

    // STATIC POLYMORPHISM (Overloading 1): Cetak jadwal standar (1 parameter)
    public void tampilkanInfoJadwal(int nomor) {
        System.out.println(nomor + ". " + hari + " (" + jam + ") | Instruktur: Coach " + namaPengajar + " | Sisa Kuota: " + kuota + "/" + maxKapasitas);
    }

    // STATIC POLYMORPHISM (Overloading 2): Nama method sama, tapi pakai 2 parameter untuk menampilkan harga
    public void tampilkanInfoJadwal(int nomor, boolean tampilkanHarga) {
        if (tampilkanHarga) {
            System.out.println(nomor + ". " + hari + " (" + jam + ") | Coach " + namaPengajar + " | Rp " + (int) hargaKelas + "/sesi | Kuota: " + kuota + "/" + maxKapasitas);
        } else {
            tampilkanInfoJadwal(nomor);
        }
    }
}