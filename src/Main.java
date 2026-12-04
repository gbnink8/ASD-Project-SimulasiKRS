import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            // Membaca data mata kuliah
            MataKuliah[] daftarMK =
                DataLoader.loadMataKuliah("data/matakuliah.csv");

            System.out.println("Jumlah mata kuliah yang berhasil dibaca: "
                + daftarMK.length);

            // Membaca data prasyarat
            String[][] daftarPrasyarat =
                DataLoader.loadPrasyarat("data/prasyarat.csv");

            System.out.println("Jumlah prasyarat yang berhasil dibaca: "
                + daftarPrasyarat.length);

            // Membuat Graph
            Graph graph = new Graph(daftarMK.length);

            // Memasukkan mata kuliah sebagai vertex
            for (int i = 0; i < daftarMK.length; i++) {
                graph.addVertex(daftarMK[i]);
            }

            // Memasukkan hubungan prasyarat sebagai edge
            for (int i = 0; i < daftarPrasyarat.length; i++) {
                String[] p = daftarPrasyarat[i];
                graph.addEdge(p[1], p[0]);
            }

            // Menu pemilihan mahasiswa
            while (true) {
                System.out.println("\n================================");
                System.out.println("     SIMULASI KRS MAHASISWA");
                System.out.println("================================");
                System.out.println("1. Mahasiswa 01");
                System.out.println("2. Mahasiswa 02");
                System.out.println("3. Mahasiswa 03");
                System.out.println("0. Keluar");
                System.out.print("Masukkan pilihan: ");

                String pilihan = input.nextLine().trim();
                String fileMahasiswa;

                switch (pilihan) {
                    case "1":
                        fileMahasiswa = "data/mhs_01.txt";
                        break;

                    case "2":
                        fileMahasiswa = "data/mhs_02.txt";
                        break;

                    case "3":
                        fileMahasiswa = "data/mhs_03.txt";
                        break;

                    case "0":
                        System.out.println("Program selesai.");
                        return;

                    default:
                        System.out.println("Pilihan tidak valid!");
                        continue;
                }

                // Membaca data mahasiswa
                Mahasiswa mahasiswa =
                    DataLoader.loadMahasiswa(fileMahasiswa);

                // Menampilkan rekomendasi KRS
                RekomendasiKRS.tampilkanRekomendasi(graph, mahasiswa);
            }

        } catch (java.io.IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file.");
            System.out.println("Detail error: " + e.getMessage());
        }
    }
}