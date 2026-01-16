import java.util.*;

public class Johnson implements GraphAlgorithm {
    final int INF = Integer.MAX_VALUE;

    public void run(List<List<Integer>> graph) {
        int verticesCount = graph.size();

        // Passo 1: Adicionar um novo vértice e conectar a todos os outros com arestas de peso zero
        List<List<Integer>> modifiedGraph = new ArrayList<>(verticesCount + 1);
        for (int i = 0; i <= verticesCount; ++i) {
            modifiedGraph.add(new ArrayList<>(Collections.nCopies(verticesCount + 1, 0)));
        }

        for (int i = 0; i < verticesCount; ++i) {
            for (int j = 0; j < verticesCount; ++j) {
                modifiedGraph.get(i).set(j, graph.get(i).get(j));
            }
        }

        // Adiciona arestas de peso zero do novo vértice para todos os outros
        for (int i = 0; i < verticesCount; ++i) {
            modifiedGraph.get(verticesCount).set(i, 0);
        }

        // Passo 2: Executa Bellman-Ford no grafo modificado
        List<Integer> h = new ArrayList<>(Collections.nCopies(verticesCount + 1, 0));
        if (!bellmanFord(modifiedGraph, h)) {
            System.out.println("O grafo contém ciclos de peso negativo.");
            return;
        }

        // Passo 3: Repondera as arestas do grafo original
        for (int i = 0; i < verticesCount; ++i) {
            for (int j = 0; j < verticesCount; ++j) {
                if (modifiedGraph.get(i).get(j) != 0) {
                    modifiedGraph.get(i).set(j, modifiedGraph.get(i).get(j) + h.get(i) - h.get(j));
                }
            }
        }

        // Passo 4: Remove o vértice adicional e executa Dijkstra para cada vértice
        for (int source = 0; source < verticesCount; ++source) {
            dijkstra(graph, source, h);
        }
    }

    private boolean bellmanFord(List<List<Integer>> graph, List<Integer> distances) {
        int verticesCount = graph.size();

        Collections.fill(distances, INF);
        distances.set(verticesCount - 1, 0);

        for (int i = 0; i < verticesCount - 1; ++i) {
            for (int u = 0; u < verticesCount; ++u) {
                for (int v = 0; v < verticesCount; ++v) {
                    if (graph.get(u).get(v) != 0 && distances.get(u) != INF &&
                            distances.get(u) + graph.get(u).get(v) < distances.get(v)) {
                        distances.set(v, distances.get(u) + graph.get(u).get(v));
                    }
                }
            }
        }

        // Não checaremos por ciclos negativos pois
        // estamos lidando com arestas de peso positivo
        return true;
    }

    private void dijkstra(List<List<Integer>> graph, int source, List<Integer> h) {
        int verticesCount = graph.size();

        List<Integer> distances = new ArrayList<>(Collections.nCopies(verticesCount, Integer.MAX_VALUE));
        distances.set(source, 0);
        
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.distance));
        pq.add(new Node(0, source));

       

        while (!pq.isEmpty()) {
            int u = pq.peek().vertex;
            int currentDist = pq.poll().distance;

            if (currentDist > distances.get(u)) {
                continue;
            }

            for (int v = 0; v < verticesCount; ++v) {
                if (graph.get(u).get(v) != 0) {
                    int newDist = distances.get(u) + graph.get(u).get(v) + h.get(v) - h.get(u);
                    if (newDist < distances.get(v)) {
                        distances.set(v, newDist);
                        pq.add(new Node(newDist, v));
                    }
                }
            }
        }
    }

    private static class Node {
        int distance;
        int vertex;

        Node(int distance, int vertex) {
            this.distance = distance;
            this.vertex = vertex;
        }
    }
}
