# SecondBite 🍎

**SecondBite** adalah aplikasi yang menawarkan bahan makanan yang tidak habis diolah oleh
restoran kepada pelanggan yang kurang mampu secara finansial. Aplikasi SecondBite bertujuan untuk memenuhi
poin kedua Tujuan Pembangunan Berkelanjutan, yaitu Tanpa Kelaparan, sekaligus dapat mendorong pemenuhan
poin kedelapan juga, yaitu Pekerjaan Layak dan Pertumbuhan Ekonomi, khususnya pertumbuhan ekonomi. Aplikasi
ini akan dapat diakses oleh pelanggan dan penjual dengan tampilan dan akses yang berbeda.

---

## 📋 Prasyarat (Prerequisites)

Sebelum menjalankan aplikasi ini, pastikan perangkat komputer Anda telah terinstal software berikut:
* **Java JDK 17** (atau versi yang lebih baru)
* **Apache Maven** (untuk manajemen build dan dependensi)
* **SQLite** (sebagai database penyimpanan data)

---

## 📥 Instalasi

Untuk mendapatkan kode sumber aplikasi ini, silakan clone repositori dari GitHub menggunakan perintah berikut di terminal Anda:

```bash
git clone https://github.com/alivovue/IF2150-2025-K01-G02-SecondBite.git
```

---

## 🚀 Cara Menjalankan Aplikasi

Ikuti langkah-langkah berikut untuk menjalankan aplikasi SecondBite:
1. **Verifikasi Prasyarat:** Pastikan semua software pada bagian "Prasyarat" sudah terinstal dan terkonfigurasi dengan benar (cek dengan `java -version` dan `mvn -version`).
2. **Masuk ke Direktori Proyek:** Buka terminal (CMD, PowerShell, atau Terminal di VS Code) dan arahkan ke folder my-app:
```bash
cd my-app
```
3. **Jalankan Aplikasi:** Gunakan perintah Maven berikut untuk memulai aplikasi:
```bash
mvn javafx:run
```

---

## 📂 Daftar Modul & Struktur Kode

Aplikasi ini menggunakan arsitektur yang memisahkan logika bisnis, akses data, dan antarmuka pengguna untuk menjaga kode tetap bersih dan modular.

### 1. Backend - Data Access Object (DAO)
Modul ini menangani komunikasi langsung dengan database SQLite.
* **Lokasi:** `com.mycompany.app.Back.DAO`
* **Komponen:**
    * **Model/Struct Data Type:** (Contoh: `Penjual.java`, `Pesanan.java`) - Mendefinisikan struktur objek data dalam aplikasi.
    * **DAO Classes:** (Contoh: `PenjualDAO.java`, `PesananDAO.java`) - Berisi objek dan query SQL untuk mengambil (fetch), menyimpan, atau memanipulasi data di database SQLite.

### 2. Backend - Logic
Modul ini berisi logika bisnis utama yang menjembatani Frontend dan DAO.
* **Lokasi:** `com.mycompany.app.Back.Logic`
* **Fungsi:** Membantu Frontend menggunakan fitur backend tanpa harus berinteraksi langsung dengan database/DAO. Ini memastikan pemisahan tanggung jawab (Separation of Concerns) yang baik.

### 3. Frontend (UI)
Modul ini bertanggung jawab atas tampilan visual dan interaksi pengguna.
* **Lokasi:** `com.mycompany.app.Front`
* **Teknologi:** Dibangun menggunakan **JavaFX**.
* **Fungsi:** Menyediakan antarmuka grafis bagi pengguna untuk berinteraksi dengan sistem (Login, Register, Dashboard, Pemesanan, dll).

---

## 📂 Dokumentasi Struktur Basis Data – SecondBite
### 1. **Tabel `pelanggan`**

| **Nama Kolom**        | **Deskripsi** |
|-----------------------|----------------|
| `idPelanggan`         | ID unik pelanggan. |
| `namaPelanggan`       | Nama/username pelanggan. |
| `passwordPelanggan`   | Kata sandi pelanggan. |
| `coorX`               | Koordinat X lokasi pelanggan. |
| `coorY`               | Koordinat Y lokasi pelanggan. |
| `saldoPelanggan`      | Saldo pelanggan di aplikasi. |


### 2. **Tabel `penjual`**

| **Nama Kolom**        | **Deskripsi** |
|-----------------------|----------------|
| `idPenjual`           | ID unik penjual. |
| `namaPenjual`         | Nama/username penjual. |
| `passwordPenjual`     | Kata sandi penjual. |
| `statusPenjual`       | Status akun (0=none, 1=aktif, 2=nonaktif). |
| `coorX`               | Koordinat X lokasi penjual. |
| `coorY`               | Koordinat Y lokasi penjual. |
| `saldoPenjual`        | Saldo penjual di aplikasi. |


### 3. **Tabel `toko`**

| **Nama Kolom**   | **Deskripsi** |
|------------------|----------------|
| `idToko`         | ID unik toko. |
| `idPenjual`      | ID penjual pemilik toko. |
| `namaPenjual`    | Nama penjual (snapshot). |
| `views`          | Jumlah view toko. |
| `imagePath`      | Lokasi gambar profil toko. |
| `description`    | Deskripsi toko. |
| `review`         | Isi ringkasan ulasan toko. |


