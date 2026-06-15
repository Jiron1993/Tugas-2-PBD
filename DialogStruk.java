package com.restoran;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DialogStruk extends JDialog {

    // konstanta-konstanta perhitungan
    private static final int BIAYA_PELAYANAN = 20000;
    private static final double PERSEN_PAJAK = 0.10;
    private static final double PERSEN_DISKON = 0.10;
    private static final int BATAS_DISKON = 100000;
    private static final int BATAS_BOGO = 50000;

    public DialogStruk(JFrame parent, ItemPesanan[] pesanan) {
        super(parent, "Struk Pesanan", true);
        setSize(460, 620);
        setLocationRelativeTo(parent);

        JTextArea areaStruk = new JTextArea();
        areaStruk.setEditable(false);
        areaStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaStruk.setBackground(new Color(255, 255, 250));
        areaStruk.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        areaStruk.setText(buatStruk(pesanan));
        areaStruk.setCaretPosition(0);

        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        JPanel panelTombol = new JPanel();
        panelTombol.add(btnTutup);

        setLayout(new BorderLayout());
        add(new JScrollPane(areaStruk), BorderLayout.CENTER);
        add(panelTombol, BorderLayout.SOUTH);
    }

    // bikin teks struk lengkap
    private String buatStruk(ItemPesanan[] pesanan) {
        StringBuilder sb = new StringBuilder();
        sb.append("==========================================\n");
        sb.append("           RESTORAN NUSANTARA             \n");
        sb.append("       Jl. Merdeka No. 17 Jakarta         \n");
        sb.append("==========================================\n");
        sb.append("              STRUK PESANAN               \n");
        sb.append("==========================================\n");
        sb.append("\n");

        // hitung subtotal sambil tampilkan tiap item
        // tanpa loop, manual per slot
        int subtotal = 0;

        if (pesanan[0] != null) {
            sb.append(formatItem(pesanan[0]));
            subtotal += pesanan[0].getSubtotal();
        }
        if (pesanan[1] != null) {
            sb.append(formatItem(pesanan[1]));
            subtotal += pesanan[1].getSubtotal();
        }
        if (pesanan[2] != null) {
            sb.append(formatItem(pesanan[2]));
            subtotal += pesanan[2].getSubtotal();
        }
        if (pesanan[3] != null) {
            sb.append(formatItem(pesanan[3]));
            subtotal += pesanan[3].getSubtotal();
        }

        sb.append("------------------------------------------\n");
        sb.append(barisRincian("Subtotal", subtotal));

        // hitung pajak 10%
        int pajak = (int) (subtotal * PERSEN_PAJAK);
        sb.append(barisRincian("Pajak (10%)", pajak));

        // biaya pelayanan flat
        sb.append(barisRincian("Biaya Pelayanan", BIAYA_PELAYANAN));

        // ===== STRUKTUR KEPUTUSAN: cek diskon =====
        // diskon 10% kalau subtotal lebih dari 100rb
        int diskon = 0;
        if (subtotal > BATAS_DISKON) {
            diskon = (int) (subtotal * PERSEN_DISKON);
            sb.append(barisPotongan("Diskon (10%)", diskon));
        }

        // ===== STRUKTUR KEPUTUSAN: cek BOGO minuman =====
        // promo beli 1 gratis 1 minuman kalau subtotal > 50rb
        int potonganBogo = hitungBogoMinuman(pesanan, subtotal);
        if (potonganBogo > 0) {
            sb.append(barisPotongan("Promo BOGO Minuman", potonganBogo));
        }

        // total akhir
        int total = subtotal + pajak + BIAYA_PELAYANAN - diskon - potonganBogo;

        sb.append("==========================================\n");
        sb.append(barisRincian("TOTAL BAYAR", total));
        sb.append("==========================================\n");
        sb.append("\n");

        // ===== STRUKTUR KEPUTUSAN: nested if-else if =====
        // kasih info promo berdasarkan kategori subtotal user
        // pake switch case juga buat variasi struktur keputusan
        int kategoriSubtotal = tentukanKategoriSubtotal(subtotal);

        switch (kategoriSubtotal) {
            case 1:
                sb.append("Tambah belanja Rp ").append(formatRp(BATAS_BOGO + 1 - subtotal));
                sb.append(" lagi\nbuat dapet promo BOGO minuman!\n\n");
                break;
            case 2:
                sb.append("Selamat! Kamu dapet promo BOGO minuman.\n");
                sb.append("Tambah Rp ").append(formatRp(BATAS_DISKON + 1 - subtotal));
                sb.append(" lagi buat dapet\ndiskon 10% juga!\n\n");
                break;
            case 3:
                sb.append("Selamat! Kamu dapet diskon 10%\n");
                sb.append("dan promo BOGO minuman :)\n\n");
                break;
            default:
                sb.append("Terima kasih atas pesanannya!\n\n");
                break;
        }

        sb.append("==========================================\n");
        sb.append("       Terima kasih, sampai jumpa!        \n");
        sb.append("==========================================\n");

        return sb.toString();
    }

    // tentukan kategori subtotal buat info promo
    // 1 = belum dapet apa2, 2 = bogo aja, 3 = bogo + diskon
    private int tentukanKategoriSubtotal(int subtotal) {
        if (subtotal <= BATAS_BOGO) {
            return 1;
        } else if (subtotal <= BATAS_DISKON) {
            return 2;
        } else {
            return 3;
        }
    }

    // format 1 baris item pesanan
    private String formatItem(ItemPesanan item) {
        StringBuilder s = new StringBuilder();
        s.append(item.getMenu().getNama()).append("\n");

        String kiri = String.format("  %d x Rp %,d", item.getQty(), item.getMenu().getHarga());
        String kanan = String.format("Rp %,d", item.getSubtotal());

        // hitung spasi biar rapi rata kanan
        int totalWidth = 42;
        int spasi = totalWidth - kiri.length() - kanan.length();
        if (spasi < 1) spasi = 1;

        s.append(kiri);
        // pakai String.format buat repeat spasi tanpa loop
        s.append(String.format("%" + spasi + "s", ""));
        s.append(kanan).append("\n");

        return s.toString();
    }

    // format baris rincian biasa (Subtotal, Pajak, dll)
    private String barisRincian(String label, int nilai) {
        String kanan = String.format("Rp %,d", nilai);
        int totalWidth = 42;
        int spasi = totalWidth - label.length() - kanan.length();
        if (spasi < 1) spasi = 1;
        return label + String.format("%" + spasi + "s", "") + kanan + "\n";
    }

    // format baris potongan (diskon/promo) dgn tanda minus
    private String barisPotongan(String label, int nilai) {
        String kanan = String.format("- Rp %,d", nilai);
        int totalWidth = 42;
        int spasi = totalWidth - label.length() - kanan.length();
        if (spasi < 1) spasi = 1;
        return label + String.format("%" + spasi + "s", "") + kanan + "\n";
    }

    // format angka jadi string Rupiah (cuma angkanya, tanpa Rp)
    private String formatRp(int nilai) {
        return String.format("%,d", nilai);
    }

    // hitung potongan BOGO untuk minuman
    // syarat: subtotal > 50rb DAN ada minuman di pesanan
    private int hitungBogoMinuman(ItemPesanan[] pesanan, int subtotal) {

        // cek syarat subtotal dulu
        if (subtotal <= BATAS_BOGO) {
            return 0;
        }

        // cari minuman pertama di pesanan, manual per slot tanpa loop
        ItemPesanan minumanBogo = null;

        if (pesanan[0] != null && pesanan[0].getMenu().getKategori().equals("Minuman")) {
            minumanBogo = pesanan[0];
        } else if (pesanan[1] != null && pesanan[1].getMenu().getKategori().equals("Minuman")) {
            minumanBogo = pesanan[1];
        } else if (pesanan[2] != null && pesanan[2].getMenu().getKategori().equals("Minuman")) {
            minumanBogo = pesanan[2];
        } else if (pesanan[3] != null && pesanan[3].getMenu().getKategori().equals("Minuman")) {
            minumanBogo = pesanan[3];
        }

        // kalau ga ada minuman, ga ada potongan
        if (minumanBogo == null) {
            return 0;
        }

        // potong harga 1 unit minuman (beli 1 gratis 1)
        return minumanBogo.getMenu().getHarga();
    }
}
