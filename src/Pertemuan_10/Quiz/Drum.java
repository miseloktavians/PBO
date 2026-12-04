package Pertemuan_10.Quiz;

// Mewarisi atribut dan method dari kelas induk AlatMusik
public class Drum extends AlatMusik {
    // Atribut private khusus milik Drum
    private String jenisStik;

    // Constructor Subclass
    public Drum(String nama, String bahan, int harga, String jenisStik) {
        super(nama, bahan, harga); // Memanggil constructor superclass (AlatMusik)
        this.jenisStik = jenisStik;
    }

    // Getter & Setter khusus jenisStik
    public String getJenisStik() {
        return jenisStik;
    }

    public void setJenisStik(String jenisStik) {
        this.jenisStik = jenisStik;
    }

    // Polymorphism (Method Overriding): menyesuaikan isi method dimainkan() khusus untuk Drum
    @Override
    public String dimainkan() {
        return super.cekSuara("Dug... tak... cess...") +
               "Cara Main  : Dipukul menggunakan " + jenisStik;
    }
}