### 4. **Tabel `bahan`**

| **Nama Kolom**       | **Deskripsi** |
|----------------------|----------------|
| `idPenjual`          | Pemilik bahan. |
| `namaPenjual`        | Nama pemilik (snapshot). |
| `idBahan`            | ID unik bahan. |
| `namaBahan`          | Nama bahan/produk. |
| `stok`               | Stok yang tersedia. |
| `harga`              | Harga satuan bahan. |
| `imagePath`          | Lokasi gambar bahan. |
| `viewBahan`          | Jumlah view produk. |
| `deskripsiBahan`     | Deskripsi bahan. |


### 5. **Tabel `pesanan`**

| **Nama Kolom**         | **Deskripsi** |
|------------------------|----------------|
| `idPesanan`            | ID unik pesanan. |
| `idPenjual`            | Penjual yang menerima pesanan. |
| `idPelanggan`          | Pelanggan pemesan. |
| `tanggalPesanan`       | Waktu pesanan dibuat. |
| `statusPesanan`        | Status global (1=ongoing, 2=done). |
| `totalHargaPesanan`    | Total harga seluruh item. |
| `detailStatusPesanan`  | Detail status (1=pending, 2=processing, 3=sending). |


### 6. **Tabel `daftarPesanan`**

| **Nama Kolom**        | **Deskripsi** |
|-----------------------|----------------|
| `idDaftarPesanan`     | ID unik item daftar pesanan. |
| `idPesanan`           | ID pesanan induk. |
| `idBahan`             | ID bahan yang dibeli. |
| `namaBahan`           | Nama bahan (snapshot). |
| `jumlahBahan`         | Jumlah bahan yang dibeli. |
| `hargaBahan`          | Harga satuan bahan. |


### 7. **Tabel `pengiriman`**

| **Nama Kolom**        | **Deskripsi** |
|-----------------------|----------------|
| `idPengiriman`        | ID unik pengiriman. |
| `idPesanan`           | ID pesanan yang dikirim. |
| `metodePengiriman`    | 1=diantar, 2=ambil sendiri. |
| `coorXPelanggan`      | Koordinat X pelanggan. |
| `coorYPelanggan`      | Koordinat Y pelanggan. |
| `coorXPenjual`        | Koordinat X penjual. |
| `coorYPenjual`        | Koordinat Y penjual. |
| `statusPengiriman`    | 1=ongoing, 2=selesai. |
| `ongkosPengiriman`    | Biaya ongkir. |
| `sisaTimer`           | Estimasi waktu tersisa. |


### 8. **Tabel `ulasan`**

| **Nama Kolom**       | **Deskripsi** |
|----------------------|----------------|
| `idUlasan`           | ID unik ulasan. |
| `idPenjual`          | Penjual penerima ulasan. |
| `idPelanggan`        | Pelanggan pembuat ulasan. |
| `idPesanan`          | Pesanan yang diulas. |
| `namaPenjual`        | Nama penjual (snapshot). |
| `namaPelanggan`      | Nama pelanggan (snapshot). |
| `isiUlasan`          | Isi teks ulasan. |
| `tanggalUlasan`      | Tanggal pembuatan ulasan. |
| `ratingUlasan`       | Rating (1–5). |


### 9. **Tabel `balasanUlasan`**

| **Nama Kolom**        | **Deskripsi** |
|-----------------------|----------------|
| `idBalasan`           | ID unik balasan ulasan. |
| `idPenjual`           | Penjual yang membalas. |
| `idPelanggan`         | Pelanggan pemilik ulasan. |
| `idUlasan`            | ID ulasan yang dibalas. |
| `idPesanan`           | Pesanan terkait. |
| `namaPenjual`         | Nama penjual (snapshot). |
| `namaPelanggan`       | Nama pelanggan (snapshot). |
| `isiBalasan`          | Isi teks balasan. |
| `tanggalBalasan`      | Waktu balasan dibuat. |


### 10. **Tabel `transaksiPesanan`**

| **Nama Kolom**        | **Deskripsi** |
|-----------------------|----------------|
| `idTransaksi`         | ID unik transaksi. |
| `idPesanan`           | Pesanan terkait transaksi. |
| `tanggalTransaksi`    | Waktu transaksi. |
| `metodeTransaksi`     | Metode pembayaran (saldo/cash). |
| `nominalTransaksi`    | Nominal uang yang diproses. |
| `statusTransaksi`     | Status (1=ongoing, 2=done). |
| `idSumber`            | ID pihak pengirim dana. |
| `namaSumber`          | Nama pihak pengirim. |
| `idTujuan`            | ID pihak penerima dana. |
| `namaTujuan`          | Nama penerima. |
| `tipeSumber`          | 1=Pelanggan, 2=Penjual. |
| `tipeTujuan`          | 1=Pelanggan, 2=Penjual. |
| `jenisTransaksi`      | Jenis transaksi (tidak digunakan). |

---

### Notes : Folder img di spesifikasi diimplementasikan dengan menggunakan nama resources pada my-app/src/main/resources

### Dibuat oleh Kelompok 2 - RayapJava
