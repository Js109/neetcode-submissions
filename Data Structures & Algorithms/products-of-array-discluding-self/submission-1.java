class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];
        int leftProduct = 1;

        // product of elements left of every position / prefixproduct
        for (int i = 0 ; i< nums.length; i++) {
            output[i] = leftProduct;
            leftProduct *= nums[i];
        }

        // product of elements right of every position / suffixproduct
        int rightProduct = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            output[i] *= rightProduct;
            rightProduct *= nums[i];
        }

        return output;
    }
}  
