class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int ele:nums){
            map.putIfAbsent(ele, 0);
            map.put(ele, map.get(ele)+1);
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        list.sort((a,b) -> map.get(b) - map.get(a));
        int[] result = new int[k];
        for(int i = 0; i<k; i++){
            result[i] = list.get(i);
        }
        return result;
    }
}
