import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;
        int max = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            max = Math.max(max, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count factors
        int[] freq = new int[max + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Calculate free item opportunities
        int[] gain = new int[max + 1];

        for (int i = 1; i <= max; i++) {
            for (int j = i; j <= max; j += i) {
                gain[i] += freq[j];
            }
            gain[i]--;
        }

        // Sort by price
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long ans = 0;

        // Buy items that give one free item
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice) {
                break;
            }

            long take = Math.min(gain[factor], remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        // Buy cheapest normal items with remaining budget
        ans += remaining / minPrice;

        return (int) ans;
    }
}