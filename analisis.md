# Analisis Studi Kasus Manual T2 — `UserService.java` (Minggu 15)

- **Mata Kuliah**: Standarisasi Coding — Golongan E (Politeknik Negeri Jember)
- **Dosen Pengampu**: Didit Rahmat Hartadi, S.Kom, MT
- **Penyusun T2 (Individu)**: Ahmad Naufal Yusriyan (`E41251601`)
- **Anggota Kelompok Minggu ke-15 (T3–T5)**:
  1. Ahmad Naufal Yusriyan (`E41251601`) — Koordinator
  2. Irzal Amru Alqahtani (`E41251558`) — Analis Tools
  3. Aliefian Cahya Nugraha (`E41252044`) — Analis Metrik
  4. Abdul Aziz Nurullah (`E41251866`) — Penulis Laporan

## 1. Perhitungan Cyclomatic Complexity (CC) Manual

Rumus McCabe untuk satu metode tunggal: `CC = 1 + jumlah decision point` (`if`, `else if`, `for`, `while`, `case`, `&&`, `||`, `catch`, `?:`).

| No | Baris (`UserService.java`) | Decision Point | Jenis |
| :---: | :---: | :--- | :--- |
| 1 | Baris 5 | `if (type.equals("admin"))` | `if` |
| 2 | Baris 6 | `if (age > 18)` | `if` |
| 3 | Baris 7 | `if (isActive)` | `if` |
| 4 | Baris 8 | `if (role.equals("super"))` | `if` |
| 5 | Baris 19 | `else if (type.equals("user"))` | `else if` |
| 6 | Baris 20 | `if (age > 18)` | `if` |

- **Total Decision Point (D)** = `6`
- **Cyclomatic Complexity (CC) McCabe tepat** = `1 + 6 = 7` (Catatan: petunjuk modul menuliskan estimasi `CC ≈ 9` apabila turut menghitung jalur percabangan `else` eksplisit/implisit; secara ketat McCabe `CC = 7`, namun **Cognitive Complexity mencapai 15** akibat kedalaman *nesting* hingga 4 tingkat pada blok `admin`).

## 2. Identifikasi 8 Code Smell Beserta Nomor Baris

| No | Code Smell | Lokasi Baris | Deskripsi & Dampak |
| :---: | :--- | :---: | :--- |
| 1 | **Deep Nesting (> 3 level)** | Baris 5–18 | Struktur `if` bersarang 4 tingkat (`type` -> `age` -> `isActive` -> `role`) meningkatkan Cognitive Complexity secara drastis. |
| 2 | **Many Parameters (> 4)** | Baris 2–4 | Metode `processUser` menerima **7 parameter** primitif sehingga rawan tertukar urutan argumen saat dipanggil. |
| 3 | **Magic String & Magic Number** | Baris 5, 6, 8, 19, 20 | Literal `"admin"`, `"user"`, `"super"`, dan angka `18` ditulis berulang tanpa konstanta `UPPER_SNAKE_CASE`. |
| 4 | **Primitive Obsession** | Baris 2–4 | Tipe, peran, dan profil pengguna direpresentasikan sebagai `String`/`int` lepas alih-alih Parameter Object (`UserRequest`). |
| 5 | **Unused Parameters (Dead Params)** | Baris 3–4 | Parameter `email` dan `dept` dideklarasikan di tanda tangan metode tetapi tidak pernah digunakan di badan metode. |
| 6 | **Duplicate Condition Logic** | Baris 6 & 20 | Pengecekan syarat usia `age > 18` ditulis berulang di dua cabang berbeda (melanggar DRY). |
| 7 | **Switch / If-Else Chain** | Baris 5 & 19 | Percabangan berbasis tipe pengguna (`admin`/`user`) menuntut modifikasi metode utama setiap kali tipe baru ditambahkan (melanggar Open/Closed Principle). |
| 8 | **Null-Safety Vulnerability & Missing Javadoc** | Baris 1, 2, 5, 8, 19 | Pemanggilan `type.equals(...)` dan `role.equals(...)` memicu `NullPointerException` bila argumen `null`, serta kelas/metode publik tidak memiliki Javadoc. |

## 3. Strategi Refactoring (`UserServiceRefactored.java`)

1. **Introduce Parameter Object**: Membungkus 7 parameter ke Java 17 `record UserRequest(...)` sehingga `processUser(UserRequest request)` hanya menerima 1 parameter.
2. **Replace Magic String/Number with Constant**: Mendefinisikan `MIN_ADULT_AGE`, `TYPE_ADMIN`, `TYPE_USER`, `ROLE_SUPER`, serta konstanta pesan hasil.
3. **Strategy Map Dispatch + Extract Method**: Memisahkan logika `processAdmin`, `processRegularUser`, dan `isAdult` dengan pemetaan `Map<String, Function<UserRequest, String>>`.
4. **Guard Clause / Early Return + Null Safety**: Meratakan 4 tingkat *nesting* menjadi maksimal 1 tingkat dan menggunakan `Objects.equals(...)`.
5. **Hasil Metrik Pasca-Refactoring**:
   - `processUser`: `CC = 4` (Cognitive = 3), 1 parameter, 7 baris.
   - `processAdmin`: `CC = 4` (Cognitive = 3), nesting maksimal 1 tingkat, 11 baris.
   - `processRegularUser`: `CC = 2` (Cognitive = 1), 6 baris.
   - `isAdult`: `CC = 1`, 3 baris.
   - Verifikasi `UserServiceTest`: **8/8 assertions PASS** (100% ekuivalen dengan perilaku asli + aman terhadap `null`).

## 4. Perbandingan Analisis Manual vs Tool Otomatis (Checkstyle)

- **Tool Otomatis (Checkstyle `google_checks.xml`)** unggul mendeteksi pelanggaran gaya dan konvensi secara cepat serta konsisten (indentasi 4 spasi vs 2 spasi, tidak adanya Javadoc pada kelas/metode publik, panjang baris, dan aturan tata letak kurung kurawal).
- **Analisis Manual** unggul menangkap kelemahan desain dan semantik yang tidak selalu tertangkap Checkstyle bawaan, seperti **Primitive Obsession**, **pelanggaran Open/Closed Principle (If-Else Chain)**, **parameter tidak terpakai (`email`, `dept`)**, dan risiko **NullPointerException**. Kombinasi keduanya saling melengkapi.

## 5. Kesimpulan

Refactoring berbasis pola desain (*Parameter Object*, *Strategy Map*, *Extract Method*, *Guard Clauses*) berhasil memangkas kedalaman nesting dari 4 tingkat menjadi 1 tingkat, menurunkan kompleksitas kognitif secara signifikan, meningkatkan keamanan terhadap `null`, serta mempertahankan 100% ekuivalensi fungsional teruji pada JDK 17.
