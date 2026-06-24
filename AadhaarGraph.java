import java.util.*;

public class AadhaarGraph {

    static void dfs(int node, boolean[] visited, ArrayList<ArrayList<Integer>> graph, List<Integer> component) {
        visited[node] = true;
        component.add(node);

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, graph, component);
            }
        }
    }

    public static void main(String[] args) {

        int V = 9; // c1 to c9

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        // Edges:
        // c1-c2, c2-c3, c3-c1
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(1).add(2);
        graph.get(2).add(1);

        graph.get(2).add(0);
        graph.get(0).add(2);

        // c4-c5
        graph.get(3).add(4);
        graph.get(4).add(3);

        // c6-c7
        graph.get(5).add(6);
        graph.get(6).add(5);

        // c7-c8
        graph.get(6).add(7);
        graph.get(7).add(6);

        // c8-c6
        graph.get(7).add(5);
        graph.get(5).add(7);

        boolean[] visited = new boolean[V];
        int components = 0;

        System.out.println("Connected Components:");

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                List<Integer> component = new ArrayList<>();
                dfs(i, visited, graph, component);

                components++;

                System.out.print("Component " + components + ": ");
                for (int node : component) {
                    System.out.print("c" + (node + 1) + " ");
                }

                System.out.println("(Size = " + component.size() + ")");
            }
        }

        System.out.println("\nTotal Connected Components = " + components);
    }
}