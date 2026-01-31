package maproutefinder;

import javafx.scene.control.TextArea;
import java.util.*;
import maproutefinder.Graph.Edge;

public class Dijkstra {

    static class Node implements Comparable<Node> {
        int city;
        int distance;

        Node(int city, int distance) {
            this.city = city;
            this.distance = distance;
        }

        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    public static void findShortestPathToOutput(Graph g, int start, int end, TextArea outputArea) {
        int[] dist = new int[g.vertices];
        int[] prev = new int[g.vertices];
        boolean[] visited = new boolean[g.vertices];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);

        dist[start] = 0;
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.city;

            if (visited[u]) continue;
            visited[u] = true;

            for (Edge e : g.adjList.get(u)) {
                int v = e.to;
                int weight = e.weight;

                if (!visited[v] && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    prev[v] = u;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }

        if (dist[end] == Integer.MAX_VALUE) {
            outputArea.appendText("No path from " + g.cityNames[start] + " to " + g.cityNames[end] + "\n");
        } else {
            outputArea.appendText("Shortest distance from " + g.cityNames[start] + " to " + g.cityNames[end] + ": " + dist[end] + "\n");
            outputArea.appendText("Path: ");
            printPath(prev, end, g, outputArea);
            outputArea.appendText("\n");
        }
    }

    private static void printPath(int[] prev, int at, Graph g, TextArea outputArea) {
        if (at == -1) return;
        printPath(prev, prev[at], g, outputArea);
        outputArea.appendText(g.cityNames[at] + " ");
    }
}
