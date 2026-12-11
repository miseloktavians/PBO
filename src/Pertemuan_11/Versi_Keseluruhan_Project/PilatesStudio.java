package Pertemuan_11.Versi_Keseluruhan_Project;

import java.util.InputMismatchException;
import java.util.Scanner;

// 1. SUPERCLASS (KELAS INDUK)
class Pengajar {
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

// 2. SUBCLASS 1 (HIERARCHICAL INHERITANCE & OVERRIDING)
class InstrukturMat extends Pengajar {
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

// 3. SUBCLASS 2 (HIERARCHICAL INHERITANCE & OVERRIDING)
class InstrukturReformer extends Pengajar {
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

// 4. KELAS MEMBER (ENCAPSULATION & CONSTRUCTOR OVERLOADING)
class Member {
    // Semua data dikunci dengan "private" agar aman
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

// 5. MAIN CLASS (PROGRAM UTAMA)
public class PilatesStudio {
    public static void header() {
        System.out.println("\n=== PILATES STUDIO MANAGEMENT ===");
    }

    // POLYMORPHISM PARAMETER: Parameter bertipe Superclass (Pengajar) bisa menerima Mat maupun Reformer
    public static double hitungTotal(Pengajar pengajar, int sesi, String status) {
        // Otomatis menjalankan hitungBiaya() milik InstrukturMat atau InstrukturReformer
        double total = pengajar.hitungBiaya(sesi);

        // Potongan diskon tambahan berdasarkan status pelanggan
        if (status.equalsIgnoreCase("Member")) {
            System.out.println("Diskon Member 15% diterapkan.");
            total = total - (total * 0.15);
        } else if (total >= 500000) {
            System.out.println("Diskon Non-Member 10% diterapkan.");
            total = total - (total * 0.10);
        }
        return total;
    }

