package Pertemuan_11.Task.Soal_3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CaraDanPerbaikiBug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) { // 1. Subclass diletakkan lebih dulu
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // 2. Membersihkan buffer input yang salah
            } catch (Exception e) { // Superclass diletakkan paling bawah
                System.out.println("Terjadi error lain.");
            }
        }
        sc.close();
    }
}