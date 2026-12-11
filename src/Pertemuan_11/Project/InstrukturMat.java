package Pertemuan_11.Project;

// SUBCLASS 1: Mewarisi sifat dari kelas Pengajar
public class InstrukturMat extends Pengajar {
    private String jenisKelas = "Mat Pilates";

    // Constructor memanggil super() dengan kapasitas 6 dan harga 150.000
    public InstrukturMat(String namaPengajar, String hari, String jam) {
        super(namaPengajar, hari, jam, 6, 150000);
    }

    public String getJenisKelas() {
        return jenisKelas;
    }

    // METHOD OVERRIDING 1: Mengubah isi getFasilitas() khusus kelas Mat Pilates
    @Override
    public String getFasilitas() {
        return "Matras Premium, Resistance Band, Yoga Block";
    }

    // METHOD OVERRIDING 2: Mengubah rumus hitungBiaya() khusus Mat (ada potongan paket >= 3 sesi)
    @Override
    public double hitungBiaya(int sesi) {
        double total = super.hitungBiaya(sesi); // Ambil perhitungan dasar dari induk (sesi * harga)
        if (sesi >= 3) {
            System.out.println("Promo Paket Mat (>=3 sesi): Potongan Rp 25.000");
            total -= 25000;
        }
        return total;
    }
}