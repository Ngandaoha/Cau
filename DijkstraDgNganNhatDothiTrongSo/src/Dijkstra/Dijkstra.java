package Dijkstra;

import java.util.*;

public class Dijkstra {

    // Cạnh của đồ thị
    static class Edge {
        int to, weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    // Đỉnh trong PriorityQueue
    static class Node implements Comparable<Node> {
        int v, dist;

        Node(int v, int dist) {
            this.v = v;
            this.dist = dist;
        }

        @Override
        public int compareTo(Node o) {
            return Integer.compare(this.dist, o.dist);
        }
    }

    // Thuật toán Dijkstra
    static int[] dijkstra(List<List<Edge>> graph, int s) {
        int n = graph.size();
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(s, 0));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();
            int u = cur.v;

            if (visited[u]) continue;
            visited[u] = true;

            for (Edge e : graph.get(u)) {
                int v = e.to;
                int w = e.weight;

                if (!visited[v] && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }
        return dist;
    }

    // Test
    public static void main(String[] args) {
        int V = 5;
        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < V; i++)
            graph.add(new ArrayList<>());

        graph.get(0).add(new Edge(1, 10));
        graph.get(0).add(new Edge(4, 5));
        graph.get(1).add(new Edge(2, 1));
        graph.get(4).add(new Edge(1, 3));
        graph.get(4).add(new Edge(3, 2));
        graph.get(3).add(new Edge(2, 6));

        int source = 0;
        int[] dist = dijkstra(graph, source);

        System.out.println("Khoảng cách ngắn nhất từ đỉnh " + source + ":");
        for (int i = 0; i < V; i++)
            System.out.println(source + " -> " + i + " = " + dist[i]);
    }
}
