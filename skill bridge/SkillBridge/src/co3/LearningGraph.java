package co3;

import java.util.*;

public class LearningGraph {

    private int vertices;
    private LinkedList<Integer>[] adj;

    public LearningGraph(int v) {

        vertices = v;

        adj = new LinkedList[v];

        for (int i = 0; i < v; i++)
            adj[i] = new LinkedList<>();
    }

    public void addEdge(int src,
                        int dest) {

        adj[src].add(dest);
    }

    public void bfs(int start) {

        boolean visited[] =
                new boolean[vertices];

        Queue<Integer> q =
                new LinkedList<>();

        visited[start] = true;
        q.add(start);

        while (!q.isEmpty()) {

            int node = q.poll();

            System.out.print(node + " ");

            for (int next : adj[node]) {

                if (!visited[next]) {
                    visited[next] = true;
                    q.add(next);
                }
            }
        }
    }
}