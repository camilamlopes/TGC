import java.util.*;

public class Dijkstra implements GraphAlgorithm {

    int V;
    int[] distances;

    private static class Node {
        int vertex;
        int distance;

        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    public void run(List<List<Integer>> graph) {
        int verticesCount = graph.size();

        this.distances = new int[verticesCount];
        Arrays.fill(this.distances, Integer.MAX_VALUE);
        this.distances[0] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.distance));
        pq.add(new Node(0, 0));

        while (!pq.isEmpty()) {
            int u = pq.poll().vertex;

            for (int v = 0; v < verticesCount; ++v) {
                if (graph.get(u).get(v) != 0) {
                    int newDist = this.distances[u] + graph.get(u).get(v);
                    if (newDist < this.distances[v]) {
                        this.distances[v] = newDist;
                        pq.add(new Node(v, this.distances[v]));
                    }
                }
            }
        }
    }

    public void print() {
        System.out.println("Distâncias mais curtas do vértice de origem:");
        for (int i = 0; i < this.V; ++i)
            System.out.println("Vértice " + 0 + ": " + this.distances[i]);
    }
}
