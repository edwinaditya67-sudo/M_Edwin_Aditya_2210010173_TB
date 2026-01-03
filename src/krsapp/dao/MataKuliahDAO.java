package krsapp.dao;

import krsapp.config.DBConnection;
import krsapp.model.MataKuliah;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MataKuliahDAO {

 public void insert(MataKuliah mk) throws SQLException {
 String sql = "INSERT INTO mata_kuliah (kode_mk, nama_mk, sks, semester_default, id_dosen) VALUES (?, ?, ?, ?, ?)";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setString(1, mk.getKodeMk());
 ps.setString(2, mk.getNamaMk());
 ps.setInt(3, mk.getSks());
 ps.setInt(4, mk.getSemesterDefault());
 if (mk.getIdDosen() == null) ps.setNull(5, Types.INTEGER);
 else ps.setInt(5, mk.getIdDosen());
 ps.executeUpdate();
 }
 }

 public void update(MataKuliah mk) throws SQLException {
 String sql = "UPDATE mata_kuliah SET nama_mk=?, sks=?, semester_default=?, id_dosen=? WHERE kode_mk=?";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setString(1, mk.getNamaMk());
 ps.setInt(2, mk.getSks());
 ps.setInt(3, mk.getSemesterDefault());
 if (mk.getIdDosen() == null) ps.setNull(4, Types.INTEGER);
 else ps.setInt(4, mk.getIdDosen());
 ps.setString(5, mk.getKodeMk());
 ps.executeUpdate();
 }
 }

 public void deleteByKode(String kode) throws SQLException {
 String sql = "DELETE FROM mata_kuliah WHERE kode_mk=?";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setString(1, kode);
 ps.executeUpdate();
 }
 }

 public List<MataKuliah> findAll() throws SQLException {
 String sql = "SELECT kode_mk, nama_mk, sks, semester_default, id_dosen FROM mata_kuliah ORDER BY kode_mk";
 List<MataKuliah> out = new ArrayList<>();
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql);
 ResultSet rs = ps.executeQuery()) {
 while (rs.next()) {
 Integer idDosen = null;
 int id = rs.getInt("id_dosen");
 if (!rs.wasNull()) idDosen = id;
 out.add(new MataKuliah(
 rs.getString("kode_mk"),
 rs.getString("nama_mk"),
 rs.getInt("sks"),
 rs.getInt("semester_default"),
 idDosen
 ));
 }
 }
 return out;
 }
}
