package com.restoran;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    public static void main(String[] args) {

        // pakai look and feel sistem biar tampilannya nyatu sama OS
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // kalau gagal pake yg default aja
            System.out.println("Pake look and feel default");
        }

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                tampilMenuUtama();
            }
        });
    }

    // Buat dan tampilkan jendela menu utama pemilihan
    static void tampilMenuUtama() {
        JFrame frame = new JFrame("Restoran Nusantara");
        frame.setSize(440, 330);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // ===== HEADER =====
        JLabel header = new JLabel("RESTORAN NUSANTARA", JLabel.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(180, 30, 40));
        header.setBorder(BorderFactory.createEmptyBorder(24, 0, 4, 0));

        JLabel sub = new JLabel("Selamat datang! Silakan pilih menu.", JLabel.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(Color.BLACK);

        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.add(header, BorderLayout.NORTH);
        panelHeader.add(sub, BorderLayout.CENTER);
        panelHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        // ===== TOMBOL PILIHAN MENU =====
        JButton btnPelanggan = new JButton("Menu Pelanggan");
        btnPelanggan.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnPelanggan.setBackground(new Color(40, 130, 60));
        btnPelanggan.setForeground(Color.BLACK);
        btnPelanggan.setFocusPainted(false);

        JButton btnPengelolaan = new JButton("Pengelolaan Restoran");
        btnPengelolaan.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnPengelolaan.setBackground(new Color(50, 100, 180));
        btnPengelolaan.setForeground(Color.BLACK);
        btnPengelolaan.setFocusPainted(false);

        // klik Menu Pelanggan -> buka FormRestoran
        btnPelanggan.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                FormRestoran form = new FormRestoran(frame);
                form.setVisible(true);
            }
        });

        // klik Pengelolaan -> buka PengelolaanRestoran (JFrame baru)
        btnPengelolaan.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                PengelolaanRestoran pengelolaan = new PengelolaanRestoran(frame);
                pengelolaan.setVisible(true);
            }
        });

        JPanel panelTombol = new JPanel(new GridLayout(2, 1, 0, 14));
        panelTombol.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));
        panelTombol.add(btnPelanggan);
        panelTombol.add(btnPengelolaan);

        // ===== FOOTER =====
        JLabel footer = new JLabel("Tugas Praktik 1 - Pemrograman Java", JLabel.CENTER);
        footer.setFont(new Font("SansSerif", Font.ITALIC, 11));
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(4, 0, 14, 0));

        frame.add(panelHeader, BorderLayout.NORTH);
        frame.add(panelTombol, BorderLayout.CENTER);
        frame.add(footer, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
}
