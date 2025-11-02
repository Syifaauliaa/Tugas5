import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class AplikasiPenghitungKata extends JFrame {
    private JTextArea areaTeks;
    private JLabel lblKata, lblKarakter, lblKalimat, lblParagraf, lblHasilCari;
    private JTextField txtCari;
    private JButton btnHitung, btnCari, btnSimpan, btnHapus;
    
    public AplikasiPenghitungKata() {
        setTitle("Aplikasi Penghitung Kata");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(230, 240, 255));
        setLayout(new BorderLayout(10, 10));
        
        // === AREA TEKS ===
        areaTeks = new JTextArea(10, 50);
        areaTeks.setLineWrap(true);
        areaTeks.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(areaTeks);
        add(scrollPane, BorderLayout.CENTER);
        
        // === PANEL HASIL ===
        JPanel panelHasil = new JPanel(new GridLayout(5, 2, 5, 5));
        panelHasil.setBackground(new Color(230, 240, 255));
        
        lblKata = new JLabel("Jumlah Kata: 0");
        lblKarakter = new JLabel("Jumlah Karakter: 0");
        lblKalimat = new JLabel("Jumlah Kalimat: 0");
        lblParagraf = new JLabel("Jumlah Paragraf: 0");
        lblHasilCari = new JLabel("Jumlah Kemunculan: 0");
        
        txtCari = new JTextField();
        btnCari = new JButton("Cari Kata");
        btnHitung = new JButton("Hitung");
        btnSimpan = new JButton("Simpan ke File");
        btnHapus = new JButton("Hapus");
        
        panelHasil.add(lblKata);
        panelHasil.add(lblKarakter);
        panelHasil.add(lblKalimat);
        panelHasil.add(lblParagraf);
        panelHasil.add(new JLabel("Cari Kata:"));
        panelHasil.add(txtCari);
        panelHasil.add(lblHasilCari);
        
        JPanel panelTombol = new JPanel();
        panelTombol.setBackground(new Color(230, 240, 255));
        panelTombol.add(btnHitung);
        panelTombol.add(btnCari);
        panelTombol.add(btnSimpan);
        panelTombol.add(btnHapus);
        
        add(panelHasil, BorderLayout.SOUTH);
        add(panelTombol, BorderLayout.NORTH);
        
        // === EVENT HANDLER ===
        btnHitung.addActionListener(e -> hitungSemua());
        btnCari.addActionListener(e -> cariKata());
        btnSimpan.addActionListener(e -> simpanKeFile());
        btnHapus.addActionListener(e -> areaTeks.setText(""));
        
        // Hitung otomatis saat mengetik
        areaTeks.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                hitungSemua();
            }
        });
    }
    
    private void hitungSemua() {
        String teks = areaTeks.getText().trim();
        int jumlahKarakter = teks.length();
        int jumlahKata = teks.isEmpty() ? 0 : teks.split("\\s+").length;
        int jumlahKalimat = teks.isEmpty() ? 0 : teks.split("[.!?]+").length;
        int jumlahParagraf = teks.isEmpty() ? 0 : teks.split("\\n+").length;

        lblKarakter.setText("Jumlah Karakter: " + jumlahKarakter);
        lblKata.setText("Jumlah Kata: " + jumlahKata);
        lblKalimat.setText("Jumlah Kalimat: " + jumlahKalimat);
        lblParagraf.setText("Jumlah Paragraf: " + jumlahParagraf);
    }
    
    private void cariKata() {
        String teks = areaTeks.getText().toLowerCase();
        String kataCari = txtCari.getText().toLowerCase().trim();
        if (kataCari.isEmpty()) {
            lblHasilCari.setText("Jumlah Kemunculan: 0");
            return;
        }
        int count = 0;
        for (String word : teks.split("\\s+")) {
            if (word.equals(kataCari)) count++;
        }
        lblHasilCari.setText("Jumlah Kemunculan: " + count);
    }
    
    private void simpanKeFile() {
        try {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                writer.write("Isi teks:\n" + areaTeks.getText() + "\n\n");
                writer.write(lblKata.getText() + "\n");
                writer.write(lblKarakter.getText() + "\n");
                writer.write(lblKalimat.getText() + "\n");
                writer.write(lblParagraf.getText() + "\n");
                writer.close();
                JOptionPane.showMessageDialog(this, "Teks berhasil disimpan!");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + ex.getMessage());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AplikasiPenghitungKata().setVisible(true);
        });
    }
}
