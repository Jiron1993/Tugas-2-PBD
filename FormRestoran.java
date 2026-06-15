package com.restoran;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormRestoran extends JFrame {

    private JFrame frameUtama;

    // array daftar menu (sesuai instruksi tugas wajib pakai array)
    private Menu[] daftarMenu;

    // input form pesanan, max 4 menu
    private JTextField[] inputNama;
    private JSpinner[] inputQty;

    // area teks daftar menu di kiri
    private JTextArea areaMenu;

    public FormRestoran(JFrame frameUtama) {
        this.frameUtama = frameUtama;
        setTitle("Restoran Nusantara - Aplikasi Pemesanan");
        setSize(820, 560);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        siapkanMenu();
        setupTampilan();
    }

    // bangun daftarMenu dari data bersama (DataRestoran) saat form dibuka
    private void siapkanMenu() {
        daftarMenu = new Menu[DataRestoran.jumlahMenu];
        for (int i = 0; i < DataRestoran.jumlahMenu; i++) {
            daftarMenu[i] = new Menu(DataRestoran.namaMenu[i], DataRestoran.hargaMenu[i], DataRestoran.kategoriMenu[i]);
        }
    }

    private void setupTampilan() {
        setLayout(new BorderLayout(10, 10));

        // ===== HEADER =====
        JLabel header = new JLabel("RESTORAN NUSANTARA", JLabel.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(180, 30, 40));
        header.setBorder(BorderFactory.createEmptyBorder(12, 0, 8, 0));

        JLabel sub = new JLabel("Aplikasi Pemesanan Sederhana", JLabel.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(Color.DARK_GRAY);

        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.add(header, BorderLayout.NORTH);
        panelHeader.add(sub, BorderLayout.CENTER);
        panelHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        // ===== PANEL KIRI: DAFTAR MENU =====
        JPanel panelKiri = new JPanel(new BorderLayout());
        panelKiri.setBorder(BorderFactory.createTitledBorder("Daftar Menu"));

        areaMenu = new JTextArea();
        areaMenu.setEditable(false);
        areaMenu.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaMenu.setBackground(new Color(252, 252, 245));
        areaMenu.setText(buatTeksMenu());

        JScrollPane scroll = new JScrollPane(areaMenu);
        scroll.setPreferredSize(new Dimension(400, 450));
        panelKiri.add(scroll, BorderLayout.CENTER);

        // ===== PANEL KANAN: FORM PEMESANAN =====
        JPanel panelKanan = new JPanel(new GridBagLayout());
        panelKanan.setBorder(BorderFactory.createTitledBorder("Form Pemesanan (Maksimal 4 Menu)"));
        panelKanan.setPreferredSize(new Dimension(370, 450));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        inputNama = new JTextField[4];
        inputQty = new JSpinner[4];

        // bikin 4 baris input pesanan secara manual (sesuai instruksi tanpa loop)
        // baris 1
        gbc.gridx = 0; gbc.gridy = 0;
        panelKanan.add(new JLabel("Pesanan 1:"), gbc);
        gbc.gridx = 1;
        inputNama[0] = new JTextField(14);
        panelKanan.add(inputNama[0], gbc);
        gbc.gridx = 2;
        panelKanan.add(new JLabel("Jumlah:"), gbc);
        gbc.gridx = 3;
        inputQty[0] = new JSpinner(new SpinnerNumberModel(0, 0, 99, 1));
        ((JSpinner.DefaultEditor) inputQty[0].getEditor()).getTextField().setColumns(3);
        panelKanan.add(inputQty[0], gbc);

        // baris 2
        gbc.gridx = 0; gbc.gridy = 1;
        panelKanan.add(new JLabel("Pesanan 2:"), gbc);
        gbc.gridx = 1;
        inputNama[1] = new JTextField(14);
        panelKanan.add(inputNama[1], gbc);
        gbc.gridx = 2;
        panelKanan.add(new JLabel("Jumlah:"), gbc);
        gbc.gridx = 3;
        inputQty[1] = new JSpinner(new SpinnerNumberModel(0, 0, 99, 1));
        ((JSpinner.DefaultEditor) inputQty[1].getEditor()).getTextField().setColumns(3);
        panelKanan.add(inputQty[1], gbc);

        // baris 3
        gbc.gridx = 0; gbc.gridy = 2;
        panelKanan.add(new JLabel("Pesanan 3:"), gbc);
        gbc.gridx = 1;
        inputNama[2] = new JTextField(14);
        panelKanan.add(inputNama[2], gbc);
        gbc.gridx = 2;
        panelKanan.add(new JLabel("Jumlah:"), gbc);
        gbc.gridx = 3;
        inputQty[2] = new JSpinner(new SpinnerNumberModel(0, 0, 99, 1));
        ((JSpinner.DefaultEditor) inputQty[2].getEditor()).getTextField().setColumns(3);
        panelKanan.add(inputQty[2], gbc);

        // baris 4
        gbc.gridx = 0; gbc.gridy = 3;
        panelKanan.add(new JLabel("Pesanan 4:"), gbc);
        gbc.gridx = 1;
        inputNama[3] = new JTextField(14);
        panelKanan.add(inputNama[3], gbc);
        gbc.gridx = 2;
        panelKanan.add(new JLabel("Jumlah:"), gbc);
        gbc.gridx = 3;
        inputQty[3] = new JSpinner(new SpinnerNumberModel(0, 0, 99, 1));
        ((JSpinner.DefaultEditor) inputQty[3].getEditor()).getTextField().setColumns(3);
        panelKanan.add(inputQty[3], gbc);

        // info kecil
        JLabel info = new JLabel("<html><i>* Ketik nama menu sesuai daftar di samping</i></html>");
        info.setFont(new Font("SansSerif", Font.PLAIN, 11));
        info.setForeground(Color.GRAY);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 4;
        panelKanan.add(info, gbc);

        // tombol-tombol
        JButton btnHitung = new JButton("Hitung & Cetak Struk");
        btnHitung.setBackground(new Color(40, 130, 60));
        btnHitung.setForeground(Color.WHITE);
        btnHitung.setFocusPainted(false);

        JButton btnReset = new JButton("Reset");
        btnReset.setBackground(new Color(180, 180, 180));
        btnReset.setFocusPainted(false);

        JButton btnKembali = new JButton("Kembali ke Halaman Utama");
        btnKembali.setBackground(new Color(180, 30, 40));
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setFocusPainted(false);

        btnHitung.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                prosesHitung();
            }
        });

        btnReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resetForm();
            }
        });

        btnKembali.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                frameUtama.setVisible(true);
            }
        });

        JPanel panelAksi = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        panelAksi.add(btnHitung);
        panelAksi.add(btnReset);

        JPanel panelNav = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        panelNav.add(btnKembali);

        JPanel panelTombol = new JPanel(new GridLayout(2, 1, 0, 4));
        panelTombol.add(panelAksi);
        panelTombol.add(panelNav);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelKanan.add(panelTombol, gbc);

        // ===== FOOTER =====
        JLabel footer = new JLabel("Tugas Praktik 1 - Pemrograman Java", JLabel.CENTER);
        footer.setFont(new Font("SansSerif", Font.ITALIC, 11));
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(5, 0, 8, 0));

        // gabungin semua panel
        add(panelHeader, BorderLayout.NORTH);
        add(panelKiri, BorderLayout.CENTER);
        add(panelKanan, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);
    }

    // bikin teks daftar menu dikelompokkan per kategori dari daftarMenu terkini
    private String buatTeksMenu() {
        String hasil = "";
        hasil += "=========================================\n";
        hasil += "             MENU MAKANAN                \n";
        hasil += "=========================================\n";
        for (int i = 0; i < daftarMenu.length; i++) {
            if (daftarMenu[i].getKategori().equals("Makanan")) {
                hasil += String.format(" %-22s Rp %,8d\n", daftarMenu[i].getNama(), daftarMenu[i].getHarga());
            }
        }
        hasil += "\n";
        hasil += "=========================================\n";
        hasil += "             MENU MINUMAN                \n";
        hasil += "=========================================\n";
        for (int i = 0; i < daftarMenu.length; i++) {
            if (daftarMenu[i].getKategori().equals("Minuman")) {
                hasil += String.format(" %-22s Rp %,8d\n", daftarMenu[i].getNama(), daftarMenu[i].getHarga());
            }
        }
        hasil += "\n";
        hasil += "-----------------------------------------\n";
        hasil += " PROMO:\n";
        hasil += " - Diskon 10% kalau total > Rp 100.000\n";
        hasil += " - Beli 1 Gratis 1 untuk minuman\n";
        hasil += "   kalau total > Rp 50.000\n";
        hasil += "-----------------------------------------\n";
        hasil += " Pajak 10%, Biaya pelayanan Rp 20.000\n";
        return hasil;
    }

    // cari objek menu berdasarkan nama yg diketik user
    private Menu cariMenu(String nama) {
        String key = nama.trim().toLowerCase();
        if (key.isEmpty()) {
            return null;
        }
        for (int i = 0; i < daftarMenu.length; i++) {
            if (daftarMenu[i].getNama().toLowerCase().equals(key)) return daftarMenu[i];
        }
        return null;
    }

    // proses hitung total dan tampilkan struk
    private void prosesHitung() {
        ItemPesanan[] pesanan = new ItemPesanan[4];

        // ambil input slot 1
        pesanan[0] = ambilPesanan(0);
        if (gagalProses(pesanan[0], 0)) return;

        // ambil input slot 2
        pesanan[1] = ambilPesanan(1);
        if (gagalProses(pesanan[1], 1)) return;

        // ambil input slot 3
        pesanan[2] = ambilPesanan(2);
        if (gagalProses(pesanan[2], 2)) return;

        // ambil input slot 4
        pesanan[3] = ambilPesanan(3);
        if (gagalProses(pesanan[3], 3)) return;

        // cek minimal ada 1 pesanan yg valid
        if (pesanan[0] == null && pesanan[1] == null
                && pesanan[2] == null && pesanan[3] == null) {
            JOptionPane.showMessageDialog(this,
                    "Belum ada pesanan! Silakan isi minimal satu menu.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // tampilkan dialog struk
        DialogStruk struk = new DialogStruk(this, pesanan);
        struk.setVisible(true);
    }

    // helper: ambil 1 pesanan dari index slot
    private ItemPesanan ambilPesanan(int idx) {
        String nama = inputNama[idx].getText();
        int qty = (Integer) inputQty[idx].getValue();

        // skip kalau kosong atau qty 0
        if (nama.trim().isEmpty() || qty == 0) {
            return null;
        }

        Menu m = cariMenu(nama);
        if (m == null) {
            // ditandai dgn ItemPesanan ber-menu null biar gampang ditangkap
            return new ItemPesanan(null, qty);
        }

        return new ItemPesanan(m, qty);
    }

    // cek apakah hasil ambil pesanan gagal (menu tidak ditemukan)
    private boolean gagalProses(ItemPesanan ip, int idx) {
        if (ip == null) return false;
        if (ip.getMenu() == null) {
            JOptionPane.showMessageDialog(this,
                    "Menu '" + inputNama[idx].getText() + "' tidak ada di daftar!\n"
                            + "Silakan cek daftar menu di sebelah kiri.",
                    "Menu Tidak Ditemukan", JOptionPane.ERROR_MESSAGE);
            return true;
        }
        return false;
    }

    // reset semua input form
    private void resetForm() {
        inputNama[0].setText("");
        inputNama[1].setText("");
        inputNama[2].setText("");
        inputNama[3].setText("");
        inputQty[0].setValue(0);
        inputQty[1].setValue(0);
        inputQty[2].setValue(0);
        inputQty[3].setValue(0);
    }
}
