class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> Map = new HashSet<>();
        for(int ele : nums){
            if(Map.contains(ele)){
                return true;
            }
            else{
                Map.add(ele);
            }
        }
        return false;
    }
}