import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }

    public int compareTo(Edge compareEdge) {
        return this.weight - compareEdge.weight;
    }
}

public class MetroNetwork {

    static int V = 7;

    static int find(int parent[], int i) {
        if (parent[i] == i)
            return i;
        return find(parent, parent[i]);
    }

    static void union(int parent[], int x, int y) {
        int xset = find(parent, x);
        int yset = find(parent, y);
        parent[xset] = yset;
    }

    static void kruskalMST(List<Edge> edges) {

        Collections.sort(edges);

        int parent[] = new int[V];

        for (int i = 0; i < V; i++)
            parent[i] = i;

        System.out.println("Minimum Spanning Tree:");

        for (Edge edge : edges) {

            int x = find(parent, edge.src);
            int y = find(parent, edge.dest);

            if (x != y) {
                System.out.println(
                        edge.src + " - " +
                        edge.dest + " : " +
                        edge.weight);

                union(parent, x, y);
            }
        }
    }

    public static void main(String[] args) {

        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0,1,8));
        edges.add(new Edge(0,2,12));
        edges.add(new Edge(0,3,10));
        edges.add(new Edge(1,2,5));
        edges.add(new Edge(1,4,7));
        edges.add(new Edge(2,5,6));
        edges.add(new Edge(3,6,4));
        edges.add(new Edge(4,5,8));
        edges.add(new Edge(5,6,9));

        kruskalMST(edges);
    }
}