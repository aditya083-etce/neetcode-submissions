class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int ans[] = new int[2];

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i<numbers.length; i++) {
            if (map.containsKey(target - numbers[i])) {
                ans[0] = i + 1;
                ans[1] = map.get(target - numbers[i]) + 1;
                Arrays.sort(ans);
                return ans;
            }
            map.put(numbers[i],i);
        }
        return ans;
    }
}
