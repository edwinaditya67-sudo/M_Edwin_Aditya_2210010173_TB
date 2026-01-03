package krsapp.model;

public class MataKuliah {
 private String kodeMk;
 private String namaMk;
 private int sks;
 private int semesterDefault;
 private Integer idDosen;

 public MataKuliah() {}

 public MataKuliah(String kodeMk, String namaMk, int sks, int semesterDefault, Integer idDosen) {
 this.kodeMk = kodeMk;
 this.namaMk = namaMk;
 this.sks = sks;
 this.semesterDefault = semesterDefault;
 this.idDosen = idDosen;
 }

 public String getKodeMk() { return kodeMk; }
 public void setKodeMk(String kodeMk) { this.kodeMk = kodeMk; }

 public String getNamaMk() { return namaMk; }
 public void setNamaMk(String namaMk) { this.namaMk = namaMk; }

 public int getSks() { return sks; }
 public void setSks(int sks) { this.sks = sks; }

 public int getSemesterDefault() { return semesterDefault; }
 public void setSemesterDefault(int semesterDefault) { this.semesterDefault = semesterDefault; }

 public Integer getIdDosen() { return idDosen; }
 public void setIdDosen(Integer idDosen) { this.idDosen = idDosen; }
}
