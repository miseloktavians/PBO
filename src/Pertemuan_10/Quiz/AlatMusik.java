package Pertemuan_10.Quiz;

public class AlatMusik {
    // Atribut private (Encapsulation): hanya bisa diakses langsung di dalam kelas ini
    private String nama;
    private String bahan;
    private int harga;

    // Constructor: untuk mengisi nilai awal atribut saat objek pertama kali dibuat
    public AlatMusik(String nama, String bahan, int harga) {
        this.nama = nama;
        this.bahan = bahan;
        this.harga = harga;
    }

    // Getter & Setter: pintu masuk/keluar resmi untuk membaca atau mengubah atribut private
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setBahan(String bahan) {
        this.bahan = bahan;
    }

    // Method protected: hanya bisa dipanggil oleh kelas ini dan subclass-nya (Gitar, Piano, Drum, Biola)
    protected String getBahan() {
        return bahan;
    }

    // Method protected: mengembalikan teks bunyi alat musik
    protected String cekSuara(String nada) {
        return "Bunyi      : " + nada + "\n";
    }

    // Method public yang akan di-override (ditimpa) oleh masing-masing subclass
    public String dimainkan() {
        return cekSuara("bunyi alat musik");
    }

    // Method public untuk menyusun informasi lengkap alat musik agar rapi saat dicetak di akhir
    public String getInfoLengkap() {
        return "Alat Musik : " + nama + "\n" +
               "Bahan      : " + bahan + "\n" +
               "Harga      : Rp " + String.format("%,d", harga) + "\n" +
               dimainkan();
    }
}