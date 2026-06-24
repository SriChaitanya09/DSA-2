
public class FloydWarshall {

    static final int INF = 99999;

    public static void floydWarshall(int[][] graph, int V) {

        int[][] dist = new int[V][V];

        // Copy graph into distance matrix
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        // Floyd-Warshall Algorithm
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {

                    if (dist[i][k] != INF &&
                        dist[k][j] != INF &&
                        dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        // Print shortest path matrix
        System.out.println("All-Pairs Shortest Path Matrix:");

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {

                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int V = 6;

        int[][] graph = {
            // CHC DDR KRL GTR VKR TNE
            {0, 10, 15, INF, INF, INF}, // CHC
            {10, 0, 8, 18, INF, INF},   // DDR
            {15, 8, 0, 12, 5, INF},     // KRL
            {INF, 18, 12, 0, 7, 9},     // GTR
            {INF, INF, 5, 7, 0, 6},     // VKR
            {INF, INF, INF, 9, 6, 0}    // TNE
        };

        floydWarshall(graph, V);
    }
}