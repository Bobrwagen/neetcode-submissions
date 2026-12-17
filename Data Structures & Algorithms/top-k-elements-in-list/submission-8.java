class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int n : nums) cnt.merge(n, 1, Integer::sum);

        // heap ordered by count, smallest count on top
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(cnt.get(a), cnt.get(b)));
        for (int key : cnt.keySet()) {
            pq.offer(key);
            if (pq.size() > k) pq.poll();   // drop the least frequent
        }

        int[] res = new int[k];
        for (int i = 0; i < k; i++) res[i] = pq.poll();
        return res;
    }
}