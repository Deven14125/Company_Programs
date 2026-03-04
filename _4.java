// Maximum Price Selection Problem

// You are given a list of items along with their prices and categories.
// The values N and K are also provided:
// • N → Maximum number of items that can be selected
// • K → Maximum number of times the same Category can be selected repeatedly

// Each item is represented in the format:
// price:category
// The program should select items such that:
// • At most N items are chosen
// • Each item can be chosen at most K times
// • The total price is maximum
// Finally, return the maximum total price.

// Input:
// N = 4
// K = 2

// Input Array = ["500:Electronics", "400:Electronics", "300:Electronics","200:Sports", "150:Beauty",
//  "100:Beauty"]

// Output:
// Maximum Price = 1250

// Input:
// N = 3
// K = 1

// Input Array = ["600:Electronics", "350:Sports", "250:Beauty", "150:Books"]

// Output:
// Maximum Price = 1200


import java.util.*;

public class _4 {

    public static int getMaxTotalPrice(String[] items, int N, int K) {

        int n = items.length;

        int[] prices = new int[n];
        String[] categories = new String[n];

        // Parse input
        for (int i = 0; i < n; i++) {
            String[] parts = items[i].split(":");
            prices[i] = Integer.parseInt(parts[0]);
            categories[i] = parts[1];
        }

        // Sort in descending order (Bubble Sort)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (prices[j] < prices[j + 1]) {

                    // swap price
                    int tempPrice = prices[j];
                    prices[j] = prices[j + 1];
                    prices[j + 1] = tempPrice;

                    // swap category
                    String tempCat = categories[j];
                    categories[j] = categories[j + 1];
                    categories[j + 1] = tempCat;
                }
            }
        }

        int totalSelected = 0;
        int totalPrice = 0;

        HashMap<String, Integer> categoryCount = new HashMap<>();

        for (int i = 0; i < n; i++) {

            if (totalSelected == N)
                break;

            int count = categoryCount.getOrDefault(categories[i], 0);

            if (count < K) {
                totalPrice += prices[i];
                categoryCount.put(categories[i], count + 1);
                totalSelected++;
            }
        }

        return totalPrice;
    }

    public static void main(String[] args) {

        String[] items = {
                "100:A",
                "200:A",
                "150:B",
                "300:B",
                "250:C"
        };

        int N = 3;
        int K = 1;

        int result = getMaxTotalPrice(items, N, K);

        System.out.println("Maximum Total Price: " + result);
    }
}