
public class Mahasiswa {

    private String semesterBerikutnya;
    private String[] mataKuliahLulus;

    public Mahasiswa(String semesterBerikutnya,
                     String[] mataKuliahLulus) {
        this.semesterBerikutnya = semesterBerikutnya;
        this.mataKuliahLulus = mataKuliahLulus;
    }

    public String getSemesterBerikutnya() {
        return semesterBerikutnya;
    }

    public String[] getMataKuliahLulus() {
        return mataKuliahLulus;
    }

    public boolean sudahLulus(String kodeMK) {
        for (int i = 0; i < mataKuliahLulus.length; i++) {
            if (mataKuliahLulus[i].equalsIgnoreCase(kodeMK)) {
                return true;
            }
        }
        return false;
    }

    public int getJumlahLulus() {
        return mataKuliahLulus.length;
    }
}
