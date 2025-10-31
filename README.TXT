=========================================
README: Dungeon Legacy

A. DESKRIPSI

Ini adalah sebuah purwarupa (prototype) game Top-Down Action-RPG yang dibuat menggunakan Greenfoot. Game ini terinspirasi dari mekanika pertarungan dan eksplorasi di game seperti Stardew Valley (Mines) dan The Legend of Zelda.

Pemain akan menjelajahi 6 level (3 Dungeon, 3 Overworld), melawan musuh (Slime dan Goblin), mengambil item (Potion), dan meningkatkan level karakter mereka.

Proyek ini menggunakan konsep OOP tingkat lanjut seperti:

Pewarisan (Inheritance) melalui kelas abstrak (BaseMap, BaseMenu, Enemy, Button).

Penyimpanan data statis (Singleton) menggunakan 'GameData.java' untuk menyimpan progres antar World.

Pemuatan aset dinamis (Player dan Musuh memuat aset /level1/, /level2/, /level3/ berdasarkan progres).

Scrolling 2.5D (menggunakan Aktor 'Foreground' untuk menutupi Player).

B. CARA BERMAIN (KONTROL)

W, A, S, D     : Bergerak (Atas, Kiri, Bawah, Kanan).

Tahan SHIFT    : Berlari (Run) - (Menggunakan animasi 'run').

Klik Kiri Mouse: Menyerang (Attack).

Tombol 'H'       : Membuka menu "How To Play" (Jeda permainan).

Tombol 'P'       : Membuka menu "Settings" (Jeda permainan).

Tombol 'Reset' (di Greenfoot): Mengulang (me-reset) seluruh progres game dari awal.

C. TUJUAN PERMAINAN

Tujuan utama di setiap level adalah mengalahkan semua musuh yang ada.

Setelah semua musuh dikalahkan, jeda kemenangan singkat akan diputar, dan layar "Level Selesai" akan muncul. Di sini Anda dapat melanjutkan ke level berikutnya atau kembali ke menu peta.

D. FITUR UTAMA

SISTEM LEVEL DINAMIS:
Player dapat naik level (Level Up) untuk meningkatkan Max HP dan Attack. Level Up juga akan mengubah aset visual Player (level1 -> level2 -> level3).
Musuh (Slime & Goblin) juga memiliki 3 level. Statistik, aset visual, dan ukuran mereka (Boss di Lvl 3) ditentukan oleh level mana (1-6) tempat mereka muncul.

PENYIMPANAN PROGRES (CHECKPOINT):
Game secara otomatis menyimpan progres Anda (Level, Max HP, Attack, EXP) menggunakan 'GameData.java'.
Jika Anda mati, Anda akan kembali ke Map Menu, tetapi EXP Anda akan di-reset ke checkpoint terakhir (saat Anda memulai level tersebut), mencegah bug level-up yang salah.

RESET HP:
HP Anda akan pulih penuh (Max Health) secara otomatis setiap kali Anda berhasil menyelesaikan level dan melanjutkan ke level berikutnya.

ITEM (POTION):
Potion (Ramuan) tersebar di peta. Ambil Potion tersebut (dengan menyentuhnya) untuk memulihkan HP.

UI (ANTARMUKA):
Player memiliki HealthBar (Bilah Darah) dan ExpBar (Bilah Pengalaman) yang mengikuti di atas kepala.

EFEK 2.5D (ZELDA-STYLE):
Peta memiliki lapisan 'Foreground' (latar depan) yang memungkinkan Player berjalan "di belakang" objek seperti puncak tembok, pilar, atau pohon.

E. CARA MENJALANKAN (JIKA DIEKSPOR KE .JAR)

Pastikan Anda memiliki Java (Java Runtime Environment - JRE) terinstal di komputer Anda.

Klik dua kali file .jar yang telah diekspor untuk menjalankan game.
