import java.util.*;

public class OPF implements GraphAlgorithm {
    private static class Node {
        int distance;
        int vertex;

        Node(int distance, int vertex) {
            this.distance = distance;
            this.vertex = vertex;
        }
    }

    public void run(List<List<Integer>> graph) {
        int verticesCount = graph.size();

        List<Integer> distances = new ArrayList<>(Collections.nCopies(verticesCount, Integer.MAX_VALUE));
        distances.set(0, 0);

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.distance));
        pq.add(new Node(0, 0));

        while (!pq.isEmpty()) {
            int u = pq.peek().vertex;
            int currentDist = pq.poll().distance;

            if (currentDist > distances.get(u)) {
                continue;
            }

            for (int v = 0; v < verticesCount; ++v) {
                if (graph.get(u).get(v) != 0) {
                    // Em vez de somar as distâncias, dessa vez pegamos a maior delas
                    int newDist = Math.max(distances.get(u), graph.get(u).get(v));
                    if (newDist < distances.get(v)) {
                        distances.set(v, newDist);
                        pq.add(new Node(newDist, v));
                    }
                }
            }
        }
    }
}
