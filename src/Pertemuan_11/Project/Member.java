package Pertemuan_11.Project;

// ENCAPSULATION: Semua data dikunci dengan "private" agar aman
public class Member {
    private String nama;
    private String noTelp;
    private String statusMember;
    private String kelas;
    private String jadwal;
    private String pengajar;
    private int sesi;
    private double totalBayar;

    // CONSTRUCTOR OVERLOADING 1: Dipakai saat daftar member baru (Menu 1 - cukup 3 data)
    public Member(String nama, String noTelp, String statusMember) {
        this.nama = nama;
        this.noTelp = noTelp;
        this.statusMember = statusMember;
        this.kelas = "-";
        this.jadwal = "-";
        this.pengajar = "-";
        this.sesi = 0;
        this.totalBayar = 0;
    }

    // CONSTRUCTOR OVERLOADING 2: Dipakai saat simpan transaksi booking (Menu 2 - butuh 7 data lengkap)
    public Member(String nama, String statusMember, String kelas, String jadwal, String pengajar, int sesi, double totalBayar) {
        this.nama = nama;
        this.noTelp = "-";
        this.statusMember = statusMember;
        this.kelas = kelas;
        this.jadwal = jadwal;
        this.pengajar = pengajar;
        this.sesi = sesi;
        this.totalBayar = totalBayar;
    }

    // Getter untuk membaca data atribut private
    public String getNama() { return nama; }
    public String getNoTelp() { return noTelp; }
    public String getStatusMember() { return statusMember; }
    public String getKelas() { return kelas; }
    public String getJadwal() { return jadwal; }
    public String getPengajar() { return pengajar; }
    public int getSesi() { return sesi; }
    public double getTotalBayar() { return totalBayar; }
}