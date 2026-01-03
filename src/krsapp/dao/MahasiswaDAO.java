package krsapp.dao;

import krsapp.config.DBConnection;
import krsapp.model.Mahasiswa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaDAO {

 public void insert(Mahasiswa m) throws SQLException {
 String sql = "INSERT INTO mahasiswa (nim, nama, prodi, angkatan, no_hp, alamat) VALUES (?, ?, ?, ?, ?, ?)";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setString(1, m.getNim());
 ps.setString(2, m.getNama());
 ps.setString(3, m.getProdi());
 ps.setInt(4, m.getAngkatan());
 ps.setString(5, m.getNoHp());
 ps.setString(6, m.getAlamat());
 ps.executeUpdate();
 }
 }

 public void update(Mahasiswa m) throws SQLException {
 String sql = "UPDATE mahasiswa SET nama=?, prodi=?, angkatan=?, no_hp=?, alamat=? WHERE nim=?";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setString(1, m.getNama());
 ps.setString(2, m.getProdi());
 ps.setInt(3, m.getAngkatan());
 ps.setString(4, m.getNoHp());
 ps.setString(5, m.getAlamat());
 ps.setString(6, m.getNim());
 ps.executeUpdate();
 }
 }

 public void deleteByNim(String nim) throws SQLException {
 String sql = "DELETE FROM mahasiswa WHERE nim=?";
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql)) {
 ps.setString(1, nim);
 ps.executeUpdate();
 }
 }

 public List<Mahasiswa> findAll() throws SQLException {
 String sql = "SELECT nim, nama, prodi, angkatan, no_hp, alamat FROM mahasiswa ORDER BY nim";
 List<Mahasiswa> out = new ArrayList<>();
 try (Connection c = DBConnection.getConnection();
 PreparedStatement ps = c.prepareStatement(sql);
 ResultSet rs = ps.executeQuery()) {
 while (rs.next()) {
 out.add(new Mahasiswa(
 rs.getString("nim"),
 rs.getString("nama"),
 rs.getString("prodi"),
 rs.getInt("angkatan"),
 rs.getString("no_hp"),
 rs.getString("alamat")
 ));
 }
 }
 return out;
 }
}
