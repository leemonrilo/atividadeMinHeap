import java.util.*;

public class PrimMSTHeapPQ {

    static class Vertice {
        int id;
        int chave = Integer.MAX_VALUE;
        Integer pi = null;
        List<Aresta> adj = new ArrayList<>();
        boolean inHeap = true;

        Vertice(int id) {
            this.id = id;
        }
    }

    static class Aresta {
        int dest;
        int peso;

        Aresta(int dest, int peso) {
            this.dest = dest;
            this.peso = peso;
        }
    }

    public static void MSTPrim(List<Vertice> G, int r) {
        for (Vertice u : G) {
            u.chave = Integer.MAX_VALUE;
            u.pi = null;
            u.inHeap = true;
        }

        G.get(r).chave = 0;
        PriorityQueue<Vertice> Q = new PriorityQueue<>(Comparator.comparingInt(v -> v.chave));
        Q.addAll(G);

        while (!Q.isEmpty()) {
            Vertice u = Q.poll();
            u.inHeap = false;

            for (Aresta aresta : u.adj) {
                Vertice v = G.get(aresta.dest);
                
                if (v.inHeap && aresta.peso < v.chave) {
                    Q.remove(v); 
                    v.pi = u.id;
                    
                    v.chave = aresta.peso;
                    Q.add(v);
                }
            }
        }
    }

    private static void adicionarAresta(List<Vertice> grafo, int u, int v, int peso) {
        grafo.get(u).adj.add(new Aresta(v, peso));
        grafo.get(v).adj.add(new Aresta(u, peso));
    }

    private static void imprimirMST(List<Vertice> grafo) {
        System.out.println("Arestas da MST:");
        int pesoTotal = 0;
        
        for (Vertice v : grafo) {
            if (v.pi != null) {
                System.out.printf("%d - %d (peso: %d)\n", v.pi, v.id, v.chave);
                pesoTotal += v.chave;
            }
        }
        System.out.printf("Peso total da MST: %d\n", pesoTotal);
    }

    public static void main(String[] args) {
        List<Vertice> grafo = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            grafo.add(new Vertice(i));
        }
        
        adicionarAresta(grafo, 0, 1, 2);
        adicionarAresta(grafo, 0, 3, 6);
        adicionarAresta(grafo, 1, 2, 3);
        adicionarAresta(grafo, 1, 3, 8);
        adicionarAresta(grafo, 1, 4, 5);
        adicionarAresta(grafo, 2, 4, 7);
        adicionarAresta(grafo, 3, 4, 9);

        System.out.println("=== Algoritmo de Prim com Min-Heap (PriorityQueue) ===");
        System.out.println("Grafo com 5 vértices e 7 arestas");
        System.out.println("Vértice inicial: 0\n");

        long inicio = System.nanoTime();
        MSTPrim(grafo, 0);
        long fim = System.nanoTime();

        imprimirMST(grafo);
        
        System.out.printf("\nTempo de execução: %.3f ms\n", (fim - inicio) / 1_000_000.0);
        System.out.println("\nInformações dos vértices:");
        for (Vertice v : grafo) {
            System.out.printf("Vértice %d: chave=%d, pai=%s\n", 
                v.id, v.chave, v.pi == null ? "NIL" : v.pi);
        }
    }
}