public class Main {
    public static void main(String[] args) {

        try {
            // Baca data mata kuliah menggunakan DataLoader
            MataKuliah[] daftarMK = DataLoader.loadMataKuliah("data/matakuliah.csv");
            System.out.println("Jumlah mata kuliah yang berhasil dibaca: " + daftarMK.length);
            // Baca data prasyarat menggunakan DataLoader
            String[][] daftarPrasyarat = DataLoader.loadPrasyarat("data/prasyarat.csv");

            // Buat objek Graph sesuai jumlah mata kuliah
            Graph graph = new Graph(daftarMK.length);

            // Masukkan seluruh mata kuliah sebagai vertex
            for (int i = 0; i < daftarMK.length; i++) {
                    graph.addVertex(daftarMK[i]);
            }
        // Masukkan hubungan prasyarat sebagai edge
        // Gunakan graph.addEdge(p[1], p[0])
        // karena kolom CSV berurutan prasyarat, mata kuliah
            for (int i = 0; i < daftarPrasyarat.length; i++){
                String[] p = daftarPrasyarat[i];
                graph.addEdge(p[1], p[0]);
            }
        // Tentukan file mahasiswa yang ingin diuji
            String fileMahasiswa = "data/mhs_03.txt";
        // Baca data mahasiswa menggunakan DataLoader
            Mahasiswa mahasiswa = DataLoader.loadMahasiswa(fileMahasiswa);
        // Panggil method tampilkanRekomendasi()
            RekomendasiKRS.tampilkanRekomendasi(graph, mahasiswa);
        } catch (java.io.IOException e) {
            // Tangani kemungkinan error pembacaan file
            System.out.println("Terjadi kesalahan saat membaca file.");
            System.out.println("Detail error: " + e.getMessage());
        }
    }
}
