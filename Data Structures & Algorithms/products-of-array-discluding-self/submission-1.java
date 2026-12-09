class Solution {
    public int[] productExceptSelf(int[] nums) {
        int l = nums.length;
        int[] res = new int[l];
        Arrays.fill(res, 1);

        int left = 1;
        for(int i = 0; i<l; i++) {
            res[i] = left;
            left = left * nums[i]; 
        }

        int right = 1;
        for (int i = l - 1; i>=0; i--) {
            res[i] = res[i] * right;
            right = right * nums[i];
        }

        return res;
    }
}  
