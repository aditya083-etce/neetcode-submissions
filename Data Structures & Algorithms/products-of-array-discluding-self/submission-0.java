class Solution {
    public int[] productExceptSelf(int[] nums) {
        int l = nums.length;
        int[] leftmul = new int[l];
        int[] rightmul = new int[l];

        int[] res = new int[l];
        int left = 1;
        for(int i = 0; i<l; i++) {
            leftmul[i] = left;
            left = left * nums[i]; 
        }

        int right = 1;
        for (int i = l - 1; i>=0; i--) {
            rightmul[i] = right;
            right = right * nums[i];
        }

        for (int i = 0; i<l; i++) {
            res[i] = leftmul[i] * rightmul[i];
        }

        return res;
    }
}  
