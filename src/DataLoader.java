
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DataLoader {

    
    private static int hitungBaris(String path) throws IOException {
        int jumlah = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();

            String baris;
            while ((baris = br.readLine()) != null) {
                if (!baris.trim().isEmpty()) {
                    jumlah++;
                }
            }
        }

        return jumlah;
    }

    
    public static MataKuliah[] loadMataKuliah(String path)
            throws IOException {

        MataKuliah[] daftar = new MataKuliah[hitungBaris(path)];
        int index = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();

            String baris;
            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue;
                }

                String[] data = baris.split(";");

                String kode = data[0].trim();
                String nama = data[1].trim();
                int sks = Integer.parseInt(data[2].trim());
                int semester = Integer.parseInt(data[3].trim());
                String jenisSemester = data[4].trim();

                daftar[index] = new MataKuliah(
                    kode, nama, sks, semester, jenisSemester
                );

                index++;
            }
        }

        return daftar;
    }

    
    public static String[][] loadPrasyarat(String path)
            throws IOException {

        String[][] daftar = new String[hitungBaris(path)][2];
        int index = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();

            String baris;
            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue;
                }

                String[] data = baris.split(";");

                daftar[index][0] = data[0].trim();
                daftar[index][1] = data[1].trim();

                index++;
            }
        }

        return daftar;
    }

    
    public static Mahasiswa loadMahasiswa(String path)
            throws IOException {

        String semesterBerikutnya = "";
        String[] mataKuliahLulus = new String[0];

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String baris;

            while ((baris = br.readLine()) != null) {
                String[] data = baris.split("=", 2);

                if (data.length != 2) {
                    continue;
                }

                String key = data[0].trim();
                String value = data[1].trim();

                if (key.equals("semester_berikutnya")) {
                    semesterBerikutnya = value;
                } else if (key.equals("lulus")) {
                    if (!value.isEmpty()) {
                        mataKuliahLulus = value.split(",");

                        for (int i = 0; i < mataKuliahLulus.length; i++) {
                            mataKuliahLulus[i] = mataKuliahLulus[i].trim();
                        }
                    }
                }
            }
        }

        return new Mahasiswa(
            semesterBerikutnya, mataKuliahLulus
        );
    }
}
