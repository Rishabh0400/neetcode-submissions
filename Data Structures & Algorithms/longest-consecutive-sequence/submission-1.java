class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for( int ele : nums){
            set.add(ele);
        }
        int maxCount = 1;
        for(int x : set){
            int current = x;
            if(set.contains(current-1)){
                continue;
            }
            int count = 1;
            while (set.contains(current+1)){
                count+=1;
                current+=1;
                maxCount = Math.max(count,maxCount);
            }
        }
        return maxCount;
    }
}
