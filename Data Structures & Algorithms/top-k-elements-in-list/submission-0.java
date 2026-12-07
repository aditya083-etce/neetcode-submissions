class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            mp.put(nums[i], mp.getOrDefault(nums[i],0) + 1);
        }

        PriorityQueue<int[]> maxheap = new PriorityQueue<>(
            (a,b) -> Integer.compare(b[1],a[1])
        );

        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            maxheap.offer(new int[]{entry.getKey(), entry.getValue()});
        }

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = maxheap.poll()[0];
        }
        return res;
    }
}
