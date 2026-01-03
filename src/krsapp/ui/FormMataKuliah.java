package krsapp.ui;

import krsapp.dao.MataKuliahDAO;
import krsapp.model.MataKuliah;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class FormMataKuliah extends JFrame {
 private final JTextField tfKode = new JTextField();
 private final JTextField tfNama = new JTextField();
 private final JTextField tfSks = new JTextField();
 private final JTextField tfSemesterDef = new JTextField();
 private final JTextField tfIdDosen = new JTextField();

 private final DefaultTableModel model = new DefaultTableModel(
 new Object[]{"Kode MK", "Nama MK", "SKS", "Sem Default", "ID Dosen"}, 0) {
 @Override public boolean isCellEditable(int r, int c) { return false; }
 };
 private final JTable table = new JTable(model);
 private final MataKuliahDAO dao = new MataKuliahDAO();

 public FormMataKuliah() {
 setTitle("CRUD Mata Kuliah");
 setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
 setSize(900, 420);

 JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
 form.add(new JLabel("Kode MK")); form.add(tfKode);
 form.add(new JLabel("Nama MK")); form.add(tfNama);
 form.add(new JLabel("SKS")); form.add(tfSks);
 form.add(new JLabel("Semester Default")); form.add(tfSemesterDef);
 form.add(new JLabel("ID Dosen (opsional)")); form.add(tfIdDosen);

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
 tfKode.setText(model.getValueAt(r, 0).toString());
 tfNama.setText(model.getValueAt(r, 1).toString());
 tfSks.setText(model.getValueAt(r, 2).toString());
 tfSemesterDef.setText(model.getValueAt(r, 3).toString());
 Object v = model.getValueAt(r, 4);
 tfIdDosen.setText(v == null ? "" : v.toString());
 tfKode.setEnabled(false);
 }
 });

 JPanel left = new JPanel(new BorderLayout(8, 8));
 left.setBorder(BorderFactory.createTitledBorder("Form Mata Kuliah"));
 left.add(form, BorderLayout.CENTER);
 left.add(buttons, BorderLayout.SOUTH);

 JScrollPane sp = new JScrollPane(table);
 sp.setBorder(BorderFactory.createTitledBorder("Daftar Mata Kuliah"));

 JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, sp);
 split.setResizeWeight(0.45);

 setContentPane(split);
 UIUtil.centerWindow(this);
 loadData();
 }

 private void onSimpan() {
 try {
 MataKuliah mk = readForm(true);
 dao.insert(mk);
 UIUtil.info(this, "Data mata kuliah berhasil disimpan.");
 resetForm();
 loadData();
 } catch (Exception e) {
 UIUtil.error(this, "Gagal simpan.", e);
 }
 }

 private void onUbah() {
 try {
 MataKuliah mk = readForm(false);
 dao.update(mk);
 UIUtil.info(this, "Data mata kuliah berhasil diubah.");
 resetForm();
 loadData();
 } catch (Exception e) {
 UIUtil.error(this, "Gagal ubah.", e);
 }
 }

 private void onHapus() {
 String kode = tfKode.getText().trim();
 if (kode.isEmpty()) { UIUtil.info(this, "Pilih data dulu."); return; }
 if (!UIUtil.confirm(this, "Hapus MK " + kode + "?")) return;

 try {
 dao.deleteByKode(kode);
 UIUtil.info(this, "Data mata kuliah berhasil dihapus.");
 resetForm();
 loadData();
 } catch (SQLException e) {
 UIUtil.error(this, "Gagal hapus (pastikan tidak dipakai di transaksi KRS).", e);
 }
 }

 private MataKuliah readForm(boolean requireKodeEditable) {
 String kode = tfKode.getText().trim();
 String nama = tfNama.getText().trim();
 String sksStr = tfSks.getText().trim();
 String semStr = tfSemesterDef.getText().trim();

 if (kode.isEmpty() || nama.isEmpty() || sksStr.isEmpty() || semStr.isEmpty()) {
 throw new IllegalArgumentException("Kode, Nama, SKS, Semester Default wajib diisi.");
 }
 if (requireKodeEditable && !tfKode.isEnabled()) {
 throw new IllegalStateException("Klik Reset dulu jika ingin input kode baru.");
 }

 int sks, sem;
 try { sks = Integer.parseInt(sksStr); } catch (NumberFormatException e) { throw new IllegalArgumentException("SKS harus angka."); }
 try { sem = Integer.parseInt(semStr); } catch (NumberFormatException e) { throw new IllegalArgumentException("Semester default harus angka."); }

 Integer idDosen = null;
 String idStr = tfIdDosen.getText().trim();
 if (!idStr.isEmpty()) {
 try { idDosen = Integer.parseInt(idStr); }
 catch (NumberFormatException e) { throw new IllegalArgumentException("ID Dosen harus angka."); }
 }

 return new MataKuliah(kode, nama, sks, sem, idDosen);
 }

 private void resetForm() {
 tfKode.setText("");
 tfNama.setText("");
 tfSks.setText("");
 tfSemesterDef.setText("");
 tfIdDosen.setText("");
 tfKode.setEnabled(true);
 table.clearSelection();
 }

 private void loadData() {
 try {
 List<MataKuliah> list = dao.findAll();
 model.setRowCount(0);
 for (MataKuliah mk : list) {
 model.addRow(new Object[]{mk.getKodeMk(), mk.getNamaMk(), mk.getSks(), mk.getSemesterDefault(), mk.getIdDosen()});
 }
 } catch (SQLException e) {
 UIUtil.error(this, "Gagal load data.", e);
 }
 }
}
