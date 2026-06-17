package com.restoran;

public class DialogStruk {

    private static final int    BIAYA_PELAYANAN = 20000;
    private static final double PERSEN_PAJAK    = 0.10;
    private static final double PERSEN_DISKON   = 0.10;
    private static final int    BATAS_DISKON    = 100000;
    private static final int    BATAS_BOGO      = 50000;

    public static void cetak(ItemPesanan[] pesanan, int jumlahPesanan) {
        System.out.println(buatStruk(pesanan, jumlahPesanan));
    }

    private static String buatStruk(ItemPesanan[] pesanan, int jumlahPesanan) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n==========================================\n");
        sb.append("          RESTORAN NUSANTARA             \n");
        sb.append("     Jl. Merdeka No. 17, Jakarta         \n");
        sb.append("==========================================\n");
        sb.append("             STRUK PESANAN               \n");
        sb.append("==========================================\n\n");

        // Hitung subtotal sambil mencetak setiap item pesanan
        int subtotal = 0;
        for (int i = 0; i < jumlahPesanan; i++) {
            sb.append(formatItem(pesanan[i]));
            subtotal += pesanan[i].getSubtotal();
        }

        sb.append("------------------------------------------\n");
        sb.append(barisRincian("Subtotal", subtotal));

        // Pajak 10% dari subtotal
        int pajak = (int) (subtotal * PERSEN_PAJAK);
        sb.append(barisRincian("Pajak (10%)", pajak));

        // Biaya pelayanan flat
        sb.append(barisRincian("Biaya Pelayanan", BIAYA_PELAYANAN));

        // Diskon 10% jika subtotal melebihi Rp 100.000
        int diskon = 0;
        if (subtotal > BATAS_DISKON) {
            diskon = (int) (subtotal * PERSEN_DISKON);
            if (diskon > 0) {
                sb.append(barisPotongan("Diskon 10%", diskon));
            }
        }

        // BOGO minuman: gratis 1 unit minuman termurah jika subtotal > Rp 50.000
        int    potonganBogo     = 0;
        String namaMinumanBogo  = "";
        if (subtotal > BATAS_BOGO) {
            Menu minumanBogo = null;
            for (int i = 0; i < jumlahPesanan; i++) {
                Menu m = pesanan[i].getMenu();
                if (m.getKategori().equals("Minuman")) {
                    if (minumanBogo == null || m.getHarga() < minumanBogo.getHarga()) {
                        minumanBogo = m;
                    }
                }
            }
            if (minumanBogo != null) {
                potonganBogo    = minumanBogo.getHarga();
                namaMinumanBogo = minumanBogo.getNama();
                sb.append(barisPotongan("BOGO: " + namaMinumanBogo + " (gratis 1)", potonganBogo));
            }
        }

        // Total akhir
        int total = subtotal + pajak + BIAYA_PELAYANAN - diskon - potonganBogo;

        sb.append("==========================================\n");
        sb.append(barisRincian("TOTAL BAYAR", total));
        sb.append("==========================================\n\n");

        // Info promo berdasarkan level subtotal (if – else if – else)
        if (subtotal <= BATAS_BOGO) {
            long sisa = (long) BATAS_BOGO + 1 - subtotal;
            sb.append("Tambah belanja Rp ").append(String.format("%,d", sisa));
            sb.append(" lagi untuk mendapatkan\npromo Beli 1 Gratis 1 minuman!\n\n");
        } else if (subtotal <= BATAS_DISKON) {
            long sisa = (long) BATAS_DISKON + 1 - subtotal;
            sb.append("Selamat! Anda mendapat promo BOGO minuman");
            if (potonganBogo == 0) {
                sb.append(" (tidak ada minuman dalam pesanan)");
            }
            sb.append(".\n");
            sb.append("Tambah Rp ").append(String.format("%,d", sisa));
            sb.append(" lagi untuk mendapatkan diskon 10%!\n\n");
        } else {
            sb.append("Selamat! Anda mendapat diskon 10%");
            if (potonganBogo > 0) {
                sb.append(" dan promo BOGO minuman");
            }
            sb.append("! Terima kasih atas belanja Anda.\n\n");
        }

        sb.append("==========================================\n");
        sb.append("       Terima kasih, sampai jumpa!       \n");
        sb.append("==========================================\n");

        return sb.toString();
    }

    // Format satu baris item: nama, qty × harga, subtotal rata kanan
    private static String formatItem(ItemPesanan item) {
        StringBuilder s = new StringBuilder();
        s.append(item.getMenu().getNama()).append("\n");

        String kiri  = String.format("  %d x Rp %,d", item.getQty(), item.getMenu().getHarga());
        String kanan = String.format("Rp %,d", item.getSubtotal());

        int spasi = 42 - kiri.length() - kanan.length();
        if (spasi < 1) spasi = 1;

        s.append(kiri);
        s.append(String.format("%" + spasi + "s", ""));
        s.append(kanan).append("\n");
        return s.toString();
    }

    // Baris rincian biasa (label rata kiri, nilai rata kanan)
    private static String barisRincian(String label, int nilai) {
        String kanan = String.format("Rp %,d", nilai);
        int spasi = 42 - label.length() - kanan.length();
        if (spasi < 1) spasi = 1;
        return label + String.format("%" + spasi + "s", "") + kanan + "\n";
    }

    // Baris potongan dengan tanda minus
    private static String barisPotongan(String label, int nilai) {
        String kanan = String.format("- Rp %,d", nilai);
        int spasi = 42 - label.length() - kanan.length();
        if (spasi < 1) spasi = 1;
        return label + String.format("%" + spasi + "s", "") + kanan + "\n";
    }
}
