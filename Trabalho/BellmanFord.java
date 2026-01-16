import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class BellmanFord implements GraphAlgorithm {

    int V;
    int[] distances;

    public void run(List<List<Integer>> graph) {
        this.V = graph.size();

        this.distances = new int[this.V];
        Arrays.fill(this.distances, Integer.MAX_VALUE);
        this.distances[0] = 0;

        for (int i = 0; i < this.V - 1; ++i) {
            for (int u = 0; u < this.V; ++u) {
                for (int v = 0; v < this.V; ++v) {
                    if (graph.get(u).get(v) != 0) {
                        int newDist = this.distances[u] + graph.get(u).get(v);
                        
                        if (newDist < this.distances[v]) {
                            this.distances[v] = newDist;
                        }
                    }
                }
            }
        }
    }

    public void print() {
        System.out.println("Distâncias mais curtas do vértice de origem:");
        for (int i = 0; i < this.V; ++i)
            System.out.println("Vértice " + i + ": " + this.distances[i]);
    }

    public boolean bellmanFord(List<List<Integer>> graph, List<Integer> d) {
        this.V = graph.size();

        Collections.fill(d, Integer.MAX_VALUE);
        d.set(this.V - 1, 0);

        for (int i = 0; i < this.V - 1; ++i) {
            for (int u = 0; u < this.V; ++u) {
                for (int v = 0; v < this.V; ++v) {
                    if (graph.get(u).get(v) != 0 && d.get(u) != Integer.MAX_VALUE &&
                            d.get(u) + graph.get(u).get(v) < d.get(v)) {
                        d.set(v, d.get(u) + graph.get(u).get(v));
                    }
                }
            }
        }

        // Não checaremos por ciclos negativos pois
        // estamos lidando com arestas de peso positivo
        return true;
    }
}