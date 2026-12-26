class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        int[] result = new int[nums.length];
        int preprod = 1;
        int sufprod = 1;
        for(int i = 0; i<nums.length; i++){
            prefix[i] = preprod;
            preprod = preprod * nums[i];
        }
        for(int i = nums.length-1; i>=0; i--){
            suffix[i] = sufprod;
            sufprod = sufprod * nums[i];
        }
        for(int i = 0; i<nums.length; i++){
            result[i] = prefix[i]*suffix[i];
        }
        return result;
    }
}  
