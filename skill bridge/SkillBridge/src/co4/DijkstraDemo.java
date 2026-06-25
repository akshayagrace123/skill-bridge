package co4;

import java.util.Arrays;

public class DijkstraDemo {

    public static void shortestPath(int graph[][],
                                    int source) {

        int n = graph.length;

        int dist[] = new int[n];

        boolean visited[] =
                new boolean[n];

        Arrays.fill(dist,
                Integer.MAX_VALUE);

        dist[source] = 0;

        for (int count = 0;
             count < n - 1;
             count++) {

            int u = -1;

            for (int i = 0; i < n; i++) {

                if (!visited[i] &&
                        (u == -1 ||
                         dist[i] < dist[u]))
                    u = i;
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {

                if (graph[u][v] != 0 &&
                        dist[u] +
                        graph[u][v]
                        < dist[v]) {

                    dist[v] =
                            dist[u]
                            + graph[u][v];
                }
            }
        }

        System.out.println(
                "Shortest Paths");

        for (int i = 0; i < n; i++)
            System.out.println(
                    source +
                    " -> " + i +
                    " = " + dist[i]);
    }
}