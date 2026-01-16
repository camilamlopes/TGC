import java.util.List;

public class FloydWarshaw implements GraphAlgorithm {
    int V;
    int[][] distances;
    final int INF = Integer.MAX_VALUE;

    public void run(List<List<Integer>> graph) {
        this.V = graph.size();
        this.distances = new int[this.V][this.V];

        // Inicializa a matriz de distâncias com os valores do grafo
        for (int i = 0; i < this.V; i++) {
            for (int j = 0; j < this.V; j++) {
                this.distances[i][j] = graph.get(i).get(j);
            }
        }

        // Aplica o algoritmo de Floyd-Warshall
        for (int k = 0; k < this.V; k++) {
            for (int i = 0; i < this.V; i++) {
                for (int j = 0; j < this.V; j++) {
                    if (this.distances[i][k] != Integer.MAX_VALUE && this.distances[k][j] != Integer.MAX_VALUE &&
                            this.distances[i][k] + this.distances[k][j] < this.distances[i][j]) {
                        this.distances[i][j] = this.distances[i][k] + this.distances[k][j];
                    }
                }
            }
        }
    }

     // Imprime as distâncias mínimas entre todos os pares de vértices
    public void print() {   
        for (int i = 0; i < this.V; i++) {
            for (int j = 0; j < this.V; j++) {
                System.out.print(this.distances[i][j] == Integer.MAX_VALUE ? "INF" : this.distances[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
