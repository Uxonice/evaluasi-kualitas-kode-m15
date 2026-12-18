# T2 Studi Kasus — Evaluasi & Refactoring `UserService.java` (Minggu 15)

Proyek studi kasus manual Pertemuan Minggu ke-15 mata kuliah **Standarisasi Coding** (Ahmad Naufal Yusriyan — NIM `E41251601`, Golongan E).

- `UserService.java` — Kode asli dari modul (4-level nesting, 7 parameter, magic strings).
- `UserServiceRefactored.java` — Hasil refactoring Java 17 (`UserRequest` Parameter Object, Strategy Map, Guard Clauses, Constants, Javadoc, null-safe).
- `UserServiceTest.java` — 8 pengujian ekuivalensi perilaku + null-safety.
- `analisis.md` — Tabel perhitungan CC manual, 8 code smell dengan nomor baris, strategi refactoring, dan perbandingan Manual vs Checkstyle.
- `.github/workflows/java-check.yml` — Verifikasi otomatis kompilasi JDK 17 (`javac`), eksekusi test, dan Checkstyle (`google_checks.xml`).
