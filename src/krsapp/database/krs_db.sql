CREATE DATABASE IF NOT EXISTS krs_db;
USE krs_db;

CREATE TABLE IF NOT EXISTS dosen (
 id_dosen INT AUTO_INCREMENT PRIMARY KEY,
 nidn VARCHAR(20) UNIQUE,
 nama VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS mahasiswa (
 nim VARCHAR(15) PRIMARY KEY,
 nama VARCHAR(100) NOT NULL,
 prodi VARCHAR(50) NOT NULL,
 angkatan INT NOT NULL,
 no_hp VARCHAR(20),
 alamat VARCHAR(150)
);

CREATE TABLE IF NOT EXISTS mata_kuliah (
 kode_mk VARCHAR(10) PRIMARY KEY,
 nama_mk VARCHAR(100) NOT NULL,
 sks INT NOT NULL,
 semester_default INT NOT NULL,
 id_dosen INT,
 FOREIGN KEY (id_dosen) REFERENCES dosen(id_dosen)
 ON UPDATE CASCADE ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS krs_header (
 id_krs INT AUTO_INCREMENT PRIMARY KEY,
 nim VARCHAR(15) NOT NULL,
 semester INT NOT NULL,
 tahun_ajaran VARCHAR(9) NOT NULL,
 tanggal DATE NOT NULL,
 total_sks INT DEFAULT 0,
 UNIQUE KEY uniq_krs (nim, semester, tahun_ajaran),
 FOREIGN KEY (nim) REFERENCES mahasiswa(nim)
 ON UPDATE CASCADE ON DELETE RESTRICT
);

CREATE TABLE IF NOT EXISTS krs_detail (
 id_detail INT AUTO_INCREMENT PRIMARY KEY,
 id_krs INT NOT NULL,
 kode_mk VARCHAR(10) NOT NULL,
 sks INT NOT NULL,
 UNIQUE KEY uniq_detail (id_krs, kode_mk),
 FOREIGN KEY (id_krs) REFERENCES krs_header(id_krs)
 ON UPDATE CASCADE ON DELETE CASCADE,
 FOREIGN KEY (kode_mk) REFERENCES mata_kuliah(kode_mk)
 ON UPDATE CASCADE ON DELETE RESTRICT
);

INSERT INTO dosen (nidn, nama) VALUES
('00112233', 'Dr. Budi Santoso'),
('00445566', 'Siti Aisyah, M.Kom')
ON DUPLICATE KEY UPDATE nama=VALUES(nama);

INSERT INTO mahasiswa (nim, nama, prodi, angkatan, no_hp, alamat) VALUES
('2210010173', 'Mahasiswa 2210010173', 'Informatika', 2022, '0856xxxxxxx', 'Alamat')
ON DUPLICATE KEY UPDATE nama=VALUES(nama), prodi=VALUES(prodi), angkatan=VALUES(angkatan);

INSERT INTO mata_kuliah (kode_mk, nama_mk, sks, semester_default, id_dosen) VALUES
('IF101', 'Algoritma & Pemrograman', 3, 1, 1),
('IF201', 'Basis Data', 3, 2, 2),
('IF301', 'PBO 2', 3, 3, 2)
ON DUPLICATE KEY UPDATE nama_mk=VALUES(nama_mk), sks=VALUES(sks), semester_default=VALUES(semester_default), id_dosen=VALUES(id_dosen);
