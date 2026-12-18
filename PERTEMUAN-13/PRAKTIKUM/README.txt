APLIKASI LOGIN & REGISTER - SUMBER LANCAR (Java Swing + JDBC + MySQL)

SYARAT
1. JDK (Java) sudah terpasang.
2. MySQL menyala (XAMPP -> klik Start di baris MySQL).

CARA MENJALANKAN
1. Ekstrak zip, lalu klik dua kali "jalankan.bat".
   (Manual: javac -cp "lib/*" AplikasiAuthGUI.java
            java -cp ".;lib/*" AplikasiAuthGUI
    Mac/Linux: ganti tanda ; dengan :)
2. Database "db_sumber_lancar" dan tabel "users" dibuat otomatis
   saat program dijalankan pertama kali.

KONFIGURASI DATABASE (bawaan XAMPP)
- Host/Port : localhost:3306
- User      : root
- Password  : (kosong)
Jika MySQL Anda memakai password berbeda, ubah konstanta USER dan PASS
di bagian "KONEKSI DATABASE (JDBC)" pada AplikasiAuthGUI.java.

AKUN UJI
- Admin    : username "admin", password "admin123"
- Customer : daftar lewat tab Register

FITUR
- Admin    : masuk ke tabel semua akun (Create, Read, Update, Delete).
- Customer : masuk ke halaman "Profil Saya" (hanya data sendiri).
- Register : akun baru otomatis berole CUSTOMER.

JIKA ADA ERROR
- "Gagal terhubung ke database" -> MySQL belum menyala / user atau password salah.
- "No suitable driver"          -> file .jar MySQL Connector/J belum ada di folder lib.
- "'javac' is not recognized"   -> JDK belum terpasang / belum masuk PATH.
