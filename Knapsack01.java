import java.util.*;

public class Knapsack01 {

    /**
     * Returns indices (1-based) of items included in the optimal subset.
     */
    static List<Integer> knapsack01(int[] weights, int[] values, int W) {
        int n = weights.length;

        // DP table
        int[][] dp = new int[n + 1][W + 1];

        // Fill DP table
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {

                // Skip item i
                dp[i][w] = dp[i - 1][w];

                // Take item i if it fits
                if (weights[i - 1] <= w) {
                    int take = dp[i - 1][w - weights[i - 1]]
                             + values[i - 1];

                    dp[i][w] = Math.max(dp[i][w], take);
                }
            }
        }

        // Backtracking to find selected items
        List<Integer> chosen = new ArrayList<>();
        int w = W;

        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                chosen.add(i); // item i selected
                w -= weights[i - 1];
            }
        }

        Collections.reverse(chosen);

        System.out.println("Maximum Value = " + dp[n][W]);

        return chosen;
    }

    public static void main(String[] args) {

        // Items A-H
        int[] weights = {5, 8, 3, 10, 4, 6, 7, 2};
        int[] values  = {40, 50, 20, 70, 30, 35, 45, 15};

        int W = 24;

        List<Integer> chosen = knapsack01(weights, values, W);

        char[] itemNames = {'A','B','C','D','E','F','G','H'};

        int totalWeight = 0;
        int totalValue = 0;

        System.out.println("\nSelected Items:");

        for (int idx : chosen) {
            System.out.println(itemNames[idx - 1] +
                    " (Weight=" + weights[idx - 1] +
                    ", Value=" + values[idx - 1] + ")");

            totalWeight += weights[idx - 1];
            totalValue += values[idx - 1];
        }

        System.out.println("\nTotal Weight = " + totalWeight);
        System.out.println("Total Value  = " + totalValue);
    }
}