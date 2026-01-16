import java.io.*;
import java.util.*;

public class Main {

    public static boolean fileExists(String filename) {
        File file = new File(filename);
        return file.exists();
    }

    public static void graphToCSV(List<List<Integer>> graph, String filename) {
        if (fileExists(filename)) {
            System.err.println("File already exists: " + filename);
            return;
        }

        try (PrintWriter file = new PrintWriter(new FileWriter(filename))) {
            for (List<Integer> row : graph) {
                for (int i = 0; i < row.size(); ++i) {
                    file.print(row.get(i));
                    if (i < row.size() - 1) {
                        file.print(",");
                    }
                }
                file.println();
            }
        } catch (IOException e) {
            System.err.println("Error creating/opening file: " + filename);
        }
    }

    public static List<List<Integer>> readCSV(String filename) {
        List<List<Integer>> graph = new ArrayList<>();
        try (BufferedReader file = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = file.readLine()) != null) {
                List<Integer> row = new ArrayList<>();
                StringTokenizer tokenizer = new StringTokenizer(line, ",");
                while (tokenizer.hasMoreTokens()) {
                    row.add(Integer.parseInt(tokenizer.nextToken()));
                }
                graph.add(row);
            }
        } catch (IOException e) {
            System.err.println("Error: Unable to open file " + filename);
        }

        return graph;
    }

    public static <T extends GraphAlgorithm> void measureAlgorithmTime(T algorithm, List<List<Integer>> graph) {
        long start, end;
        double duration;

        start = System.currentTimeMillis();
        algorithm.run(graph);
        end = System.currentTimeMillis();

        duration = (end - start) / 1000.0;

        System.out.println(algorithm.getClass().getSimpleName() + ", Tempo: " + duration + " segundos ou " + (end - start) + "ms");
    }

    public static void main(String[] args) {
        GraphGenerator graphGenerator = new GraphGenerator();

        int y = 1; // Contador de grafos

        for (int x = 1; x <= 5; ++x) {
            int vertices = (int) Math.pow(5, x);

            List<Integer> edgesValues = new ArrayList<>();
            int minEdgeCount = vertices - 1;
            int maxEdgeCount = (vertices * (vertices - 1)) / 2;
            edgesValues.add(minEdgeCount);
            edgesValues.add(maxEdgeCount);

            for (int i = 1; i < 4; ++i) {
                edgesValues.add(minEdgeCount + (maxEdgeCount - minEdgeCount) / 4 * i);
            }
            edgesValues.sort(Comparator.naturalOrder());

            for (int edges : edgesValues) {
                long start = System.currentTimeMillis();
                List<List<Integer>> graph = graphGenerator.generateGraph(vertices, edges);
                graphToCSV(graph, "Graphs/Graph_" + y + ".csv");

                long end = System.currentTimeMillis();
                double duration = (end - start) / 1000.0;

                System.out.println("Graph " + y + ", Time: " + duration + " seconds or " + (end - start) + "ms");
                System.out.println("Vertices: " + vertices + ", Edges: " + edges);
                y++;

                Dijkstra dijkstra = new Dijkstra();
                measureAlgorithmTime(dijkstra, graph);

                BellmanFord bellmanFord = new BellmanFord();
                measureAlgorithmTime(bellmanFord, graph);

                FloydWarshaw floydWarshaw = new FloydWarshaw();
                measureAlgorithmTime(floydWarshaw, graph);

                Johnson johnson = new Johnson();
                measureAlgorithmTime(johnson, graph);

                OPF opf = new OPF();
                measureAlgorithmTime(opf, graph);
                System.out.println();
            }
        }
    }
}