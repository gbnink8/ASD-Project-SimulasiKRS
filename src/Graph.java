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

        // Mengambil seluruh prasyarat langsung dan tidak langsung
    public MataKuliah[] getSemuaPrasyarat(String kodeMK) {
        Vertex awal = findVertex(kodeMK);

        if (awal == null) {
            return new MataKuliah[0];
        }

        boolean[] visited = new boolean[jumlahVertex];
        MataKuliah[] sementara = new MataKuliah[jumlahVertex];

        int jumlah = dfsPrasyarat(awal, visited, sementara, 0);

        MataKuliah[] hasil = new MataKuliah[jumlah];

        for (int i = 0; i < jumlah; i++) {
            hasil[i] = sementara[i];
        }

        return hasil;
    }

    // Menelusuri rantai prasyarat menggunakan DFS
    private int dfsPrasyarat(Vertex vertex, boolean[] visited,
                            MataKuliah[] hasil, int jumlah) {

        // Tandai vertex saat ini sudah dikunjungi
        for (int i = 0; i < jumlahVertex; i++) {
            if (vertices[i] == vertex) {
                visited[i] = true;
                break;
            }
        }

        Edge current = vertex.firstEdge;

        while (current != null) {
            Vertex tujuan = current.tujuan;

            for (int i = 0; i < jumlahVertex; i++) {
                if (vertices[i] == tujuan && !visited[i]) {

                    visited[i] = true;

                    // Telusuri prasyarat lebih dalam
                    jumlah = dfsPrasyarat(
                        tujuan, visited, hasil, jumlah
                    );

                    // Simpan mata kuliah prasyarat
                    hasil[jumlah] = tujuan.mataKuliah;
                    jumlah++;

                    break;
                }
            }

            current = current.next;
        }

        return jumlah;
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