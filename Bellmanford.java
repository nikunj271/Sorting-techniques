import java.util.Arrays;

public class Bellmanford {
    static class Edge {
        int source, destination, weight;

        public Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    static void bellmanFord(int graphSize, Edge[] edges, int source, int destination, int viaNode) {
        int[] distance = new int[graphSize];
        Arrays.fill(distance, Integer.MIN_VALUE);
        distance[source] = 0;

        // Relax edges repeatedly
        for (int i = 0; i < graphSize - 1; i++) {
            for (Edge edge : edges) {
                int u = edge.source;
                int v = edge.destination;
                int w = edge.weight;

                if (distance[u] != Integer.MIN_VALUE && distance[u] + w > distance[v]) {
                    distance[v] = distance[u] + w;
                }
            }
        }

        // Check for negative cycles
        for (Edge edge : edges) {
            int u = edge.source;
            int v = edge.destination;
            int w = edge.weight;

            if (distance[u] != Integer.MIN_VALUE && distance[u] + w > distance[v]) {
                System.out.println("Graph contains a negative cycle. Cannot find longest path.");
                return;
            }
        }

        // Print the longest path to the destination via the given node
        System.out.println("Longest path from " + source + " to " + destination + " via " + viaNode + ": " + distance[destination]);
    }

    public static void main(String[] args) {
        int graphSize = 4;
        Edge[] edges = {
                new Edge(0, 1, 5),
                new Edge(0, 2, 4),
                new Edge(1, 3, 3),
                new Edge(2, 1, 6),
                new Edge(2, 3, 7),
                new Edge(3, 0, 2),
                new Edge(3, 2, 1)
        };

        int source = 0;
        int destination = 3;
        int viaNode = 2;

        bellmanFord(graphSize, edges, source, destination, viaNode);
    }
}
