package com.restoran;

import java.util.Scanner;

public class FormRestoran {

    public static void tampilMenuPelanggan(Scanner scanner) {
        boolean kembali = false;
        while (!kembali) {
            System.out.println("\n==========================================");
            System.out.println("           MENU PELANGGAN                ");
            System.out.println("==========================================");
            System.out.println("1. Pesan Makanan / Minuman");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    prosesPemesanan(scanner);
                    break;
                case "0":
                    kembali = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan masukkan 0 atau 1.");
            }
        }
    }

    private static void prosesPemesanan(Scanner scanner) {
        // Bangun array menu dari DataRestoran
        int n = DataRestoran.jumlahMenu;
        Menu[] daftarMenu = new Menu[n];
        for (int i = 0; i < n; i++) {
            daftarMenu[i] = new Menu(
                DataRestoran.namaMenu[i],
                DataRestoran.hargaMenu[i],
                DataRestoran.kategoriMenu[i]
            );
        }

        tampilDaftarMenu(daftarMenu);

        // Array pesanan (maksimal 50 baris unik)
        ItemPesanan[] pesanan = new ItemPesanan[50];
        int jumlahPesanan = 0;

        System.out.println("\nMasukkan nomor menu yang ingin dipesan.");
        System.out.println("Ketik 'selesai' untuk menyelesaikan pemesanan.\n");

        boolean selesai = false;
        while (!selesai) {
            System.out.print("Pilih nomor menu: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("selesai")) {
                if (jumlahPesanan == 0) {
                    System.out.println("Anda belum memesan apapun! Silakan pilih minimal satu menu.");
                } else {
                    selesai = true;
                }
            } else {
                boolean valid = false;
                try {
                    int nomorMenu = Integer.parseInt(input);
                    if (nomorMenu >= 1 && nomorMenu <= n) {
                        valid = true;
                        Menu menuDipilih = daftarMenu[nomorMenu - 1];

                        // Input jumlah dengan validasi (do-while minimal baca sekali)
                        int qty = 0;
                        do {
                            System.out.print("Jumlah " + menuDipilih.getNama() + ": ");
                            String qtyStr = scanner.nextLine().trim();
                            try {
                                qty = Integer.parseInt(qtyStr);
                                if (qty <= 0) {
                                    System.out.println("Jumlah harus lebih dari 0. Coba lagi.");
                                    qty = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Masukkan angka untuk jumlah. Coba lagi.");
                                qty = 0;
                            }
                        } while (qty <= 0);

                        // Cek apakah menu sudah ada di pesanan, jika ya gabungkan qty-nya
                        boolean sudahAda = false;
                        for (int i = 0; i < jumlahPesanan; i++) {
                            if (pesanan[i].getMenu().getNama().equals(menuDipilih.getNama())) {
                                int qtyBaru = pesanan[i].getQty() + qty;
                                pesanan[i] = new ItemPesanan(menuDipilih, qtyBaru);
                                sudahAda = true;
                                System.out.println(">> " + menuDipilih.getNama()
                                    + " x" + qty + " ditambahkan. Total menjadi " + qtyBaru + " porsi.");
                                break;
                            }
                        }

                        if (!sudahAda) {
                            pesanan[jumlahPesanan] = new ItemPesanan(menuDipilih, qty);
                            jumlahPesanan++;
                            System.out.println(">> " + menuDipilih.getNama() + " x" + qty + " ditambahkan ke pesanan.");
                        }
                    }
                } catch (NumberFormatException e) {
                    // bukan angka dan bukan "selesai" — ditangani oleh flag valid
                }

                if (!valid) {
                    System.out.println("Input tidak valid! Masukkan nomor menu (1-" + n + ") atau ketik 'selesai'.");
                }
            }
        }

        // Cetak struk ke konsol
        DialogStruk.cetak(pesanan, jumlahPesanan);
    }

    // Tampilkan daftar menu — gunakan for-each karena tidak perlu index
    static void tampilDaftarMenu(Menu[] daftarMenu) {
        System.out.println("\n==========================================");
        System.out.println("             DAFTAR MENU                 ");
        System.out.println("==========================================");
        System.out.printf("%-4s %-22s %-10s %s%n", "No.", "Nama Menu", "Kategori", "Harga");
        System.out.println("------------------------------------------");

        int nomor = 1;
        for (Menu m : daftarMenu) {
            System.out.printf("%-4d %-22s %-10s Rp %,d%n",
                nomor++, m.getNama(), m.getKategori(), m.getHarga());
        }

        System.out.println("------------------------------------------");
        System.out.println("PROMO:");
        System.out.println("* Diskon 10%  jika total pesanan > Rp 100.000");
        System.out.println("* Beli 1 Gratis 1 minuman  jika total > Rp 50.000");
        System.out.println("* Pajak 10%  |  Biaya Pelayanan Rp 20.000");
        System.out.println("==========================================");
    }
}