    // POLYMORPHISM ARRAY: Menerima array bertipe induk Pengajar[]
    public static void cetakJadwal(Pengajar[] daftarJadwal) {
        for (int i = 0; i < daftarJadwal.length; i++) {
            // Memanggil method Overloading tampilkanInfoJadwal dengan 2 parameter
            daftarJadwal[i].tampilkanInfoJadwal(i + 1, true);
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Inisialisasi array objek dari masing-masing Subclass
        InstrukturMat[] jadwalMat = {
            new InstrukturMat("Sendry", "Senin", "08:00"),
            new InstrukturMat("Bella", "Rabu", "13:00"),
            new InstrukturMat("Chila", "Jumat", "16:00")
        };

        InstrukturReformer[] jadwalReformer = {
            new InstrukturReformer("Sendry", "Senin", "10:00"),
            new InstrukturReformer("Bella", "Rabu", "15:00"),
            new InstrukturReformer("Chila", "Jumat", "18:00")
        };

        // Array penyimpanan member dan transaksi
        Member[] dataMember = new Member[50];
        int totalMember = 0;
        Member[] dataBooking = new Member[50];
        int totalBooking = 0;

        while (true) {
            // EXCEPTION HANDLING: Menangani error jika user input huruf saat diminta angka
            try {
                header();
                System.out.println("1. Registrasi Member Baru");
                System.out.println("2. Booking Kelas");
                System.out.println("3. Lihat Member & Riwayat Booking");
                System.out.println("4. Cek Sisa Kuota Kelas");
                System.out.println("5. Batalkan Booking");
                System.out.println("6. Laporan Pendapatan Studio");
                System.out.println("7. Keluar");
                System.out.print("Pilih menu: ");
                int menu = scan.nextInt();

                if (menu == 1) {
                    // MENU 1: REGISTRASI MEMBER BARU
                    scan.nextLine(); // Bersihkan buffer Enter
                    System.out.print("\nMasukkan Nama Member: ");
                    String nama = scan.nextLine();
                    System.out.print("Masukkan No. Telepon: ");
                    String noTelp = scan.nextLine();

                    dataMember[totalMember] = new Member(nama, noTelp, "Member");
                    totalMember++;
                    System.out.println("\nMember " + nama + " berhasil didaftarkan!");

                } else if (menu == 2) {
                    // MENU 2: BOOKING KELAS PILATES
                    scan.nextLine();
                    System.out.print("\nNama Pelanggan: ");
                    String nama = scan.nextLine();

                    // Cek apakah nama sudah terdaftar di array dataMember
                    boolean isMember = false;
                    for (int i = 0; i < totalMember; i++) {
                        if (dataMember[i].getNama().equalsIgnoreCase(nama)) {
                            isMember = true;
                            break;
                        }
                    }

                    String status = isMember ? "Member" : "Non-Member";
                    System.out.println("Status Pelanggan: " + status);

                    System.out.println("\nPilih Jenis Kelas:");
                    System.out.println("1. Mat Pilates (Rp 150.000)");
                    System.out.println("2. Reformer Pilates (Rp 250.000)");
                    System.out.print("Pilihan (1/2): ");
                    int pilihKelas = scan.nextInt();

                    String kelas = "";
                    Pengajar[] jadwalDipilih = null; // Referensi Polymorphism bertipe Superclass

                    if (pilihKelas == 1) {
                        kelas = jadwalMat[0].getJenisKelas();
                        jadwalDipilih = jadwalMat; // Diisi objek Subclass InstrukturMat
                    } else if (pilihKelas == 2) {
                        kelas = jadwalReformer[0].getJenisKelas();
                        jadwalDipilih = jadwalReformer; // Diisi objek Subclass InstrukturReformer
                    } else {
                        System.out.println("\nPilihan tidak ada.");
                        continue;
                    }

                    System.out.println("\n=== JADWAL & INSTRUKTUR (" + kelas.toUpperCase() + ") ===");
                    // Memanggil getFasilitas() hasil Override sesuai kelas yang dipilih
                    System.out.println("Fasilitas Kelas: " + jadwalDipilih[0].getFasilitas());
                    cetakJadwal(jadwalDipilih);

                    System.out.print("Pilih Hari (1-3): ");
                    int hari = scan.nextInt();

                    if (hari < 1 || hari > 3) {
                        System.out.println("\nPilihan hari salah.");
                        continue;
                    }

                    // Objek tunggal bertipe Superclass yang menyimpan Subclass pilihan user
                    Pengajar pengajarTerpilih = jadwalDipilih[hari - 1];

                    if (pengajarTerpilih.getKuota() <= 0) {
                        System.out.println("\nKelas sudah penuh!");
                        continue;
                    }

                    String jadwalStr = pengajarTerpilih.getHari() + " - " + pengajarTerpilih.getJam();
                    String instruktur = pengajarTerpilih.getNamaPengajar();
                    System.out.println("Instruktur yang mengajar: Coach " + instruktur);

                    System.out.print("Masukkan Jumlah Sesi: ");
                    int sesi = scan.nextInt();

                    if (sesi <= 0 || sesi > pengajarTerpilih.getKuota()) {
                        System.out.println("\nJumlah sesi tidak valid atau melebihi kuota.");
                    } else {
                        pengajarTerpilih.kurangiKuota(sesi);
                        System.out.println();
                        // Mengirim objek pengajarTerpilih ke method hitungTotal
                        double totalBayar = hitungTotal(pengajarTerpilih, sesi, status);

                        Member m = new Member(nama, status, kelas, jadwalStr, instruktur, sesi, totalBayar);
                        dataBooking[totalBooking] = m;
                        totalBooking++;

                        System.out.println("==========================================");
                        System.out.println("             BUKTI RESERVASI              ");
                        System.out.println("==========================================");
                        System.out.println("Nama      : " + m.getNama());
                        System.out.println("Status    : " + m.getStatusMember());
                        System.out.println("Kelas     : " + m.getKelas());
                        System.out.println("Fasilitas : " + pengajarTerpilih.getFasilitas());
                        System.out.println("Jadwal    : " + m.getJadwal());
                        System.out.println("Instruktur: Coach " + m.getPengajar());
                        System.out.println("Sesi      : " + m.getSesi());
                        System.out.println("Total     : Rp " + (int) m.getTotalBayar());
                        System.out.println("==========================================");
                    }

                } else if (menu == 3) {
                    // MENU 3: LIHAT MEMBER & RIWAYAT BOOKING
                    System.out.println("\n=== DAFTAR MEMBER TERDAFTAR ===");
                    if (totalMember == 0) {
                        System.out.println("Belum ada member.");
                    } else {
                        for (int i = 0; i < totalMember; i++) {
                            System.out.println((i + 1) + ". " + dataMember[i].getNama() + " (" + dataMember[i].getNoTelp() + ")");
                        }
                    }

                    System.out.println("\n=== RIWAYAT BOOKING ===");
                    if (totalBooking == 0) {
                        System.out.println("Belum ada booking.");
                    } else {
                        for (int i = 0; i < totalBooking; i++) {
                            System.out.println((i + 1) + ". " + dataBooking[i].getNama() + " [" + dataBooking[i].getStatusMember() + "] | "
                                    + dataBooking[i].getKelas() + " | " + dataBooking[i].getJadwal()
                                    + " (" + dataBooking[i].getSesi() + " sesi - Coach " + dataBooking[i].getPengajar() + ")");
                        }
                    }

                } else if (menu == 4) {
                    // MENU 4: CEK SISA KUOTA
                    System.out.println("\n=== KUOTA MAT PILATES ===");
                    System.out.println("Fasilitas: " + jadwalMat[0].getFasilitas());
                    cetakJadwal(jadwalMat);

                    System.out.println("\n=== KUOTA REFORMER PILATES ===");
                    System.out.println("Fasilitas: " + jadwalReformer[0].getFasilitas());
                    cetakJadwal(jadwalReformer);

                } else if (menu == 5) {
                    // MENU 5: BATALKAN BOOKING
                    System.out.println("\n=== BATALKAN BOOKING ===");
                    if (totalBooking == 0) {
                        System.out.println("Belum ada data booking untuk dibatalkan.");
                    } else {
                        for (int i = 0; i < totalBooking; i++) {
                            System.out.println((i + 1) + ". " + dataBooking[i].getNama() + " | "
                                    + dataBooking[i].getKelas() + " | " + dataBooking[i].getJadwal()
                                    + " (" + dataBooking[i].getSesi() + " sesi)");
                        }
                        System.out.print("Pilih nomor booking yang ingin dibatalkan (0 untuk kembali): ");
                        int pilihBatal = scan.nextInt();

                        if (pilihBatal > 0 && pilihBatal <= totalBooking) {
                            Member batal = dataBooking[pilihBatal - 1];
                            // Polymorphic array untuk mencari jadwal yang kuotanya perlu dikembalikan
                            Pengajar[] targetList = batal.getKelas().equals("Mat Pilates") ? jadwalMat : jadwalReformer;

                            for (Pengajar p : targetList) {
                                String jadwalObjek = p.getHari() + " - " + p.getJam();
                                if (jadwalObjek.equals(batal.getJadwal())) {
                                    p.tambahKuota(batal.getSesi());
                                    break;
                                }
                            }

                            // Geser elemen array ke kiri untuk menghapus data yang dibatalkan
                            for (int i = pilihBatal - 1; i < totalBooking - 1; i++) {
                                dataBooking[i] = dataBooking[i + 1];
                            }
                            dataBooking[totalBooking - 1] = null;
                            totalBooking--;

                            System.out.println("\nBooking atas nama " + batal.getNama() + " berhasil dibatalkan & kuota telah dikembalikan!");
                        } else if (pilihBatal != 0) {
                            System.out.println("\nNomor booking tidak valid.");
                        }
                    }

                } else if (menu == 6) {
                    // MENU 6: LAPORAN PENDAPATAN
                    System.out.println("\n=== LAPORAN PENDAPATAN STUDIO ===");
                    int sesiMat = 0, sesiReformer = 0;
                    double totalPemasukan = 0;

                    for (int i = 0; i < totalBooking; i++) {
                        if (dataBooking[i].getKelas().equals("Mat Pilates")) {
                            sesiMat += dataBooking[i].getSesi();
                        } else {
                            sesiReformer += dataBooking[i].getSesi();
                        }
                        totalPemasukan += dataBooking[i].getTotalBayar();
                    }

                    System.out.println("Total Transaksi Aktif: " + totalBooking + " reservasi");
                    System.out.println("Terjual Mat Pilates  : " + sesiMat + " sesi");
                    System.out.println("Terjual Reformer     : " + sesiReformer + " sesi");
                    System.out.println("Total Pemasukan      : Rp " + (int) totalPemasukan);

                } else if (menu == 7) {
                    // MENU 7: KELUAR
                    System.out.println("\nTerima kasih.");
                    break;
                } else {
                    System.out.println("\nPilihan tidak valid.");
                }

            } catch (InputMismatchException e) {
                System.out.println("\n[Error] Input harus berupa angka, Silakan coba lagi.");
                scan.nextLine(); // Bersihkan buffer error agar tidak looping terus
            }
        }
        scan.close();
    }
}