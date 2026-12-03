public class RekomendasiKRS {

    public static void tampilkanRekomendasi(
        Graph graph, Mahasiswa mahasiswa
    ) {
        // Ambil seluruh mata kuliah dari graph
        MataKuliah[] daftarMK = graph.getAllMataKuliah();

        if(daftarMK ==null){
            System.out.println("Daftar mata kuliah belum tersedia.");
            return;
        }

        // Lewati mata kuliah yang sudah lulus

        // Cek kesesuaian semester (ganjil, genap, atau keduanya)
        String semesterBerikutnya = mahasiswa.getSemesterBerikutnya().trim();
        MataKuliah[] daftarMKYangBisaDiambil = new MataKuliah[daftarMK.length];
        MataKuliah[] daftarMKYangBelumBisaDiambil = new MataKuliah[daftarMK.length];
        String[] alasan = new String[daftarMK.length];

        int jumlahBisaDiambil = 0;
        int jumlahBelumBisaDiambil = 0;
        int totalSKS = 0;

        for (int i = 0; i < daftarMK.length; i++) {
            MataKuliah mk = daftarMK[i];

            if (mk == null) {
                continue;
            }

            // Lewati mata kuliah yang sudah lulus
            if (mahasiswa.sudahLulus(mk.getKode())) {
                continue;
            }

            // Cek kesesuaian semester
            String jenisSemester = mk.getJenisSemester().trim();
           
            boolean semesterSesuai = jenisSemester.equalsIgnoreCase("KEDUA") || jenisSemester.equalsIgnoreCase("KEDUANYA") || jenisSemester.equalsIgnoreCase(semesterBerikutnya);
            if (!semesterSesuai){
                continue;
            }
        // Cek apakah seluruh prasyarat sudah lulus
        MataKuliah[] daftarPrasyarat = graph.getPrasyarat(mk.getKode());
        if (daftarPrasyarat == null){
            System.out.println("Daftar prasyarat  " + mk.getKode() + " belum tersedia.");
            return;
        }
        String prasyaratBelumLulus = "";
        int jumlahPrasyaratBelumLulus = 0;

        for(int j = 0; j < daftarPrasyarat.length; j++){
            MataKuliah prasyarat = daftarPrasyarat[j];
            if(prasyarat == null){
                continue;
            }
            if(!mahasiswa.sudahLulus(prasyarat.getKode())){
                if(jumlahPrasyaratBelumLulus > 0){
                    prasyaratBelumLulus += ", ";
                }
                prasyaratBelumLulus += prasyarat.getKode()+ " - " + prasyarat.getNama();
                jumlahPrasyaratBelumLulus++;
            }
        }

        if (jumlahPrasyaratBelumLulus == 0) {
            daftarMKYangBisaDiambil[jumlahBisaDiambil] = mk;
            jumlahBisaDiambil++;
            totalSKS += mk.getSks();
        } else {
            daftarMKYangBelumBisaDiambil[jumlahBelumBisaDiambil] = mk;
            alasan[jumlahBelumBisaDiambil] = prasyaratBelumLulus;
            jumlahBelumBisaDiambil++;
        }
    }
        // Tampilkan daftar MK yang bisa diambil beserta SKS
        System.out.println("\nREKOMENDASI MATA KULIAH KRS");
        System.out.println("Semester berikutnya: " + semesterBerikutnya);
        System.out.println("\nMATA KULIAH BISA DIAMBIL:");
        if (jumlahBisaDiambil == 0) {
            System.out.println("  Tidak ada mata kuliah yang bisa diambil.");
        }else{
            for (int indeksBisaDiambil = 0; indeksBisaDiambil < jumlahBisaDiambil; indeksBisaDiambil++) {
                MataKuliah mataKuliahBisa = daftarMKYangBisaDiambil[indeksBisaDiambil];
                System.out.println((indeksBisaDiambil + 1) + ". " + mataKuliahBisa.getKode()
                        + " - " + mataKuliahBisa.getNama()
                        + " (" + mataKuliahBisa.getSks() + " SKS)");
            }
        }
        // Tampilkan daftar MK yang belum bisa diambil
        // beserta prasyarat yang belum lulus
        System.out.println("\nMATA KULIAH BELUM BISA DIAMBIL:");
        if (jumlahBelumBisaDiambil == 0) {
            System.out.println("  Tidak ada mata kuliah yang terhalang prasyarat.");
        } else {
            for (int indeksBelumBisaDiambil = 0; indeksBelumBisaDiambil < jumlahBelumBisaDiambil; indeksBelumBisaDiambil++) {
                MataKuliah mataKuliahBelumBisa = daftarMKYangBelumBisaDiambil[indeksBelumBisaDiambil];
                System.out.println((indeksBelumBisaDiambil + 1) + ". " + mataKuliahBelumBisa.getKode() + " - " + mataKuliahBelumBisa.getNama() + " (" + mataKuliahBelumBisa.getSks() + " SKS)");
                System.out.println("   Prasyarat belum lulus: " + alasan[indeksBelumBisaDiambil]);
            }
        }
        System.out.println("\nRINGKASAN REKOMENDASI KRS");
        System.out.println("Jumlah mata kuliah yang bisa diambil: " + jumlahBisaDiambil);
        System.out.println("Jumlah mata kuliah yang belum bisa diambil: " + jumlahBelumBisaDiambil);
        System.out.println("Total SKS yang bisa diambil: " + totalSKS);
    }
}
