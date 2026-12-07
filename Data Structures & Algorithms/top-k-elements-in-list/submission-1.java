class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int num: nums) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }

        int l = nums.length;
        List<Integer>[] buckets = new List[l+1];
        for(int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (Map.Entry<Integer,Integer> entry : mp.entrySet()) {
            buckets[entry.getValue()].add(entry.getKey());
        }

        int res[] = new int[k];
        int index = 0;
        for (int i = buckets.length - 1; i > 0 && index < k; i--) {
            for (int num: buckets[i]) {
                res[index] = num;
                index += 1;

                if (index == k) return res;
            }
        }
        return res;
    }
}
