# AVINEXAZ CHESS AI — Android starter project

## Build APK melalui GitHub Actions
1. Buat repository GitHub baru.
2. Upload seluruh isi folder proyek ini (bukan folder ZIP sebagai satu file).
3. Buka tab Actions dan jalankan workflow `Build AVINEXAZ CHESS AI APK`.
4. Setelah selesai, buka hasil run dan unduh artifact `AVINEXAZ-CHESS-AI-debug-apk`.
5. Ekstrak ZIP artifact, lalu instal `app-debug.apk` di Android. Izinkan instalasi dari sumber tersebut bila diminta.

## Fitur yang sudah ada
- Android app Kotlin dengan CameraX live preview dan capture foto.
- Editor posisi papan 8×8 untuk memasukkan/mengoreksi posisi.
- UCI bridge untuk meminta `bestmove` dari Stockfish.
- Antarmuka dark/cyber merah.

## Batasan penting versi ini
- Kamera dapat menampilkan preview dan mengambil foto, tetapi pengenalan otomatis 64 kotak dan jenis bidak dari foto belum diimplementasikan.
- Foto belum otomatis diubah menjadi posisi papan. Posisi perlu disusun manual melalui editor.
- Stockfish executable tidak disertakan. Tanpa binary Stockfish Android yang sesuai ABI perangkat (umumnya arm64-v8a), tombol analisis tidak akan menghasilkan langkah.
- Belum ada validasi legalitas posisi, hak rokade, atau en passant. FEN yang dikirim memakai hak rokade dan en passant kosong.
- Ini adalah starter project untuk build dan pengembangan, bukan produk final dengan semua fitur otomatis.

## Persyaratan
Android 8.0+ (API 26+). Build workflow menggunakan JDK 17 dan Gradle 8.9.
