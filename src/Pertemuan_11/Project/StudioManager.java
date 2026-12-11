package Pertemuan_11.Project;

import java.util.Scanner;

// Kelas khusus untuk menampung data dan logika menu agar file Main tetap rapi
public class StudioManager {
    // Array objek jadwal dari masing-masing Subclass
    private InstrukturMat[] jadwalMat = {
        new InstrukturMat("Sendry", "Senin", "08:00"),
        new InstrukturMat("Bella", "Rabu", "13:00"),
        new InstrukturMat("Chila", "Jumat", "16:00")
    };

    private InstrukturReformer[] jadwalReformer = {
        new InstrukturReformer("Sendry", "Senin", "10:00"),
        new InstrukturReformer("Bella", "Rabu", "15:00"),
        new InstrukturReformer("Chila", "Jumat", "18:00")
    };

    // Array penyimpanan member dan transaksi
    private Member[] dataMember = new Member[50];
    private int totalMember = 0;
    private Member[] dataBooking = new Member[50];
    private int totalBooking = 0;

    // POLYMORPHISM PARAMETER: Parameter bertipe Superclass (Pengajar) bisa menerima Mat maupun Reformer
    public double hitungTotal(Pengajar pengajar, int sesi, String status) {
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
    public void cetakJadwal(Pengajar[] daftarJadwal) {
        for (int i = 0; i < daftarJadwal.length; i++) {
            // Memanggil method Overloading tampilkanInfoJadwal dengan 2 parameter
            daftarJadwal[i].tampilkanInfoJadwal(i + 1, true);
        }
    }

    // MENU 1: REGISTRASI MEMBER
    public void registrasiMember(Scanner scan) {
        scan.nextLine(); // Bersihkan buffer Enter
        System.out.print("\nMasukkan Nama Member: ");
        String nama = scan.nextLine();
        System.out.print("Masukkan No. Telepon: ");
        String noTelp = scan.nextLine();

        dataMember[totalMember] = new Member(nama, noTelp, "Member");
        totalMember++;
        System.out.println("\nMember " + nama + " berhasil didaftarkan!");
    }

    // MENU 2: BOOKING KELAS
    public void bookingKelas(Scanner scan) {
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
            return;
        }

        System.out.println("\n=== JADWAL & INSTRUKTUR (" + kelas.toUpperCase() + ") ===");
        // Memanggil getFasilitas() hasil Override sesuai kelas yang dipilih
        System.out.println("Fasilitas Kelas: " + jadwalDipilih[0].getFasilitas());
        cetakJadwal(jadwalDipilih);

        System.out.print("Pilih Hari (1-3): ");
        int hari = scan.nextInt();

        if (hari < 1 || hari > 3) {
            System.out.println("\nPilihan hari salah.");
            return;
        }

        // Objek tunggal bertipe Superclass yang menyimpan Subclass pilihan user
        Pengajar pengajarTerpilih = jadwalDipilih[hari - 1];

        if (pengajarTerpilih.getKuota() <= 0) {
            System.out.println("\nKelas sudah penuh!");
            return;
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
    }

    // MENU 3: LIHAT MEMBER & RIWAYAT BOOKING
    public void lihatData() {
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
    }

    // MENU 4: CEK SISA KUOTA
    public void cekKuota() {
        System.out.println("\n=== KUOTA MAT PILATES ===");
        System.out.println("Fasilitas: " + jadwalMat[0].getFasilitas());
        cetakJadwal(jadwalMat);

        System.out.println("\n=== KUOTA REFORMER PILATES ===");
        System.out.println("Fasilitas: " + jadwalReformer[0].getFasilitas());
        cetakJadwal(jadwalReformer);
    }

    // MENU 5: BATALKAN BOOKING
    public void batalkanBooking(Scanner scan) {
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
    }

    // MENU 6: LAPORAN PENDAPATAN
    public void laporanPendapatan() {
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
    }
}