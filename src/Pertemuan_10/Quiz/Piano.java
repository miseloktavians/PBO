package Pertemuan_10.Quiz;

// Mewarisi atribut dan method dari kelas induk AlatMusik
public class Piano extends AlatMusik {
    // Atribut private khusus milik Piano
    private int jumlahTuts;

    // Constructor Subclass
    public Piano(String nama, String bahan, int harga, int jumlahTuts) {
        super(nama, bahan, harga); // Memanggil constructor superclass (AlatMusik)
        this.jumlahTuts = jumlahTuts;
    }

    // Getter & Setter khusus jumlahTuts
    public int getJumlahTuts() {
        return jumlahTuts;
    }

    public void setJumlahTuts(int jumlahTuts) {
        this.jumlahTuts = jumlahTuts;
    }

    // Polymorphism (Method Overriding): menyesuaikan isi method dimainkan() khusus untuk Piano
    @Override
    public String dimainkan() {
        return super.cekSuara("Ting... tung... tang...") +
               "Cara Main  : Ditekan pada " + jumlahTuts + " tuts";
    }
}