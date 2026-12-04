
# Sistem Rekomendasi Pengambilan Kartu Rencana Studi (KRS)

Proyek 2 Mata Kuliah Algoritma dan Struktur Data  
Fakultas Ilmu Komputer, Universitas Brawijaya  
2026

## Anggota Kelompok

| Nama | NIM |
|---|---|
| Pristian Yhayhan Fazira | 255150701111040 |
| Chielstanayfa Aqiela | 255150707111073 |
| Gabriela Bening Kumala | 255150707111083 |

## Deskripsi Program

Sistem Rekomendasi Pengambilan KRS merupakan program berbasis Java yang membantu mahasiswa menentukan mata kuliah yang dapat diambil pada semester berikutnya berdasarkan riwayat kelulusan, semester penawaran, dan kelengkapan prasyarat mata kuliah.

Program mengimplementasikan struktur data Graph secara manual tanpa menggunakan library struktur data Graph bawaan Java.

## Fitur Program

- Pembacaan data mata kuliah dan prasyarat dari file CSV.
- Pembacaan riwayat kelulusan mahasiswa dari file TXT.
- Menu interaktif untuk memilih data mahasiswa.
- Pemeriksaan kesesuaian semester penawaran.
- Pemeriksaan prasyarat langsung dan tidak langsung.
- Rekomendasi mata kuliah yang dapat diambil.
- Informasi mata kuliah yang belum dapat diambil beserta alasannya.
- Perhitungan total SKS rekomendasi.
- Validasi masukan menu.

## Struktur Data

| Struktur Data | Implementasi |
|---|---|
| Directed Graph | Merepresentasikan hubungan prasyarat antar mata kuliah. |
| Adjacency List | Menyimpan hubungan antar vertex menggunakan linked list yang dibuat secara manual. |
| Array | Menyimpan data mata kuliah, vertex, riwayat kelulusan, dan hasil rekomendasi. |

Setiap mata kuliah direpresentasikan sebagai vertex, sedangkan hubungan prasyarat direpresentasikan sebagai edge berarah dari mata kuliah menuju prasyaratnya.

Contoh hubungan prasyarat:

    DAA → ASD → PLAN → PDAS

## Algoritma

### Depth First Search (DFS)

DFS digunakan untuk menelusuri seluruh prasyarat mata kuliah, baik langsung maupun tidak langsung. Array visited digunakan untuk mencegah kunjungan berulang terhadap vertex yang sama.

### Linear Search

Linear Search digunakan untuk mencari vertex berdasarkan kode mata kuliah dan memeriksa riwayat kelulusan mahasiswa.

### Algoritma Rekomendasi KRS

1. Mengambil seluruh data mata kuliah.
2. Melewati mata kuliah yang sudah lulus.
3. Memeriksa kesesuaian semester penawaran.
4. Menelusuri seluruh prasyarat menggunakan DFS.
5. Memeriksa kelulusan setiap prasyarat.
6. Mengelompokkan mata kuliah berdasarkan kelayakan pengambilan.
7. Menampilkan hasil rekomendasi, alasan, dan total SKS.

## Struktur Repository

    ASD-Project-SimulasiKRS/
    ├── data/
    │   ├── matakuliah.csv
    │   ├── prasyarat.csv
    │   ├── mhs_01.txt
    │   ├── mhs_02.txt
    │   └── mhs_03.txt
    ├── docs/
    ├── src/
    │   ├── MataKuliah.java
    │   ├── Mahasiswa.java
    │   ├── DataLoader.java
    │   ├── Vertex.java
    │   ├── Edge.java
    │   ├── Graph.java
    │   ├── RekomendasiKRS.java
    │   └── Main.java
    ├── .gitignore
    └── README.md

## Penjelasan Class

| Class | Fungsi |
|---|---|
| MataKuliah | Menyimpan informasi mata kuliah. |
| Mahasiswa | Menyimpan semester berikutnya dan riwayat kelulusan. |
| DataLoader | Membaca dan mengolah data masukan. |
| Vertex | Merepresentasikan simpul pada Graph. |
| Edge | Merepresentasikan hubungan prasyarat antar vertex. |
| Graph | Mengelola vertex, edge, dan penelusuran prasyarat menggunakan DFS. |
| RekomendasiKRS | Memproses dan menampilkan hasil rekomendasi. |
| Main | Mengintegrasikan seluruh class dan menjalankan menu interaktif. |

## Cara Menjalankan Program

Pastikan Java Development Kit (JDK) telah terpasang.

Jalankan perintah berikut melalui terminal pada folder utama project:

```bash
javac -d out src/*.java
java -cp out Main
```

Pilih menu 1, 2, atau 3 untuk menampilkan rekomendasi KRS
mahasiswa, dan pilih 0 untuk keluar dari program.

### 4. Pilih data mahasiswa

    ================================
         SIMULASI KRS MAHASISWA
    ================================
    1. Mahasiswa 01
    2. Mahasiswa 02
    3. Mahasiswa 03
    0. Keluar

## Hasil Pengujian

Program diuji menggunakan 37 data mata kuliah, 19 hubungan prasyarat, dan tiga berkas data mahasiswa.

| Data Mahasiswa | Semester | MK Bisa Diambil | MK Belum Bisa Diambil | Total SKS |
| mhs_01.txt | Genap | 12 | 4 | 36 |
| mhs_02.txt | Ganjil | 5 | 6 | 18 |
| mhs_03.txt | Ganjil | 9 | 0 | 28 |

Pengujian juga dilakukan terhadap pemilihan data mahasiswa, masukan tidak valid, dan perintah keluar.

Total SKS merupakan akumulasi SKS seluruh mata kuliah yang memenuhi kriteria rekomendasi, bukan batas maksimum pengambilan KRS.

## Kontribusi Anggota

| Anggota | Kontribusi |
|---|---|
| Pristian Yhayhan Fazira | Implementasi algoritma rekomendasi KRS, pemeriksaan kelulusan, kesesuaian semester, kelengkapan prasyarat, dan program utama versi awal. |
| Chielstanayfa Aqiela | Implementasi Directed Graph dan Adjacency List melalui class Vertex, Edge, dan Graph, serta pengelolaan hubungan prasyarat. |
| Gabriela Bening Kumala | Implementasi MataKuliah, Mahasiswa, DataLoader, algoritma DFS, menu interaktif, integrasi program, dan pengujian akhir. |

Penyusunan laporan dan dokumentasi dilakukan secara bersama-sama sesuai dengan pembagian tugas masing-masing anggota.

## Dokumentasi

Laporan proyek disimpan pada folder [docs](./docs).
