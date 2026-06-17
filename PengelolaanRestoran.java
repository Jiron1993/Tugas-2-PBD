package com.restoran;

import java.util.Scanner;

public class PengelolaanRestoran {

    public static void tampilMenuPengelolaan(Scanner scanner) {
        boolean kembali = false;
        while (!kembali) {
            System.out.println("\n==========================================");
            System.out.println("        PENGELOLAAN RESTORAN             ");
            System.out.println("==========================================");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    aksiTambahMenu(scanner);
                    break;
                case "2":
                    aksiUbahHarga(scanner);
                    break;
                case "3":
                    aksiHapusMenu(scanner);
                    break;
                case "0":
                    kembali = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan masukkan 0, 1, 2, atau 3.");
            }
        }
    }

    // Tampilkan daftar menu bernomor untuk operasi pengelolaan
    private static void tampilDaftarMenuPengelolaan() {
        System.out.println("\n------------------------------------------");
        System.out.println("  DAFTAR MENU SAAT INI");
        System.out.println("------------------------------------------");
        System.out.printf("%-4s %-22s %-10s %s%n", "No.", "Nama Menu", "Kategori", "Harga");
        System.out.println("------------------------------------------");
        for (int i = 0; i < DataRestoran.jumlahMenu; i++) {
            System.out.printf("%-4d %-22s %-10s Rp %,d%n",
                (i + 1),
                DataRestoran.namaMenu[i],
                DataRestoran.kategoriMenu[i],
                DataRestoran.hargaMenu[i]);
        }
        System.out.println("------------------------------------------");
    }

    // ============================================================
    // TAMBAH MENU BARU
    // ============================================================
    private static void aksiTambahMenu(Scanner scanner) {
        System.out.println("\n[ TAMBAH MENU BARU ]");

        if (DataRestoran.jumlahMenu >= DataRestoran.MAX_MENU) {
            System.out.println("Daftar menu sudah penuh (maks " + DataRestoran.MAX_MENU + " item). Hapus menu dulu.");
            return;
        }

        // Input nama: loop while sampai valid dan tidak duplikat
        String nama;
        while (true) {
            System.out.print("Nama menu baru: ");
            nama = scanner.nextLine().trim();
            if (nama.isEmpty()) {
                System.out.println("Nama menu tidak boleh kosong. Coba lagi.");
            } else if (cariIndexMenu(nama) != -1) {
                System.out.println("Menu \"" + nama + "\" sudah ada. Gunakan nama lain.");
            } else {
                break;
            }
        }

        // Input harga: loop while sampai angka > 0
        int harga = 0;
        while (harga <= 0) {
            System.out.print("Harga menu (Rp): ");
            String hargaStr = scanner.nextLine().trim();
            try {
                harga = Integer.parseInt(hargaStr);
                if (harga <= 0) {
                    System.out.println("Harga harus lebih dari 0. Coba lagi.");
                    harga = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka untuk harga. Coba lagi.");
            }
        }

        // Pilih kategori: loop while sampai input 1 atau 2
        String kategori;
        while (true) {
            System.out.println("Kategori: 1. Makanan   2. Minuman");
            System.out.print("Pilih kategori (1/2): ");
            String katInput = scanner.nextLine().trim();
            if (katInput.equals("1")) {
                kategori = "Makanan";
                break;
            } else if (katInput.equals("2")) {
                kategori = "Minuman";
                break;
            } else {
                System.out.println("Pilihan tidak valid. Masukkan 1 atau 2.");
            }
        }

        // Konfirmasi: do-while agar selalu baca setidaknya sekali
        System.out.println("\nKonfirmasi tambah menu baru:");
        System.out.println("  Nama     : " + nama);
        System.out.printf("  Harga    : Rp %,d%n", harga);
        System.out.println("  Kategori : " + kategori);

        String konfirmasi;
        do {
            System.out.print("Apakah Anda yakin? (Ya/Tidak): ");
            konfirmasi = scanner.nextLine().trim();
            if (!konfirmasi.equalsIgnoreCase("Ya") && !konfirmasi.equalsIgnoreCase("Tidak")) {
                System.out.println("Masukkan 'Ya' atau 'Tidak'.");
            }
        } while (!konfirmasi.equalsIgnoreCase("Ya") && !konfirmasi.equalsIgnoreCase("Tidak"));

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            DataRestoran.namaMenu[DataRestoran.jumlahMenu]     = nama;
            DataRestoran.hargaMenu[DataRestoran.jumlahMenu]    = harga;
            DataRestoran.kategoriMenu[DataRestoran.jumlahMenu] = kategori;
            DataRestoran.jumlahMenu++;
            System.out.println("Menu \"" + nama + "\" berhasil ditambahkan!");
        } else {
            System.out.println("Tambah menu dibatalkan. Tidak ada perubahan.");
        }
    }

    // ============================================================
    // UBAH HARGA MENU
    // ============================================================
    private static void aksiUbahHarga(Scanner scanner) {
        System.out.println("\n[ UBAH HARGA MENU ]");
        tampilDaftarMenuPengelolaan();

        // Input nomor menu: loop while sampai valid
        int idx = -1;
        while (idx == -1) {
            System.out.print("Masukkan nomor menu yang ingin diubah harganya: ");
            String input = scanner.nextLine().trim();
            try {
                int nomor = Integer.parseInt(input);
                if (nomor >= 1 && nomor <= DataRestoran.jumlahMenu) {
                    idx = nomor - 1;
                } else {
                    System.out.println("Nomor tidak valid. Masukkan nomor 1-" + DataRestoran.jumlahMenu + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }

        String namaTerpilih = DataRestoran.namaMenu[idx];
        int    hargaLama    = DataRestoran.hargaMenu[idx];

        System.out.println("Menu terpilih : " + namaTerpilih);
        System.out.printf("Harga lama    : Rp %,d%n", hargaLama);

        // Input harga baru: loop while sampai angka > 0
        int hargaBaru = 0;
        while (hargaBaru <= 0) {
            System.out.print("Masukkan harga baru (Rp): ");
            String hargaStr = scanner.nextLine().trim();
            try {
                hargaBaru = Integer.parseInt(hargaStr);
                if (hargaBaru <= 0) {
                    System.out.println("Harga harus lebih dari 0. Coba lagi.");
                    hargaBaru = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid. Coba lagi.");
            }
        }

        // Konfirmasi dengan do-while
        System.out.println("\nKonfirmasi ubah harga:");
        System.out.println("  Menu       : " + namaTerpilih);
        System.out.printf("  Harga lama : Rp %,d%n", hargaLama);
        System.out.printf("  Harga baru : Rp %,d%n", hargaBaru);

        String konfirmasi;
        do {
            System.out.print("Apakah Anda yakin? (Ya/Tidak): ");
            konfirmasi = scanner.nextLine().trim();
            if (!konfirmasi.equalsIgnoreCase("Ya") && !konfirmasi.equalsIgnoreCase("Tidak")) {
                System.out.println("Masukkan 'Ya' atau 'Tidak'.");
            }
        } while (!konfirmasi.equalsIgnoreCase("Ya") && !konfirmasi.equalsIgnoreCase("Tidak"));

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            DataRestoran.hargaMenu[idx] = hargaBaru;
            System.out.println("Harga \"" + namaTerpilih + "\" berhasil diubah menjadi Rp "
                + String.format("%,d", hargaBaru) + "!");
        } else {
            System.out.println("Perubahan harga dibatalkan. Tidak ada perubahan.");
        }
    }

    // ============================================================
    // HAPUS MENU
    // ============================================================
    private static void aksiHapusMenu(Scanner scanner) {
        System.out.println("\n[ HAPUS MENU ]");

        // Nested if: cek jumlah menu sebelum melanjutkan
        if (DataRestoran.jumlahMenu <= 1) {
            System.out.println("Minimal harus ada 1 menu. Tidak bisa menghapus semua menu.");
            return;
        }

        tampilDaftarMenuPengelolaan();

        // Input nomor menu: loop while sampai valid
        int idx = -1;
        while (idx == -1) {
            System.out.print("Masukkan nomor menu yang ingin dihapus: ");
            String input = scanner.nextLine().trim();
            try {
                int nomor = Integer.parseInt(input);
                if (nomor >= 1 && nomor <= DataRestoran.jumlahMenu) {
                    idx = nomor - 1;
                } else {
                    System.out.println("Nomor tidak valid. Masukkan nomor 1-" + DataRestoran.jumlahMenu + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }

        String namaTerpilih     = DataRestoran.namaMenu[idx];
        int    hargaTerpilih    = DataRestoran.hargaMenu[idx];
        String kategoriTerpilih = DataRestoran.kategoriMenu[idx];

        // Konfirmasi dengan do-while
        System.out.println("\nKonfirmasi hapus menu:");
        System.out.println("  Nama     : " + namaTerpilih);
        System.out.printf("  Harga    : Rp %,d%n", hargaTerpilih);
        System.out.println("  Kategori : " + kategoriTerpilih);

        String konfirmasi;
        do {
            System.out.print("Apakah Anda yakin ingin menghapus menu ini? (Ya/Tidak): ");
            konfirmasi = scanner.nextLine().trim();
            if (!konfirmasi.equalsIgnoreCase("Ya") && !konfirmasi.equalsIgnoreCase("Tidak")) {
                System.out.println("Masukkan 'Ya' atau 'Tidak'.");
            }
        } while (!konfirmasi.equalsIgnoreCase("Ya") && !konfirmasi.equalsIgnoreCase("Tidak"));

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            // Geser elemen array ke kiri untuk menutup slot yang dihapus
            for (int i = idx; i < DataRestoran.jumlahMenu - 1; i++) {
                DataRestoran.namaMenu[i]     = DataRestoran.namaMenu[i + 1];
                DataRestoran.hargaMenu[i]    = DataRestoran.hargaMenu[i + 1];
                DataRestoran.kategoriMenu[i] = DataRestoran.kategoriMenu[i + 1];
            }
            DataRestoran.jumlahMenu--;
            DataRestoran.namaMenu[DataRestoran.jumlahMenu]     = null;
            DataRestoran.hargaMenu[DataRestoran.jumlahMenu]    = 0;
            DataRestoran.kategoriMenu[DataRestoran.jumlahMenu] = null;

            System.out.println("Menu \"" + namaTerpilih + "\" berhasil dihapus!");
        } else {
            System.out.println("Penghapusan dibatalkan. Tidak ada perubahan.");
        }
    }

    // Cari index menu berdasarkan nama (case-insensitive), return -1 jika tidak ada
    private static int cariIndexMenu(String nama) {
        String key = nama.trim().toLowerCase();
        for (int i = 0; i < DataRestoran.jumlahMenu; i++) {
            if (DataRestoran.namaMenu[i].toLowerCase().equals(key)) {
                return i;
            }
        }
        return -1;
    }
}
