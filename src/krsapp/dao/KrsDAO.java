package krsapp.dao;

import krsapp.config.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class KrsDAO {

 public int createHeader(String nim, int semester, String tahunAjaran, LocalDate tanggal) throws SQLException {
 String sql = "INSERT INTO krs_header (nim, semester, tahun_ajaran, tanggal, total_sks) VALUES (?, ?, ?, ?, 0)";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
 ps.setString(1, nim);
 ps.setInt(2, semester);
 ps.setString(3, tahunAjaran);
 ps.setDate(4, Date.valueOf(tanggal));
 ps.executeUpdate();

 try (ResultSet rs = ps.getGeneratedKeys()) {
 if (rs.next()) return rs.getInt(1);
 throw new SQLException("Gagal membuat KRS header (no generated key).");
 }
 }
 }

 public Integer findHeaderId(String nim, int semester, String tahunAjaran) throws SQLException {
 String sql = "SELECT id_krs FROM krs_header WHERE nim=? AND semester=? AND tahun_ajaran=?";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setString(1, nim);
 ps.setInt(2, semester);
 ps.setString(3, tahunAjaran);
 try (ResultSet rs = ps.executeQuery()) {
 if (!rs.next()) return null;
 return rs.getInt("id_krs");
 }
 }
 }

 public void addDetail(int idKrs, String kodeMk, int sks) throws SQLException {
 String sql = "INSERT INTO krs_detail (id_krs, kode_mk, sks) VALUES (?, ?, ?)";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setInt(1, idKrs);
 ps.setString(2, kodeMk);
 ps.setInt(3, sks);
 ps.executeUpdate();
 }
 }

 public void updateTotalSks(int idKrs) throws SQLException {
 String sql = "UPDATE krs_header SET total_sks = (SELECT COALESCE(SUM(sks),0) FROM krs_detail WHERE id_krs=?) WHERE id_krs=?";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setInt(1, idKrs);
 ps.setInt(2, idKrs);
 ps.executeUpdate();
 }
 }

 public List<Object[]> reportKrsPerMahasiswa(String nim, int semester, String tahunAjaran) throws SQLException {
 String sql =
 "SELECT h.id_krs, m.nim, m.nama, h.semester, h.tahun_ajaran, h.tanggal, " +
 "d.kode_mk, mk.nama_mk, d.sks " +
 "FROM krs_header h " +
 "JOIN mahasiswa m ON m.nim = h.nim " +
 "JOIN krs_detail d ON d.id_krs = h.id_krs " +
 "JOIN mata_kuliah mk ON mk.kode_mk = d.kode_mk " +
 "WHERE h.nim = ? AND h.semester = ? AND h.tahun_ajaran = ? " +
 "ORDER BY d.kode_mk";

 List<Object[]> rows = new ArrayList<>();
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setString(1, nim);
 ps.setInt(2, semester);
 ps.setString(3, tahunAjaran);
 try (ResultSet rs = ps.executeQuery()) {
 while (rs.next()) {
 rows.add(new Object[]{
 rs.getInt("id_krs"),
 rs.getString("nim"),
 rs.getString("nama"),
 rs.getInt("semester"),
 rs.getString("tahun_ajaran"),
 rs.getDate("tanggal"),
 rs.getString("kode_mk"),
 rs.getString("nama_mk"),
 rs.getInt("sks")
 });
 }
 }
 }
 return rows;
 }

 public List<Object[]> reportRekapSemester(int semester, String tahunAjaran) throws SQLException {
 String sql =
 "SELECT m.nim, m.nama, h.semester, h.tahun_ajaran, h.total_sks, h.tanggal " +
 "FROM krs_header h " +
 "JOIN mahasiswa m ON m.nim = h.nim " +
 "WHERE h.semester = ? AND h.tahun_ajaran = ? " +
 "ORDER BY m.nim";

 List<Object[]> rows = new ArrayList<>();
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setInt(1, semester);
 ps.setString(2, tahunAjaran);
 try (ResultSet rs = ps.executeQuery()) {
 while (rs.next()) {
 rows.add(new Object[]{
 rs.getString("nim"),
 rs.getString("nama"),
 rs.getInt("semester"),
 rs.getString("tahun_ajaran"),
 rs.getInt("total_sks"),
 rs.getDate("tanggal")
 });
 }
 }
 }
 return rows;
 }
}
