
public class Knapsack01 {

    public static void main(String[] args) {

        int[] weight = {1, 2, 3};
        int[] profit = {6, 10, 12};

        int capacity = 5;

        int n = weight.length;

        // Create DP table
        int[][] dp = new int[n + 1][capacity + 1];

        // Fill DP table
        for (int i = 1; i <= n; i++) {

            for (int w = 1; w <= capacity; w++) {

                if (weight[i - 1] <= w) {

                    dp[i][w] = Math.max(

                        profit[i - 1] +
                        dp[i - 1][w - weight[i - 1]],

                        dp[i - 1][w]
                    );

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("Maximum Profit: "
                           + dp[n][capacity]);
    }
}
