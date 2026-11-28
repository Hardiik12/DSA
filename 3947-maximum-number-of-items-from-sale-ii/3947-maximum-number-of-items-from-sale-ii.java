import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = n; // factori <= items.length
        
        // 1. Frequency of each factor
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }
        
        // 2. Precompute freebies for each factor using a sieve-like approach
        int[] freebiesForFactor = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] == 0) continue;
            int total = 0;
            for (int mult = f; mult <= maxFactor; mult += f) {
                total += freq[mult];
            }
            freebiesForFactor[f] = total - 1;
        }
        
        // 3. Assign freebies to each item
        int[] freebies = new int[n];
        for (int i = 0; i < n; i++) {
            freebies[i] = freebiesForFactor[items[i][0]];
        }
        
        // 4. Find the minimum price for extra copies
        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }
        
        // 5. Collect Type A purchases (first copies that yield freebies)
        List<int[]> typeA = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (freebies[i] > 0) {
                typeA.add(new int[]{items[i][1], freebies[i]}); // {price, max freebies}
            }
        }
        
        // 6. Sort Type A by price (cheapest first)
        typeA.sort((a, b) -> Integer.compare(a[0], b[0]));
        
        long totalItems = 0;
        long remainingBudget = budget;
        
        // 7. Greedily buy Type A items
        for (int[] item : typeA) {
            int price = item[0];
            int count = item[1];
            
            // If the price is too high, it's better to buy Type B (extra copies)
            if (price > 2L * minPrice) {
                break;
            }
            
            long canBuy = remainingBudget / price;
            long buy = Math.min(canBuy, count);
            
            // Each Type A purchase gives 1 purchased item + 1 free item = 2 items
            totalItems += buy * 2;
            remainingBudget -= buy * price;
        }
        
        // 8. Use remaining budget to buy Type B (extra copies of the cheapest item)
        totalItems += remainingBudget / minPrice;
        
        return (int) totalItems;
    }
}