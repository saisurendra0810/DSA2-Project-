import java.util.*;

public class CO4_BMTCShortestPath {

    static final int INF = 99999;

    static class Edge {
        int src, dest, weight;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }

    static String[] hub = {
        "MJC","KEM","JAY","KOR","WHF","HBR","MRT"
    };

    // Dijkstra Algorithm
    static void dijkstra(int[][] graph, int src) {
        // Your existing code
    }

    // Bellman-Ford Algorithm
    static void bellmanFord(List<Edge> edges, int V, int src) {
        // Your existing code
    }

    // Floyd-Warshall Algorithm
    static void floydWarshall(int[][] dist) {
        // Your existing code
    }

    public static void main(String[] args) {

        int V = 7;

        int[][] graph = new int[V][V];

        for (int i = 0; i < V; i++) {
            Arrays.fill(graph[i], INF);
            graph[i][i] = 0;
        }

        List<Edge> edges = new ArrayList<>();

        int[][] data = {
            {0,1,8},
            {0,2,5},
            {0,3,12},
            {2,3,4},
            {1,5,7},
            {1,4,10},
            {3,4,6},
            {3,6,9},
            {4,5,3},
            {5,6,11},
            {4,6,-3}
        };

        for (int[] e : data) {
            graph[e[0]][e[1]] = e[2];
            edges.add(new Edge(e[0], e[1], e[2]));
        }

        dijkstra(graph, 0);
        bellmanFord(edges, V, 0);
        floydWarshall(graph);
    }
}