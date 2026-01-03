package krsapp.ui;

import krsapp.dao.KrsDAO;
import krsapp.dao.MahasiswaDAO;
import krsapp.dao.MataKuliahDAO;
import krsapp.model.Mahasiswa;
import krsapp.model.MataKuliah;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public class FormKRS extends JFrame {
 private final JComboBox<String> cbMahasiswa = new JComboBox<>();
 private final JTextField tfSemester = new JTextField("3");
 private final JTextField tfTahunAjaran = new JTextField("2024/2025");

 private final DefaultTableModel modelMk = new DefaultTableModel(
 new Object[]{"Kode MK", "Nama MK", "SKS"}, 0) {
 @Override public boolean isCellEditable(int r, int c) { return false; }
 };
 private final JTable tableMk = new JTable(modelMk);

 private final DefaultTableModel modelCart = new DefaultTableModel(
 new Object[]{"Kode MK", "Nama MK", "SKS"}, 0) {
 @Override public boolean isCellEditable(int r, int c) { return false; }
 };
 private final JTable tableCart = new JTable(modelCart);

 private final MahasiswaDAO mhsDao = new MahasiswaDAO();
 private final MataKuliahDAO mkDao = new MataKuliahDAO();
 private final KrsDAO krsDao = new KrsDAO();

 private final Map<String, MataKuliah> cart = new LinkedHashMap<>();

 public FormKRS() {
 setTitle("Transaksi KRS");
 setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
 setSize(980, 520);

 JPanel top = new JPanel(new GridLayout(2, 4, 8, 8));
 top.setBorder(BorderFactory.createTitledBorder("Data KRS"));
 top.add(new JLabel("Mahasiswa"));
 top.add(cbMahasiswa);
 top.add(new JLabel("Semester"));
 top.add(tfSemester);
 top.add(new JLabel("Tahun Ajaran"));
 top.add(tfTahunAjaran);
 JButton btnReload = new JButton("Reload Data");
 top.add(new JLabel(""));
 top.add(btnReload);

 btnReload.addActionListener(e -> {
 loadMahasiswa();
 loadMataKuliah();
 UIUtil.info(this, "Data direfresh.");
 });

 JPanel center = new JPanel(new GridLayout(1, 2, 10, 10));
 JScrollPane spMk = new JScrollPane(tableMk);
 spMk.setBorder(BorderFactory.createTitledBorder("Daftar Mata Kuliah"));
 JScrollPane spCart = new JScrollPane(tableCart);
 spCart.setBorder(BorderFactory.createTitledBorder("Keranjang KRS"));
 center.add(spMk);
 center.add(spCart);

 JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
 JButton btnTambah = new JButton("Tambah MK >>");
 JButton btnHapus = new JButton("Hapus dari Keranjang");
 JButton btnSimpan = new JButton("Simpan KRS");
 JButton btnClear = new JButton("Reset Keranjang");

 actions.add(btnTambah);
 actions.add(btnHapus);
 actions.add(btnSimpan);
 actions.add(btnClear);

 btnTambah.addActionListener(e -> addSelectedMk());
 btnHapus.addActionListener(e -> removeSelectedCart());
 btnClear.addActionListener(e -> clearCart());
 btnSimpan.addActionListener(e -> saveKrs());

 JPanel root = new JPanel(new BorderLayout(10, 10));
 root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
 root.add(top, BorderLayout.NORTH);
 root.add(center, BorderLayout.CENTER);
 root.add(actions, BorderLayout.SOUTH);

 setContentPane(root);
 UIUtil.centerWindow(this);

 loadMahasiswa();
 loadMataKuliah();
 }

 private void loadMahasiswa() {
 cbMahasiswa.removeAllItems();
 try {
 for (Mahasiswa m : mhsDao.findAll()) {
 cbMahasiswa.addItem(m.getNim() + " - " + m.getNama());
 }
 } catch (SQLException e) {
 UIUtil.error(this, "Gagal load mahasiswa.", e);
 }
 }

 private void loadMataKuliah() {
 modelMk.setRowCount(0);
 try {
 for (MataKuliah mk : mkDao.findAll()) {
 modelMk.addRow(new Object[]{mk.getKodeMk(), mk.getNamaMk(), mk.getSks()});
 }
 } catch (SQLException e) {
 UIUtil.error(this, "Gagal load mata kuliah.", e);
 }
 }

 private void addSelectedMk() {
 int r = tableMk.getSelectedRow();
 if (r < 0) { UIUtil.info(this, "Pilih mata kuliah dulu."); return; }
 String kode = modelMk.getValueAt(r, 0).toString();
 String nama = modelMk.getValueAt(r, 1).toString();
 int sks = Integer.parseInt(modelMk.getValueAt(r, 2).toString());

 if (cart.containsKey(kode)) {
 UIUtil.info(this, "Mata kuliah sudah ada di keranjang.");
 return;
 }

 cart.put(kode, new MataKuliah(kode, nama, sks, 0, null));
 refreshCartTable();
 }

 private void removeSelectedCart() {
 int r = tableCart.getSelectedRow();
 if (r < 0) { UIUtil.info(this, "Pilih item di keranjang dulu."); return; }
 String kode = modelCart.getValueAt(r, 0).toString();
 cart.remove(kode);
 refreshCartTable();
 }

 private void clearCart() {
 cart.clear();
 refreshCartTable();
 }

 private void refreshCartTable() {
 modelCart.setRowCount(0);
 int total = 0;
 for (MataKuliah mk : cart.values()) {
 modelCart.addRow(new Object[]{mk.getKodeMk(), mk.getNamaMk(), mk.getSks()});
 total += mk.getSks();
 }
 setTitle("Transaksi KRS (Total SKS: " + total + ")");
 }

 private void saveKrs() {
 if (cbMahasiswa.getSelectedItem() == null) {
 UIUtil.info(this, "Mahasiswa belum ada. Isi data mahasiswa dulu.");
 return;
 }
 if (cart.isEmpty()) {
 UIUtil.info(this, "Keranjang kosong. Tambah mata kuliah dulu.");
 return;
 }

 String selected = cbMahasiswa.getSelectedItem().toString();
 String nim = selected.split(" - ")[0].trim();

 int semester;
 try { semester = Integer.parseInt(tfSemester.getText().trim()); }
 catch (NumberFormatException e) { UIUtil.info(this, "Semester harus angka."); return; }

 String tahun = tfTahunAjaran.getText().trim();
 if (tahun.isEmpty() || !tahun.contains("/")) {
 UIUtil.info(this, "Tahun ajaran harus format seperti 2024/2025.");
 return;
 }

 if (!UIUtil.confirm(this, "Simpan KRS untuk " + nim + " semester " + semester + " (" + tahun + ")?")) return;

 try {
 Integer existing = krsDao.findHeaderId(nim, semester, tahun);
 int idKrs = (existing != null) ? existing : krsDao.createHeader(nim, semester, tahun, LocalDate.now());

 for (MataKuliah mk : cart.values()) {
 krsDao.addDetail(idKrs, mk.getKodeMk(), mk.getSks());
 }
 krsDao.updateTotalSks(idKrs);

 UIUtil.info(this, "KRS berhasil disimpan. ID KRS: " + idKrs);
 clearCart();
 } catch (SQLException e) {
 UIUtil.error(this, "Gagal simpan KRS. Jika duplikat MK, hapus dulu lalu simpan.", e);
 }
 }
}
