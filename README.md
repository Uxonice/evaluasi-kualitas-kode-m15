# Minggu 15 — Pengukuran & Evaluasi Kualitas Kode (`UserService.java` — T2)

Repository dokumentasi **Pertemuan Minggu ke-15** mata kuliah **Standarisasi Coding**, Program Studi Teknik Informatika, Jurusan Teknologi Informasi, **Politeknik Negeri Jember** (Golongan E — Dosen Pengampu: **Didit Rahmat Hartadi, S.Kom, MT**).

## Identitas Anggota Kelompok (Golongan E)

| No | Nama Anggota | NIM | Peran | Tanggung Jawab Utama (T3–T5) |
| :---: | :--- | :---: | :--- | :--- |
| 1 | **Ahmad Naufal Yusriyan** | `E41251601` | Koordinator | Timeline, koordinasi tim, manajemen fork `Uxonice/click`, verifikasi T2 & akhir, serta Presenter 1 (Slide 1–6). |
| 2 | **Irzal Amru Alqahtani** | `E41251558` | Analis Tools | Setup SonarCloud, `sonar-project.properties`, eksekusi `pytest-cov`, Radon, JSCPD, Ruff, Bandit, serta Panelis Q&A 1. |
| 3 | **Aliefian Cahya Nugraha** | `E41252044` | Analis Metrik | Rekap 12 metrik vs standar (`metrik.xlsx`), 6 temuan kritis & 5-Whys RCA, Quality Gate, Impact vs Effort, serta Panelis Q&A 2. |
| 4 | **Abdul Aziz Nurullah** | `E41251866` | Penulis Laporan | Penyusunan Laporan Evaluasi T4 (Bab I–V, APA, Lampiran), visualisasi grafik, slide T5, serta Presenter 2 (Slide 7–13 & Demo SonarCloud). |

> **Catatan Pembagian Tugas Minggu ke-15**: Sesuai *Panduan Penyelesaian Latihan & Tugas Pertemuan 15*, komponen **T1 & T2** bersifat individual (dikerjakan pada repository ini), sedangkan komponen **T3, T4, dan T5** dikerjakan secara berkelompok (4 anggota) pada fork open source [`Uxonice/click`](https://github.com/Uxonice/click) dan dashboard publik [SonarCloud `Uxonice_click`](https://sonarcloud.io/project/overview?id=Uxonice_click).

## Daftar Berkas Repository Ini (T2 Studi Kasus Java)

- `UserService.java` — Kode asli dari modul (4-level nesting, 7 parameter, magic strings).
- `UserServiceRefactored.java` — Hasil refactoring Java 17 (`UserRequest` Parameter Object, Strategy Map, Guard Clauses, Constants, Javadoc, null-safe).
- `UserServiceTest.java` — 8 pengujian ekuivalensi perilaku + null-safety (`8/8 PASS`).
- `analisis.md` — Tabel perhitungan CC manual, 8 code smell dengan nomor baris, strategi refactoring, dan perbandingan Manual vs Checkstyle (`26 warnings -> 0 warnings`).
- `.github/workflows/java-check.yml` — Verifikasi otomatis kompilasi JDK 17 (`javac`), eksekusi test, dan Checkstyle (`google_checks.xml`).

## Tautan Artefak Kelompok Minggu ke-15 (T3–T5)

- **Fork Open Source Target (T3)**: https://github.com/Uxonice/click (`pallets/click`, Python, `BSD-3-Clause`, 20.401 LOC)
- **Dashboard SonarCloud Publik**: https://sonarcloud.io/project/overview?id=Uxonice_click
- **SonarCloud Issues List**: https://sonarcloud.io/project/issues?id=Uxonice_click
- **SonarCloud Measures**: https://sonarcloud.io/component_measures?id=Uxonice_click
