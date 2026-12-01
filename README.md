# Repository Praktikum Mobile Programming

## Identitas Mahasiswa

- Nama: Rifqi Ramadhan
- NIM: 2305101030
- Kelas: 7B
- Program Studi: Teknik Informatika
- Mata Kuliah: Mobile Programming
- Tahun Akademik: 2026/2027

## Deskripsi

Repository ini berisi source code, dokumentasi, dan screenshot hasil praktikum Mobile Programming selama satu semester. Setiap modul berisi implementasi aplikasi Android dengan berbagai konsep dasar hingga lanjutan, mulai dari layout, widget, event handling, intent, hingga manajemen aktivitas.

## Struktur Repository

```text
Praktikum-Mobile-Programming/
├── README.md
├── Modul 1/
│   └── Praktikum 1/
│       ├── Praktikum1App/          # Project Android Studio
│       └── Screenshots/            # Dokumentasi proses dan hasil praktik
├── Modul 2/
│   └── Praktikum 2/
│       ├── Source Code/            # XML, Java, dan adapter
│       └── Screenshots/
├── Modul 3/
│   └── Praktikum 3/
│       ├── Source Code/            # XML, Java, dan adapter
│       └── Screenshots/
├── Modul 4/
│   └── Praktikum 4/
│       ├── Source Code/
│       │   ├── MainActivity.java
│       │   ├── AndroidManifest.xml
│       │   └── Latihan/           # Source code navigasi Activity
│       └── Screenshots/
├── Modul 5/
│   └── Praktikum 5/
│       ├── Source Code/
│       │   ├── MainActivity.java
│       │   ├── SecondActivity.java
│       │   ├── activity_main.xml
│       │   ├── activity_second.xml
│       │   └── Latihan/           # Praktikum menghitung luas lingkaran
│       └── Screenshots/
│           └── Latihan/
├── Modul 6/
│   └── Praktikum 6/
│       ├── Source Code/
│       │   ├── MainActivity.java
│       │   ├── FirstFragment.java
│       │   ├── SecondFragment.java
│       │   ├── ThirdFragment.java
│       │   ├── FourthFragment.java
│       │   └── activity_main.xml dan layout fragment
│       └── Screenshots/
└── [folder modul selanjutnya]/
```

## Daftar Praktikum

| Pertemuan | Topik | Source Code dan Screenshot |
|---|---|---|
| 01 | Pengenalan Android Studio dan Layout Dasar | [Modul 1](./Modul%201/) |
| 02 | GridView, Adapter, dan Layout | [Modul 2](./Modul%202/) |
| 03 | Implementasi UI dan Layout Lanjutan | [Modul 3](./Modul%203/) |
| 04 | Intent, Activity, dan Navigasi Sederhana | [Modul 4](./Modul%204/) |
| 05 | Event Handling dan Perhitungan Sederhana | [Modul 5](./Modul%205/) |
| 06 | Fragment dan Navigasi Antar Fragment | [Modul 6](./Modul%206/) |

## Cara Menjalankan Aplikasi

1. Buka folder project yang ingin dijalankan menggunakan Android Studio.
2. Pastikan Android SDK dan emulator/handphone Android sudah terpasang dan siap digunakan.
3. Tunggu proses sync Gradle selesai.
4. Pilih device emulator atau sambungkan perangkat Android.
5. Klik tombol Run atau pilih menu `Run > Run 'app'`.
6. Jika project belum memiliki konfigurasi, pastikan file AndroidManifest dan resource sudah benar serta Gradle terhubung dengan project.

Untuk beberapa modul, aplikasi dapat dijalankan langsung dari folder project seperti:

- `Modul 1/Praktikum 1/Praktikum1App`
- `Modul 2/Praktikum 2/Source Code`
- `Modul 3/Praktikum 3/Source Code`
- `Modul 4/Praktikum 4/Source Code`
- `Modul 5/Praktikum 5/Source Code`
- `Modul 6/Praktikum 6/Source Code`

## Ringkasan Praktikum

### Modul 1: Pengenalan Android Studio dan Layout Dasar

Modul 1 membahas tahapan awal pengembangan aplikasi Android menggunakan Android Studio. Praktikum mencakup pembuatan project Java, pengenalan struktur project, penggunaan Android Device Manager, konfigurasi emulator, serta menjalankan aplikasi pertama pada emulator.

