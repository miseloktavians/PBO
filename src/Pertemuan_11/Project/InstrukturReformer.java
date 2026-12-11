package Pertemuan_11.Project;

// SUBCLASS 2: Mewarisi sifat dari kelas Pengajar
public class InstrukturReformer extends Pengajar {
    private String jenisKelas = "Reformer Pilates";

    // Constructor memanggil super() dengan kapasitas 4 dan harga 250.000
    public InstrukturReformer(String namaPengajar, String hari, String jam) {
        super(namaPengajar, hari, jam, 4, 250000);
    }

    public String getJenisKelas() {
        return jenisKelas;
    }

    // METHOD OVERRIDING 1: Mengubah isi getFasilitas() khusus kelas Reformer Pilates
    @Override
    public String getFasilitas() {
        return "Mesin Reformer, Reformer Box, Grip Socks";
    }

    // METHOD OVERRIDING 2: Mengubah rumus hitungBiaya() khusus Reformer (ada tambahan biaya perawatan alat)
    @Override
    public double hitungBiaya(int sesi) {
        double biayaAlat = 20000;
        System.out.println("Biaya Perawatan Alat Reformer: Rp 20.000");
        return super.hitungBiaya(sesi) + biayaAlat; // Biaya dasar induk + biaya alat
    }
}