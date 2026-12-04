package Pertemuan_10.Quiz;

// Mewarisi atribut dan method dari kelas induk AlatMusik
public class Gitar extends AlatMusik {
    // Atribut private khusus milik Gitar
    private int jumlahSenar;

    // Constructor Subclass
    public Gitar(String nama, String bahan, int harga, int jumlahSenar) {
        super(nama, bahan, harga); // Memanggil constructor superclass (AlatMusik)
        this.jumlahSenar = jumlahSenar;
    }

    // Getter & Setter khusus jumlahSenar
    public int getJumlahSenar() {
        return jumlahSenar;
    }

    public void setJumlahSenar(int jumlahSenar) {
        this.jumlahSenar = jumlahSenar;
    }

    // Polymorphism (Method Overriding): menyesuaikan isi method dimainkan() khusus untuk Gitar
    @Override
    public String dimainkan() {
        return super.cekSuara("Jrengg... jrengg...") +
               "Cara Main  : Dipetik pada " + jumlahSenar + " senar (bahan " + super.getBahan() + ")";
    }
}