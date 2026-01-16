import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GraphGenerator {

    public List<List<Integer>> generateGraph(int vertices, int edges) {
        List<List<Integer>> graph = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; ++i) {
            List<Integer> row = new ArrayList<>(vertices);
            for (int j = 0; j < vertices; ++j) {
                row.add(0);
            }
            graph.add(row);
        }

        Random rand = new Random(System.currentTimeMillis());

        // Gerando um grafo conexo sequencialmente
        for (int i = 1; i < vertices; ++i) {
            int weight = rand.nextInt(100) + 1; // Valor aleatório entre 1 e 100
            graph.get(i - 1).set(i, weight);
            graph.get(i).set(i - 1, weight);
        }

        // Adicionando arestas restantes
        int count = vertices - 1;
        while (count < edges) {
            int i = rand.nextInt(vertices);
            int j = rand.nextInt(vertices);

            // Aleatorizando as arestas restantes
            if (i != j && graph.get(i).get(j) == 0) {
                int weight = rand.nextInt(100) + 1; // Valor aleatório entre 1 e 100
                graph.get(i).set(j, weight);
                graph.get(j).set(i, weight);
                count++;
            }
        }

        return graph;
    }
}
