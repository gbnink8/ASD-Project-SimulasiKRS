
# Simulasi Rekomendasi KRS

Project akhir mata kuliah Algoritma dan Struktur Data (ASD).

## Deskripsi Project

Program simulasi rekomendasi KRS untuk menentukan mata kuliah
yang dapat diambil mahasiswa pada semester berikutnya berdasarkan
riwayat kelulusan, semester penawaran, dan prasyarat mata kuliah.

## Struktur Data

- Directed Graph (Graf Berarah)
- Adjacency List
- Singly Linked List
- Array

Struktur data graph dan linked list diimplementasikan secara
manual tanpa menggunakan Java Collections atau library graph.

## Struktur Folder

    ASD-Project-SimulasiKRS/
    ├── data/
    │   ├── matakuliah.csv
    │   ├── prasyarat.csv
    │   ├── mhs_01.txt
    │   ├── mhs_02.txt
    │   └── mhs_03.txt
    ├── docs/
    ├── src/
    │   ├── DataLoader.java
    │   ├── Edge.java
    │   ├── Graph.java
    │   ├── Mahasiswa.java
    │   ├── Main.java
    │   ├── MataKuliah.java
    │   ├── RekomendasiKRS.java
    │   └── Vertex.java
    ├── .gitignore
    └── README.md

## Pembagian Tugas

### Anggota 1 - Model dan Pengolahan Data

File:
- MataKuliah.java
- Mahasiswa.java
- DataLoader.java

Tugas:
- Setup repository dan struktur project.
- Membuat model mata kuliah dan mahasiswa.
- Membaca file CSV dan TXT.
- Melakukan pengujian pembacaan data.
- Finalisasi laporan.

### Anggota 2 - Implementasi Struktur Data

File:
- Vertex.java
- Edge.java
- Graph.java

Tugas:
- Implementasi directed graph menggunakan adjacency list.
- Membuat linked list prasyarat secara manual.
- Implementasi penambahan dan pencarian vertex.
- Implementasi penambahan edge.
- Mengambil daftar mata kuliah dan prasyarat.

Clue:
- Vertex menyimpan objek MataKuliah dan firstEdge.
- Edge menyimpan vertex tujuan dan referensi next.
- Graph menyimpan kumpulan vertex dalam array.
- Arah edge adalah mata kuliah menuju prasyaratnya.
- Jika tidak ada prasyarat, kembalikan array kosong.

### Anggota 3 - Algoritma Rekomendasi dan Program Utama

File:
- RekomendasiKRS.java
- Main.java

Tugas:
- Menghubungkan DataLoader dengan Graph.
- Menentukan mata kuliah yang dapat diambil.
- Mengecek kesesuaian semester dan riwayat kelulusan.
- Mengecek seluruh prasyarat mata kuliah.
- Menampilkan hasil rekomendasi beserta alasannya.

Clue:
- Gunakan method yang sudah tersedia pada DataLoader dan Graph.
- Gunakan sudahLulus() untuk mengecek riwayat kelulusan.
- Lewati mata kuliah yang sudah lulus.
- Perhatikan jenis semester ganjil, genap, dan keduanya.
- Mata kuliah dapat diambil jika ditawarkan pada semester
  berikutnya dan seluruh prasyaratnya sudah lulus.
- Urutan kolom prasyarat.csv adalah prasyarat, mata kuliah.
- Gunakan graph.addEdge(p[1], p[0]) saat memasukkan edge.

## Ketentuan Coding

- Tidak menggunakan ArrayList, LinkedList bawaan, HashMap,
  HashSet, TreeMap, TreeSet, atau library graph.
- Gunakan array dan struktur data buatan sendiri.
- Jangan mengubah nama method, parameter, atau return type
  yang sudah disepakati tanpa koordinasi.
- Lakukan commit secara berkala sesuai progress masing-masing.
- Lakukan testing sebelum push ke repository.

## Pembagian Laporan

Laporan dibuat dalam format PDF maksimal 3 halaman.

- Anggota 1: gambaran sistem dan pengolahan data.
- Anggota 2: detail struktur data yang digunakan.
- Anggota 3: detail algoritma yang digunakan.
- Seluruh anggota: pengujian dan evaluasi.
- Anggota 1: penggabungan dan finalisasi laporan.

Laporan akhir disimpan dalam folder docs/.

## Cara Menjalankan Program

Jalankan perintah berikut dari folder utama project:

    javac -d out src/*.java
    java -cp out Main

## Progress

- [x] Setup repository
- [x] Persiapan file data
- [x] Implementasi model data
- [x] Implementasi DataLoader
- [x] Testing pembacaan data
- [ ] Implementasi Graph
- [ ] Implementasi algoritma rekomendasi
- [ ] Integrasi program
- [ ] Testing keseluruhan
- [ ] Penyusunan laporan
