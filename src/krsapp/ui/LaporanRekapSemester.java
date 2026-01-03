package krsapp.ui;

import krsapp.dao.KrsDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class LaporanRekapSemester extends JFrame {
 private final JTextField tfSemester = new JTextField("3");
 private final JTextField tfTahunAjaran = new JTextField("2024/2025");

 private final DefaultTableModel model = new DefaultTableModel(
 new Object[]{"NIM", "Nama", "Semester", "Tahun", "Total SKS", "Tanggal"}, 0) {
 @Override public boolean isCellEditable(int r, int c) { return false; }
 };
 private final JTable table = new JTable(model);
 private final KrsDAO dao = new KrsDAO();

 public LaporanRekapSemester() {
 setTitle("Laporan Rekap KRS per Semester");
 setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
 setSize(920, 460);

 JPanel filter = new JPanel(new GridLayout(1, 5, 8, 8));
 filter.setBorder(BorderFactory.createTitledBorder("Filter"));
 filter.add(new JLabel("Semester"));
 filter.add(tfSemester);
 filter.add(new JLabel("Tahun Ajaran"));
 filter.add(tfTahunAjaran);
 JButton btnCari = new JButton("Tampilkan");
 filter.add(btnCari);

 btnCari.addActionListener(e -> loadReport());

 JScrollPane sp = new JScrollPane(table);
 sp.setBorder(BorderFactory.createTitledBorder("Hasil Laporan"));

 JPanel root = new JPanel(new BorderLayout(10, 10));
 root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
 root.add(filter, BorderLayout.NORTH);
 root.add(sp, BorderLayout.CENTER);

 setContentPane(root);
 UIUtil.centerWindow(this);
 }

 private void loadReport() {
 int semester;
 try { semester = Integer.parseInt(tfSemester.getText().trim()); }
 catch (NumberFormatException e) { UIUtil.info(this, "Semester harus angka."); return; }

 String tahun = tfTahunAjaran.getText().trim();

 try {
 List<Object[]> rows = dao.reportRekapSemester(semester, tahun);
 model.setRowCount(0);
 int totalMhs = 0;
 int totalSks = 0;

 for (Object[] r : rows) {
 model.addRow(r);
 totalMhs += 1;
 totalSks += (int) r[4];
 }
 setTitle("Laporan Rekap KRS per Semester (Mahasiswa: " + totalMhs + ", Total SKS: " + totalSks + ")");
 if (rows.isEmpty()) UIUtil.info(this, "Data tidak ditemukan. Pastikan sudah input transaksi KRS.");
 } catch (SQLException e) {
 UIUtil.error(this, "Gagal load laporan.", e);
 }
 }
}
