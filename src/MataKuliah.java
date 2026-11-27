public class MataKuliah {

    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String jenisSemester;

    public MataKuliah(String kode, String nama, int sks,
                      int semester, String jenisSemester) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.jenisSemester = jenisSemester;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    public String getJenisSemester() {
        return jenisSemester;
    }
}
