package krsapp.ui;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

 public MainMenu() {
 setTitle("KRSApp - Main Menu");
 setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
 setSize(520, 260);

 JPanel root = new JPanel(new BorderLayout(12, 12));
 root.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

 JLabel title = new JLabel("Aplikasi Pengelolaan KRS", SwingConstants.CENTER);
 title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));

 JPanel grid = new JPanel(new GridLayout(2, 3, 10, 10));

 JButton btnMahasiswa = new JButton("CRUD Mahasiswa");
 JButton btnMk = new JButton("CRUD Mata Kuliah");
 JButton btnKrs = new JButton("Transaksi KRS");
 JButton btnLapMhs = new JButton("Laporan KRS/Mahasiswa");
 JButton btnLapSem = new JButton("Laporan Rekap Semester");
 JButton btnExit = new JButton("Keluar");

 grid.add(btnMahasiswa);
 grid.add(btnMk);
 grid.add(btnKrs);
 grid.add(btnLapMhs);
 grid.add(btnLapSem);
 grid.add(btnExit);

 btnMahasiswa.addActionListener(e -> new FormMahasiswa().setVisible(true));
 btnMk.addActionListener(e -> new FormMataKuliah().setVisible(true));
 btnKrs.addActionListener(e -> new FormKRS().setVisible(true));
 btnLapMhs.addActionListener(e -> new LaporanKrsPerMahasiswa().setVisible(true));
 btnLapSem.addActionListener(e -> new LaporanRekapSemester().setVisible(true));
 btnExit.addActionListener(e -> dispose());

 root.add(title, BorderLayout.NORTH);
 root.add(grid, BorderLayout.CENTER);

 setContentPane(root);
 UIUtil.centerWindow(this);
 }
}
