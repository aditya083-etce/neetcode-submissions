class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num: nums) {
            set.add(num);
        }

        int ans = 0;
        for (int num: set) {
            if (!set.contains(num - 1)) {
                int rangelen = 1;
                int range = num + 1;
                while (set.contains(range)) {
                    range += 1;
                    rangelen++;
                }
                ans = Math.max(ans, rangelen);
            }
        }

        return ans;
    }
}
