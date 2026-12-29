class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int ele:nums){
            map.putIfAbsent(ele, 0);
            map.put(ele, map.get(ele)+1);
        }
        List <Integer>[] bucket = new List[nums.length+1];
        for(int ele : map.keySet()){
            int freq = map.get(ele);
            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<>();
            }
            bucket[map.get(ele)].add(ele); 
        }
        int[] result = new int[k];
        int index = 0;
        for(int i = nums.length; i>=1 && index<k; i--){
            if(bucket[i]!=null){
                for(int ele : bucket[i]){
                    result[index] = ele;
                    index++;
                    if(index == k) break;
                }
            }
        }
        return result;
    }
}
