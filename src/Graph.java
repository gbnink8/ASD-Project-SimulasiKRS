public class Graph {
    private Vertex[] vertices;
    private int jumlahVertex;

    public Graph(int kapasitas) {
        vertices = new Vertex[kapasitas];
        jumlahVertex = 0;
    }

    public void addVertex(MataKuliah mk) {
        // Tambahkan vertex baru ke dalam array
    }

    public Vertex findVertex(String kodeMK) {
        // Cari vertex berdasarkan kode mata kuliah
        return null;
    }

    public void addEdge(String kodeMK, String kodePrasyarat) {
        // Cari kedua vertex berdasarkan kode MK
        // Hubungkan MK dengan prasyaratnya menggunakan Edge
    }

    public MataKuliah[] getPrasyarat(String kodeMK) {
        // Telusuri linked list prasyarat dari vertex
        // Kembalikan daftar prasyarat dalam bentuk array
        // Jika tidak ada prasyarat, kembalikan array kosong
        return null;
    }

    public MataKuliah[] getAllMataKuliah() {
        // Ambil seluruh data mata kuliah dari vertex
        // Kembalikan dalam bentuk array
        return null;
    }
}