# FinalExamApp

Aplikasi Android (Java) untuk mengelola daftar kontak dengan SQLite.

## Fitur
- Tambah kontak (nama wajib diisi)
- Lihat daftar kontak (RecyclerView)
- Ubah kontak: ketuk kontak, edit, lalu tekan Update
- Hapus kontak

## Struktur
- `MainActivity.java` : logika tampilan utama
- `Contact.java` : model data
- `ContactAdapter.java` : adapter RecyclerView
- `DatabaseHelper.java` : penyimpanan SQLite
- `res/layout/` : `activity_main.xml`, `item_contact.xml`

## Cara menjalankan
1. Buka folder proyek di Android Studio.
2. Tunggu Gradle Sync selesai.
3. Pilih emulator atau HP (Android 7.0 ke atas), lalu tekan Run.
