package com.restoran;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Form pengelolaan restoran: tambah, ubah harga, dan hapus menu
public class PengelolaanRestoran extends JFrame {

    // komponen tabel untuk menampilkan daftar menu
    private DefaultTableModel modelTabel;
    private JTable            tabelMenu;

    public PengelolaanRestoran(JFrame parent) {
        setTitle("Pengelolaan Restoran Nusantara");
        setSize(660, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);

        setupTampilan();
    }

    // ============================================================
    // SETUP TAMPILAN JFRAME
    // ============================================================
    private void setupTampilan() {
        setLayout(new BorderLayout(10, 10));

        // ===== HEADER =====
        JLabel header = new JLabel("PENGELOLAAN RESTORAN NUSANTARA", JLabel.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.setForeground(new Color(50, 100, 180));
        header.setBorder(BorderFactory.createEmptyBorder(14, 0, 4, 0));

        JLabel sub = new JLabel("Tambah, ubah harga, atau hapus menu restoran", JLabel.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setForeground(Color.DARK_GRAY);

        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.add(header, BorderLayout.NORTH);
        panelHeader.add(sub, BorderLayout.CENTER);
        panelHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));

        // ===== TABEL DAFTAR MENU =====
        // kolom tabel: No., Nama Menu, Kategori, Harga
        String[] kolomHeader = {"No.", "Nama Menu", "Kategori", "Harga"};
        modelTabel = new DefaultTableModel(kolomHeader, 0) {
            // tabel tidak bisa diedit langsung (harus lewat tombol)
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        tabelMenu = new JTable(modelTabel);
        tabelMenu.setFont(new Font("Monospaced", Font.PLAIN, 13));
        tabelMenu.setRowHeight(26);
        tabelMenu.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelMenu.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabelMenu.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabelMenu.getColumnModel().getColumn(1).setPreferredWidth(210);
        tabelMenu.getColumnModel().getColumn(2).setPreferredWidth(100);
        tabelMenu.getColumnModel().getColumn(3).setPreferredWidth(130);

        refreshTabel(); // isi tabel dari array data

        JScrollPane scrollTabel = new JScrollPane(tabelMenu);
        scrollTabel.setBorder(BorderFactory.createTitledBorder("Daftar Menu  (klik baris untuk memilih)"));
        scrollTabel.setPreferredSize(new Dimension(620, 280));

        // ===== TOMBOL OPERASI =====
        JButton btnTambah = new JButton("+ Tambah Menu");
        btnTambah.setBackground(new Color(40, 130, 60));
        btnTambah.setForeground(Color.WHITE);
        btnTambah.setFocusPainted(false);
        btnTambah.setFont(new Font("SansSerif", Font.BOLD, 12));

        JButton btnUbah = new JButton("Ubah Harga");
        btnUbah.setBackground(new Color(180, 130, 20));
        btnUbah.setForeground(Color.WHITE);
        btnUbah.setFocusPainted(false);
        btnUbah.setFont(new Font("SansSerif", Font.BOLD, 12));

        JButton btnHapus = new JButton("Hapus Menu");
        btnHapus.setBackground(new Color(180, 40, 40));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setFocusPainted(false);
        btnHapus.setFont(new Font("SansSerif", Font.BOLD, 12));

        JButton btnKembali = new JButton("Kembali ke Menu Utama");
        btnKembali.setBackground(new Color(100, 100, 100));
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setFocusPainted(false);

        // event listener tiap tombol
        btnTambah.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                aksiTambahMenu();
            }
        });

        btnUbah.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                aksiUbahHarga();
            }
        });

        btnHapus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                aksiHapusMenu();
            }
        });

        // tutup jendela ini -> menu utama kembali aktif
        btnKembali.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        JPanel panelOps = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        panelOps.add(btnTambah);
        panelOps.add(btnUbah);
        panelOps.add(btnHapus);

        JPanel panelNav = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelNav.add(btnKembali);

        JPanel panelBawah = new JPanel(new GridLayout(2, 1));
        panelBawah.add(panelOps);
        panelBawah.add(panelNav);
        panelBawah.setBorder(BorderFactory.createEmptyBorder(4, 0, 10, 0));

        // ===== FOOTER =====
        JLabel footer = new JLabel("Tugas Praktik 1 - Pemrograman Java", JLabel.CENTER);
        footer.setFont(new Font("SansSerif", Font.ITALIC, 11));
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));

        // susun semua panel ke frame
        add(panelHeader, BorderLayout.NORTH);
        add(scrollTabel, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);
    }

    // ============================================================
    // REFRESH TABEL dari data array bersama (DataRestoran)
    // Dipanggil setiap kali data berubah (tambah/ubah/hapus)
    // ============================================================
    private void refreshTabel() {
        modelTabel.setRowCount(0); // kosongkan baris lama

        // for loop: isi ulang tabel dari array
        for (int i = 0; i < DataRestoran.jumlahMenu; i++) {
            String hargaStr = String.format("Rp %,d", DataRestoran.hargaMenu[i]);
            modelTabel.addRow(new Object[]{(i + 1), DataRestoran.namaMenu[i], DataRestoran.kategoriMenu[i], hargaStr});
        }
    }

    // ============================================================
    // AKSI TAMBAH MENU BARU
    // Input lewat JOptionPane, validasi loop sampai nilai valid
    // ============================================================
    private void aksiTambahMenu() {
        if (DataRestoran.jumlahMenu >= DataRestoran.MAX_MENU) {
            JOptionPane.showMessageDialog(this,
                    "Daftar menu sudah penuh (" + DataRestoran.MAX_MENU + " item).\nHapus menu dulu.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // --- input nama (loop sampai valid & tidak duplikat) ---
        String nama;
        while (true) {
            nama = JOptionPane.showInputDialog(this,
                    "Nama menu baru:", "Tambah Menu", JOptionPane.PLAIN_MESSAGE);
            if (nama == null) return;          // user tekan Cancel
            nama = nama.trim();
            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Nama menu tidak boleh kosong!", "Input Tidak Valid",
                        JOptionPane.WARNING_MESSAGE);
            } else if (cariIndexMenu(nama) != -1) {
                JOptionPane.showMessageDialog(this,
                        "Menu \"" + nama + "\" sudah ada. Gunakan nama lain.",
                        "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
            } else {
                break; // nama valid
            }
        }

        // --- input harga (loop sampai angka > 0) ---
        int harga = 0;
        while (true) {
            String hargaStr = JOptionPane.showInputDialog(this,
                    "Harga menu (Rp):", "Tambah Menu", JOptionPane.PLAIN_MESSAGE);
            if (hargaStr == null) return;      // user tekan Cancel
            try {
                harga = Integer.parseInt(hargaStr.trim());
                if (harga > 0) break;
                JOptionPane.showMessageDialog(this,
                        "Harga harus lebih dari 0!", "Input Tidak Valid",
                        JOptionPane.WARNING_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Harga harus berupa angka!", "Input Tidak Valid",
                        JOptionPane.WARNING_MESSAGE);
            }
        }

        // --- pilih kategori (Makanan / Minuman) ---
        String[] opsiKategori = {"Makanan", "Minuman"};
        int pilihanKat = JOptionPane.showOptionDialog(
                this, "Pilih kategori menu:", "Tambah Menu",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, opsiKategori, opsiKategori[0]);
        if (pilihanKat == JOptionPane.CLOSED_OPTION) return; // user tutup dialog
        String kategori = opsiKategori[pilihanKat];

        // --- konfirmasi sebelum menyimpan (tombol Ya / Tidak) ---
        Object[] tombol = {"Ya", "Tidak"};
        int konfirmasi = JOptionPane.showOptionDialog(
                this,
                "Konfirmasi tambah menu baru:\n" +
                "  Nama     : " + nama + "\n" +
                "  Harga    : Rp " + String.format("%,d", harga) + "\n" +
                "  Kategori : " + kategori,
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, tombol, tombol[0]);

        if (konfirmasi == 0) { // user pilih "Ya"
            DataRestoran.namaMenu[DataRestoran.jumlahMenu]     = nama;
            DataRestoran.hargaMenu[DataRestoran.jumlahMenu]    = harga;
            DataRestoran.kategoriMenu[DataRestoran.jumlahMenu] = kategori;
            DataRestoran.jumlahMenu++;
            refreshTabel();
            JOptionPane.showMessageDialog(this,
                    "Menu \"" + nama + "\" berhasil ditambahkan!",
                    "Berhasil", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Tambah menu dibatalkan. Tidak ada perubahan.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ============================================================
    // AKSI UBAH HARGA MENU
    // User klik baris di tabel -> input harga baru -> konfirmasi
    // ============================================================
    private void aksiUbahHarga() {
        int idx = tabelMenu.getSelectedRow();

        // if: pastikan ada baris yang dipilih dulu
        if (idx == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih menu yang ingin diubah harganya terlebih dahulu.\n" +
                    "(Klik salah satu baris di tabel)",
                    "Belum Ada Pilihan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String namaTerpilih = DataRestoran.namaMenu[idx];
        int    hargaLama    = DataRestoran.hargaMenu[idx];

        // --- input harga baru (loop sampai angka > 0) ---
        int hargaBaru = 0;
        while (true) {
            String hargaStr = JOptionPane.showInputDialog(this,
                    "Menu terpilih : " + namaTerpilih + "\n" +
                    "Harga lama    : Rp " + String.format("%,d", hargaLama) + "\n\n" +
                    "Masukkan harga baru (Rp):",
                    "Ubah Harga Menu", JOptionPane.PLAIN_MESSAGE);
            if (hargaStr == null) return;      // user tekan Cancel
            try {
                hargaBaru = Integer.parseInt(hargaStr.trim());
                if (hargaBaru > 0) break;
                JOptionPane.showMessageDialog(this,
                        "Harga baru harus lebih dari 0!", "Input Tidak Valid",
                        JOptionPane.WARNING_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Harga harus berupa angka!", "Input Tidak Valid",
                        JOptionPane.WARNING_MESSAGE);
            }
        }

        // --- konfirmasi perubahan (tombol Ya / Tidak) ---
        Object[] tombol = {"Ya", "Tidak"};
        int konfirmasi = JOptionPane.showOptionDialog(
                this,
                "Konfirmasi ubah harga:\n" +
                "  Menu       : " + namaTerpilih + "\n" +
                "  Harga lama : Rp " + String.format("%,d", hargaLama) + "\n" +
                "  Harga baru : Rp " + String.format("%,d", hargaBaru),
                "Konfirmasi Ubah Harga",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, tombol, tombol[0]);

        if (konfirmasi == 0) { // user pilih "Ya"
            DataRestoran.hargaMenu[idx] = hargaBaru;
            refreshTabel();
            JOptionPane.showMessageDialog(this,
                    "Harga \"" + namaTerpilih + "\" berhasil diubah!",
                    "Berhasil", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Perubahan harga dibatalkan. Tidak ada perubahan.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ============================================================
    // AKSI HAPUS MENU
    // User klik baris di tabel -> konfirmasi -> geser array
    // ============================================================
    private void aksiHapusMenu() {
        // if: minimal 1 menu harus tetap ada
        if (DataRestoran.jumlahMenu <= 1) {
            JOptionPane.showMessageDialog(this,
                    "Minimal harus ada 1 menu. Tidak bisa dihapus semua.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idx = tabelMenu.getSelectedRow();

        // if: pastikan ada baris yang dipilih dulu
        if (idx == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih menu yang ingin dihapus terlebih dahulu.\n" +
                    "(Klik salah satu baris di tabel)",
                    "Belum Ada Pilihan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String namaTerpilih     = DataRestoran.namaMenu[idx];
        int    hargaTerpilih    = DataRestoran.hargaMenu[idx];
        String kategoriTerpilih = DataRestoran.kategoriMenu[idx];

        // --- konfirmasi penghapusan (tombol Ya / Tidak) ---
        Object[] tombol = {"Ya", "Tidak"};
        int konfirmasi = JOptionPane.showOptionDialog(
                this,
                "Konfirmasi hapus menu:\n" +
                "  Nama     : " + namaTerpilih + "\n" +
                "  Harga    : Rp " + String.format("%,d", hargaTerpilih) + "\n" +
                "  Kategori : " + kategoriTerpilih + "\n\n" +
                "Apakah Anda yakin ingin menghapus menu ini?",
                "Konfirmasi Hapus Menu",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                null, tombol, tombol[1]); // default ke "Tidak" agar aman

        if (konfirmasi == 0) { // user pilih "Ya"
            // for loop: geser elemen array ke kiri untuk mengisi slot yang dihapus
            for (int i = idx; i < DataRestoran.jumlahMenu - 1; i++) {
                DataRestoran.namaMenu[i]     = DataRestoran.namaMenu[i + 1];
                DataRestoran.hargaMenu[i]    = DataRestoran.hargaMenu[i + 1];
                DataRestoran.kategoriMenu[i] = DataRestoran.kategoriMenu[i + 1];
            }
            // bersihkan slot terakhir
            DataRestoran.jumlahMenu--;
            DataRestoran.namaMenu[DataRestoran.jumlahMenu]     = null;
            DataRestoran.hargaMenu[DataRestoran.jumlahMenu]    = 0;
            DataRestoran.kategoriMenu[DataRestoran.jumlahMenu] = null;

            refreshTabel();
            JOptionPane.showMessageDialog(this,
                    "Menu \"" + namaTerpilih + "\" berhasil dihapus!",
                    "Berhasil", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Penghapusan dibatalkan. Tidak ada perubahan.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ============================================================
    // CARI INDEX MENU BERDASARKAN NAMA (case-insensitive)
    // Return index jika ditemukan, -1 jika tidak ada
    // ============================================================
    private int cariIndexMenu(String nama) {
        String key = nama.trim().toLowerCase();
        // for loop: bandingkan nama satu per satu
        for (int i = 0; i < DataRestoran.jumlahMenu; i++) {
            if (DataRestoran.namaMenu[i].toLowerCase().equals(key)) return i;
        }
        return -1;
    }
}
