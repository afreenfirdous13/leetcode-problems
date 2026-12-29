import java.util.Collections;
import java.util.PriorityQueue;

class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        for (int gift : gifts) {
            maxHeap.add(gift);
        }
        
        for (int i = 0; i < k; i++) {
            int maxGift = maxHeap.poll();
            int remaining = (int) Math.floor(Math.sqrt(maxGift));
            maxHeap.add(remaining);
        }
        
        long total = 0;
        while (!maxHeap.isEmpty()) {
            total += maxHeap.poll();
        }
        
        return total;
    }
}