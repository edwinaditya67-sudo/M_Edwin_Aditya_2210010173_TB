package krsapp.model;

public class Mahasiswa {
 private String nim;
 private String nama;
 private String prodi;
 private int angkatan;
 private String noHp;
 private String alamat;

 public Mahasiswa() {}

 public Mahasiswa(String nim, String nama, String prodi, int angkatan, String noHp, String alamat) {
 this.nim = nim;
 this.nama = nama;
 this.prodi = prodi;
 this.angkatan = angkatan;
 this.noHp = noHp;
 this.alamat = alamat;
 }

 public String getNim() { return nim; }
 public void setNim(String nim) { this.nim = nim; }

 public String getNama() { return nama; }
 public void setNama(String nama) { this.nama = nama; }

 public String getProdi() { return prodi; }
 public void setProdi(String prodi) { this.prodi = prodi; }

 public int getAngkatan() { return angkatan; }
 public void setAngkatan(int angkatan) { this.angkatan = angkatan; }

 public String getNoHp() { return noHp; }
 public void setNoHp(String noHp) { this.noHp = noHp; }

 public String getAlamat() { return alamat; }
 public void setAlamat(String alamat) { this.alamat = alamat; }
}
