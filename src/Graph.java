public class Graph {
    private Vertex[] vertices;
    private int jumlahVertex;

    public Graph(int kapasitas) {
        vertices = new Vertex[kapasitas];
        jumlahVertex = 0;
    }

    public void addVertex(MataKuliah mk) {
        if (mk == null) {
            return;
        }

        if (jumlahVertex < vertices.length) {
            vertices[jumlahVertex] = new Vertex(mk);
            jumlahVertex++;
        }
    }

    public Vertex findVertex(String kodeMK) {
        for (int i = 0; i < jumlahVertex; i++) {
            if (vertices[i].mataKuliah.getKode().equalsIgnoreCase(kodeMK)) {
                return vertices[i];
            }
        }
        return null;
    }

    public void addEdge(String kodeMK, String kodePrasyarat) {
        Vertex asal = findVertex(kodeMK);
        Vertex tujuan = findVertex(kodePrasyarat);

        if (asal == null || tujuan == null) {
            return;
        }

        Edge edgeBaru = new Edge(tujuan);
        edgeBaru.next = asal.firstEdge;
        asal.firstEdge = edgeBaru;
    }

    public MataKuliah[] getPrasyarat(String kodeMK) {
        Vertex vertex = findVertex(kodeMK);

        if (vertex == null) {
            return new MataKuliah[0];
        }

        int jumlah = 0;
        Edge current = vertex.firstEdge;

        while (current != null) {
            jumlah++;
            current = current.next;
        }

        MataKuliah[] hasil = new MataKuliah[jumlah];

        current = vertex.firstEdge;
        int i = 0;

        while (current != null) {
            hasil[i] = current.tujuan.mataKuliah;
            i++;
            current = current.next;
        }
        return hasil;
    }

    public MataKuliah[] getAllMataKuliah() {
        MataKuliah[] hasil = new MataKuliah[jumlahVertex];
        
        for (int i = 0; i < jumlahVertex; i++){
            hasil[i] = vertices[i].mataKuliah;
        }
        return hasil;
    }
}