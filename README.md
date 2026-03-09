# Kumpulan Tugas Modul Java - Pak Mujib

Repositori ini berisi kumpulan tugas dan latihan pemrograman berorientasi objek menggunakan bahasa Java, berdasarkan modul pembelajaran dari Pak Mujib. Semua ini dikerjakan sebagai bagian dari Tugas Sekolah.

## 📁 Struktur Direktori

Setiap folder dalam repositori ini mewakili satu proyek untuk menjawab soal dari bab tertentu dalam modul. Terdapat puluhan *project* yang mencakup materi dari Bab 2 hingga Bab 18.

Contoh penamaan direktori:
- `bab2soal1/` - Jawaban untuk Bab 2, Soal 1
- `Bab5Soal2/` - Jawaban untuk Bab 5, Soal 2
- `Bab10Soal1/` - Jawaban untuk Bab 10, Soal 1
- dan seterusnya...

## ⚙️ Teknologi dan Konfigurasi

Semua proyek di dalam repositori ini dikonfigurasi menggunakan **Maven**. Anda dapat melihat adanya struktur direktori `srcX/` dan file `pom.xml` pada masing-masing folder *project*.

- **Bahasa**: Java
- **Build Tool**: Maven

## 🚀 Cara Menjalankan

Karena setiap folder merupakan proyek Maven yang berdiri sendiri (*independent*), Anda dapat menjalankannya dengan cara masuk ke direktori tersebut terlebih dahulu.

1. Buka terminal atau *command prompt*.
2. Arahkan direktori (cd) ke folder tugas yang ingin dijalankan. Contoh:
   ```bash
   cd Bab10Soal1
   ```
3. Lakukan proses *build* atau kompilasi via Maven jika diperlukan:
   ```bash
   mvn clean install
   ```
4. Anda dapat menjalankan aplikasi melalui *Integrated Development Environment* (IDE) favorit Anda seperti **IntelliJ IDEA**, **Apache NetBeans**, **Eclipse**, atau **VS Code** dengan cara *Open Project* ke dalam folder soal spesifik tersebut.

---
*Repository ini dibuat untuk mengarsipkan dan mempelajari modul Java secara sistematis.*
