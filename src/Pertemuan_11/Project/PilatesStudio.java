package Pertemuan_11.Project;

import java.util.InputMismatchException;
import java.util.Scanner;

// MAIN CLASS: Hanya berisi tampilan menu dan pemanggilan method dari StudioManager
public class PilatesStudio {
    public static void header() {
        System.out.println("\n=== PILATES STUDIO MANAGEMENT ===");
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StudioManager studio = new StudioManager(); // Membuat objek pengelola studio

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
                    studio.registrasiMember(scan);
                } else if (menu == 2) {
                    studio.bookingKelas(scan);
                } else if (menu == 3) {
                    studio.lihatData();
                } else if (menu == 4) {
                    studio.cekKuota();
                } else if (menu == 5) {
                    studio.batalkanBooking(scan);
                } else if (menu == 6) {
                    studio.laporanPendapatan();
                } else if (menu == 7) {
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