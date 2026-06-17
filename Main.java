package com.restoran;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("       SELAMAT DATANG DI                 ");
        System.out.println("       RESTORAN NUSANTARA                ");
        System.out.println("    Jl. Merdeka No. 17, Jakarta          ");
        System.out.println("==========================================");

        boolean jalan = true;
        while (jalan) {
            System.out.println("\n==========================================");
            System.out.println("             MENU UTAMA                  ");
            System.out.println("==========================================");
            System.out.println("1. Menu Pelanggan");
            System.out.println("2. Pengelolaan Restoran");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    FormRestoran.tampilMenuPelanggan(scanner);
                    break;
                case "2":
                    PengelolaanRestoran.tampilMenuPengelolaan(scanner);
                    break;
                case "0":
                    System.out.println("\nTerima kasih telah mengunjungi Restoran Nusantara!");
                    System.out.println("Sampai jumpa kembali!");
                    jalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan masukkan 0, 1, atau 2.");
            }
        }

        scanner.close();
    }
}
