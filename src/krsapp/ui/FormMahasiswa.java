package krsapp.ui;

import krsapp.dao.MahasiswaDAO;
import krsapp.model.Mahasiswa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class FormMahasiswa extends JFrame {
 private final JTextField tfNim = new JTextField();
 private final JTextField tfNama = new JTextField();
 private final JTextField tfProdi = new JTextField();
 private final JTextField tfAngkatan = new JTextField();
 private final JTextField tfNoHp = new JTextField();
 private final JTextField tfAlamat = new JTextField();

 private final DefaultTableModel model = new DefaultTableModel(
 new Object[]{"NIM", "Nama", "Prodi", "Angkatan", "No HP", "Alamat"}, 0) {
 @Override public boolean isCellEditable(int r, int c) { return false; }
 };
 private final JTable table = new JTable(model);

 private final MahasiswaDAO dao = new MahasiswaDAO();

 public FormMahasiswa() {
 setTitle("CRUD Mahasiswa");
 setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
 setSize(860, 420);

 JPanel form = new JPanel(new GridLayout(6, 2, 8, 8));
 form.add(new JLabel("NIM")); form.add(tfNim);
 form.add(new JLabel("Nama")); form.add(tfNama);
 form.add(new JLabel("Prodi")); form.add(tfProdi);
 form.add(new JLabel("Angkatan")); form.add(tfAngkatan);
 form.add(new JLabel("No HP")); form.add(tfNoHp);
 form.add(new JLabel("Alamat")); form.add(tfAlamat);

 JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
 JButton btnSimpan = new JButton("Simpan");
 JButton btnUbah = new JButton("Ubah");
 JButton btnHapus = new JButton("Hapus");
 JButton btnReset = new JButton("Reset");
 JButton btnRefresh = new JButton("Refresh");

 buttons.add(btnSimpan);
 buttons.add(btnUbah);
 buttons.add(btnHapus);
 buttons.add(btnReset);
 buttons.add(btnRefresh);

 btnSimpan.addActionListener(e -> onSimpan());
 btnUbah.addActionListener(e -> onUbah());
 btnHapus.addActionListener(e -> onHapus());
 btnReset.addActionListener(e -> resetForm());
 btnRefresh.addActionListener(e -> loadData());

 table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
 table.getSelectionModel().addListSelectionListener(e -> {
 if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
 int r = table.getSelectedRow();
 tfNim.setText(model.getValueAt(r, 0).toString());
 tfNama.setText(model.getValueAt(r, 1).toString());
 tfProdi.setText(model.getValueAt(r, 2).toString());
 tfAngkatan.setText(model.getValueAt(r, 3).toString());
 tfNoHp.setText(model.getValueAt(r, 4) == null ? "" : model.getValueAt(r, 4).toString());
 tfAlamat.setText(model.getValueAt(r, 5) == null ? "" : model.getValueAt(r, 5).toString());
 tfNim.setEnabled(false);
 }
 });

 JPanel left = new JPanel(new BorderLayout(8, 8));
 left.setBorder(BorderFactory.createTitledBorder("Form Mahasiswa"));
 left.add(form, BorderLayout.CENTER);
 left.add(buttons, BorderLayout.SOUTH);

 JScrollPane sp = new JScrollPane(table);
 sp.setBorder(BorderFactory.createTitledBorder("Daftar Mahasiswa"));

 JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, sp);
 split.setResizeWeight(0.45);

 setContentPane(split);
 UIUtil.centerWindow(this);
 loadData();
 }

 private void onSimpan() {
 try {
 Mahasiswa m = readForm(true);
 dao.insert(m);
 UIUtil.info(this, "Data mahasiswa berhasil disimpan.");
 resetForm();
 loadData();
 } catch (Exception e) {
 UIUtil.error(this, "Gagal simpan.", e);
 }
 }

 private void onUbah() {
 try {
 Mahasiswa m = readForm(false);
 dao.update(m);
 UIUtil.info(this, "Data mahasiswa berhasil diubah.");
 resetForm();
 loadData();
 } catch (Exception e) {
 UIUtil.error(this, "Gagal ubah.", e);
 }
 }

 private void onHapus() {
 String nim = tfNim.getText().trim();
 if (nim.isEmpty()) { UIUtil.info(this, "Pilih data dulu."); return; }
 if (!UIUtil.confirm(this, "Hapus mahasiswa NIM " + nim + "?")) return;

 try {
 dao.deleteByNim(nim);
 UIUtil.info(this, "Data mahasiswa berhasil dihapus.");
 resetForm();
 loadData();
 } catch (SQLException e) {
 UIUtil.error(this, "Gagal hapus (pastikan tidak dipakai di transaksi KRS).", e);
 }
 }

 private Mahasiswa readForm(boolean requireNimEditable) {
 String nim = tfNim.getText().trim();
 String nama = tfNama.getText().trim();
 String prodi = tfProdi.getText().trim();
 String angkatanStr = tfAngkatan.getText().trim();

 if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || angkatanStr.isEmpty()) {
 throw new IllegalArgumentException("NIM, Nama, Prodi, Angkatan wajib diisi.");
 }
 if (requireNimEditable && !tfNim.isEnabled()) {
 throw new IllegalStateException("Klik Reset dulu jika ingin input NIM baru.");
 }

 int angkatan;
 try { angkatan = Integer.parseInt(angkatanStr); }
 catch (NumberFormatException e) { throw new IllegalArgumentException("Angkatan harus angka."); }

 return new Mahasiswa(nim, nama, prodi, angkatan, tfNoHp.getText().trim(), tfAlamat.getText().trim());
 }

 private void resetForm() {
 tfNim.setText("");
 tfNama.setText("");
 tfProdi.setText("");
 tfAngkatan.setText("");
 tfNoHp.setText("");
 tfAlamat.setText("");
 tfNim.setEnabled(true);
 table.clearSelection();
 }

 private void loadData() {
 try {
 List<Mahasiswa> list = dao.findAll();
 model.setRowCount(0);
 for (Mahasiswa m : list) {
 model.addRow(new Object[]{m.getNim(), m.getNama(), m.getProdi(), m.getAngkatan(), m.getNoHp(), m.getAlamat()});
 }
 } catch (SQLException e) {
 UIUtil.error(this, "Gagal load data.", e);
 }
 }
}