Materi utamanya meliputi pembuatan project `Empty Views Activity`, pengenalan Gradle dan resource aplikasi, pengaturan perangkat virtual, serta proses build dan run.

Screenshot tersedia pada `Modul 1/Praktikum 1/Screenshots`.

### Modul 2: GridView, Adapter, dan Layout

Modul 2 membahas penggunaan berbagai layout dan widget pada Android. Praktikum mencakup implementasi `LinearLayout`, `RelativeLayout`, `GridView`, dan `ImageAdapter`.

Materi utamanya meliputi pengaturan tampilan melalui XML, pembuatan adapter untuk menampilkan data pada `GridView`, serta integrasi adapter dengan `MainActivity`.

Source code tersedia pada `Modul 2/Praktikum 2/Source Code` dan dokumentasi hasilnya pada `Modul 2/Praktikum 2/Screenshots`.

### Modul 3: Implementasi UI dan Layout Lanjutan

Modul 3 melanjutkan penggunaan layout dan komponen tampilan Android. Praktikum mencakup pembuatan project baru, implementasi `RelativeLayout`, pembuatan `GridView`, penggunaan `ImageAdapter`, serta pengelolaan tampilan aplikasi melalui `MainActivity`.

Materi yang dipelajari meliputi penyusunan komponen UI dalam XML, penyesuaian layout, pembuatan adapter, dan pengujian aplikasi pada emulator.

Source code tersedia pada `Modul 3/Praktikum 3/Source Code` dan screenshot pada `Modul 3/Praktikum 3/Screenshots`.

### Modul 4: Intent, Activity, dan Navigasi

Modul 4 membahas siklus dasar `Activity` serta navigasi dan penggunaan menu pada aplikasi Android. Praktikum mencakup `MainActivity`, `SecondActivity`, `Intent`, `Log`, `Logcat`, `AndroidManifest.xml`, dan menu opsi.

Materi utama meliputi perpindahan antar Activity, pengelolaan konfigurasi aplikasi, pembuatan menu melalui `main_menu.xml`, serta pencatatan dan pembacaan log pada proses aplikasi.

Source code tersedia pada `Modul 4/Praktikum 4/Source Code`, dengan latihan tambahan pada folder `Latihan`.

### Modul 5: Event Handling dan Perhitungan Sederhana

Modul 5 membahas penanganan event dan perpindahan antar Activity beserta pengiriman serta pengolahan data aplikasi. Praktikum dasar mencakup `MainActivity`, `SecondActivity`, resource `strings.xml`, dan konfigurasi `AndroidManifest.xml`.

Latihan tambahan mengimplementasikan aplikasi untuk menghitung luas lingkaran melalui `CircleAreaActivity`. Materi utamanya meliputi pencatatan dan pengolahan input, penanganan tombol, perhitungan matematika, perpindahan halaman, serta penampilan hasil.

Source code tersedia pada `Modul 5/Praktikum 5/Source Code` dan screenshot pada `Modul 5/Praktikum 5/Screenshots`, termasuk folder `Latihan`.

### Modul 6: Fragment dan Navigasi Antar Fragment

Modul 6 mengimplementasikan penggunaan `Fragment` pada aplikasi Android. Praktikum terdiri dari empat fragment:

- `FirstFragment` sebagai tampilan awal aplikasi.
- `SecondFragment` ditampilkan dari fragment pertama.
- `ThirdFragment` ditampilkan dari fragment kedua.
- `FourthFragment` ditampilkan dari fragment ketiga dan dapat kembali ke fragment pertama.

Konsep yang digunakan meliputi `FragmentManager`, `FrameLayout` sebagai container, `replace()` untuk mengganti fragment, `addToBackStack()` untuk mendukung navigasi kembali, dan penanganan tombol pada setiap layout fragment.

Source code tersedia pada `Modul 6/Praktikum 6/Source Code` dan screenshot pada `Modul 6/Praktikum 6/Screenshots`.

## Referensi

1. **Android Developer Documentation** - Dokumentasi resmi pengembangan Android.
2. **API Level and Android Versions** - Informasi mengenai berbagai versi Android dan level API-nya.
3. **Android Studio User Guide** - Panduan lengkap penggunaan Android Studio.

## Catatan

- Pastikan semua perangkat lunak yang dibutuhkan telah terinstal dengan benar.
- Ikuti setiap langkah praktikum dengan seksama untuk menghindari kesalahan.
- Jangan ragu untuk mencari referensi tambahan jika mengalami kesulitan.
