
import java.util.*;

public class FractionalKnapsack {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Accept number of items
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] weight = new int[n];
        int[] profit = new int[n];

        // Accept weights
        System.out.println("Enter weights of items:");
        for (int i = 0; i < n; i++) {
            weight[i] = sc.nextInt();
        }

        // Accept profits
        System.out.println("Enter profits of items:");
        for (int i = 0; i < n; i++) {
            profit[i] = sc.nextInt();
        }

        // Accept knapsack capacity
        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();

        double totalProfit = 0;

        // Calculate profit per unit weight
        double[] 
         = new double[n];

        for (int i = 0; i < n; i++) {
            ratio[i] = (double) profit[i] / weight[i];
        }

        // Sort items by highest ratio
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (ratio[i] < ratio[j]) {

                    double temp = ratio[i];
                    ratio[i] = ratio[j];
                    ratio[j] = temp;

                    int t = weight[i];
                    weight[i] = weight[j];
                    weight[j] = t;

                    t = profit[i];
                    profit[i] = profit[j];
                    profit[j] = t;
                }
            }
        }

        // Select items
        for (int i = 0; i < n; i++) {

            if (capacity == 0) {
                break;
            }

            if (weight[i] <= capacity) {

                totalProfit += profit[i];
                capacity -= weight[i];

            } else {

                totalProfit += ratio[i] * capacity;
                capacity = 0;
                break;
            }
        }

        System.out.println("Maximum Profit: " + totalProfit);

        sc.close();
    }
}
