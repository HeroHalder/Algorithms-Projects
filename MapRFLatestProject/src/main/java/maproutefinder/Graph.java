package maproutefinder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import javafx.scene.control.TextArea;

class Graph {
    public int vertices;
    public String[] cityNames;
    public List<List<Edge>> adjList;

    Graph(int v) {
        vertices = v;
        cityNames = new String[v];
        adjList = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    void setCityName(int index, String name) {
        cityNames[index] = name;
    }

    void addEdge(int u, int v, int weight) {
        adjList.get(u).add(new Edge(v, weight));
        adjList.get(v).add(new Edge(u, weight)); // undirected
    }

    void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.print(cityNames[i] + " -> ");
            for (Edge e : adjList.get(i)) {
                System.out.print(cityNames[e.to] + "(" + e.weight + ") ");
            }
            System.out.println();
        }
    }

    void bfs(int start) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);

        System.out.print("BFS Traversal: ");
        while (!queue.isEmpty()) {
            int u = queue.poll();
            System.out.print(cityNames[u] + " ");
            for (Edge e : adjList.get(u)) {
                if (!visited[e.to]) {
                    visited[e.to] = true;
                    queue.add(e.to);
                }
            }
        }
        System.out.println();
    }

    void dfs(int start) {
        boolean[] visited = new boolean[vertices];
        System.out.print("DFS Traversal: ");
        dfsHelper(start, visited);
        System.out.println();
    }

    public void dfsHelper(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(cityNames[u] + " ");
        for (Edge e : adjList.get(u)) {
            if (!visited[e.to]) {
                dfsHelper(e.to, visited);
            }
        }
    }

    void primMST() {
        boolean[] selected = new boolean[vertices];
        int[] parent = new int[vertices];
        int[] key = new int[vertices];
        Arrays.fill(key, Integer.MAX_VALUE);
        key[0] = 0;
        parent[0] = -1;

        for (int count = 0; count < vertices - 1; count++) {
            int u = minKey(key, selected);
            selected[u] = true;

            for (Edge edge : adjList.get(u)) {
                if (!selected[edge.to] && edge.weight < key[edge.to]) {
                    parent[edge.to] = u;
                    key[edge.to] = edge.weight;
                }
            }
        }

        System.out.println("Minimum Spanning Tree (Prim's):");
        int totalCost = 0;
        for (int i = 1; i < vertices; i++) {
            System.out.println(cityNames[parent[i]] + " - " + cityNames[i] + " : " + key[i]);
            totalCost += key[i];
        }
        System.out.println("Total Cost: " + totalCost);
    }

    public int minKey(int[] key, boolean[] mstSet) {
        int min = Integer.MAX_VALUE, minIndex = -1;
        for (int v = 0; v < vertices; v++) {
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    public static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }
    public List<List<Edge>> getAdjList() {
    return adjList;
}

public String[] getCityNames() {
    return cityNames;
}

public int getVertexCount() {
    return vertices;
}

// BFS for GUI
public void bfsToOutput(int start, TextArea output) {
    boolean[] visited = new boolean[vertices];
    Queue<Integer> queue = new LinkedList<>();
    visited[start] = true;
    queue.add(start);
    while (!queue.isEmpty()) {
        int u = queue.poll();
        output.appendText(cityNames[u] + " ");
        for (Edge e : adjList.get(u)) {
            if (!visited[e.to]) {
                visited[e.to] = true;
                queue.add(e.to);
            }
        }
    }
    output.appendText("\n");
}

// DFS for GUI
public void dfsToOutput(int start, TextArea output) {
    boolean[] visited = new boolean[vertices];
    dfsHelperOutput(start, visited, output);
    output.appendText("\n");
}

private void dfsHelperOutput(int u, boolean[] visited, TextArea output) {
    visited[u] = true;
    output.appendText(cityNames[u] + " ");
    for (Edge e : adjList.get(u)) {
        if (!visited[e.to]) {
            dfsHelperOutput(e.to, visited, output);
        }
    }
}
public void primMSTToOutput(TextArea output) {
    boolean[] selected = new boolean[vertices];
    int[] parent = new int[vertices];
    int[] key = new int[vertices];
    Arrays.fill(key, Integer.MAX_VALUE);
    key[0] = 0;
    parent[0] = -1;

    for (int count = 0; count < vertices - 1; count++) {
        int u = minKey(key, selected);
        selected[u] = true;

        for (Edge edge : adjList.get(u)) {
            if (!selected[edge.to] && edge.weight < key[edge.to]) {
                parent[edge.to] = u;
                key[edge.to] = edge.weight;
            }
        }
    }

    int totalCost = 0;
    for (int i = 1; i < vertices; i++) {
        output.appendText(cityNames[parent[i]] + " - " + cityNames[i] + " : " + key[i] + "\n");
        totalCost += key[i];
    }
    output.appendText("Total Cost: " + totalCost + "\n");
}

public void printGraphToOutput(TextArea outputArea) {
    for (int i = 0; i < vertices; i++) {
        outputArea.appendText(cityNames[i] + " -> ");
        for (Edge e : adjList.get(i)) {
            outputArea.appendText(cityNames[e.to] + "(" + e.weight + ") ");
        }
        outputArea.appendText("\n");
    }
}



}