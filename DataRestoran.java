package com.restoran;

// Penyimpan data menu bersama antara FormRestoran dan PengelolaanRestoran.
// Semua field static agar satu instance dibagi ke seluruh aplikasi.
public class DataRestoran {

    static final int MAX_MENU = 20;
    static String[] namaMenu     = new String[MAX_MENU];
    static int[]    hargaMenu    = new int[MAX_MENU];
    static String[] kategoriMenu = new String[MAX_MENU];
    static int      jumlahMenu   = 0;

    static {
        namaMenu[0] = "Nasi Padang";  hargaMenu[0] = 25000; kategoriMenu[0] = "Makanan";
        namaMenu[1] = "Sate Ayam";    hargaMenu[1] = 22000; kategoriMenu[1] = "Makanan";
        namaMenu[2] = "Soto Betawi";  hargaMenu[2] = 28000; kategoriMenu[2] = "Makanan";
        namaMenu[3] = "Gado-Gado";    hargaMenu[3] = 18000; kategoriMenu[3] = "Makanan";
        namaMenu[4] = "Es Teh Manis"; hargaMenu[4] =  5000; kategoriMenu[4] = "Minuman";
        namaMenu[5] = "Es Jeruk";     hargaMenu[5] =  8000; kategoriMenu[5] = "Minuman";
        namaMenu[6] = "Jus Alpukat";  hargaMenu[6] = 15000; kategoriMenu[6] = "Minuman";
        namaMenu[7] = "Es Cendol";    hargaMenu[7] = 10000; kategoriMenu[7] = "Minuman";
        jumlahMenu = 8;
    }
}
