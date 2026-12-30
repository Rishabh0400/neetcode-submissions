class Solution {
    public boolean checkInclusion(String s1, String s2) {
                if (s1.length() > s2.length()) {
            return false;
        }
        int left=0;
        int right=left+s1.length();
        int[] arrs1 = new int[26];
        int[] arrs2 = new int[26];
        for(int i = 0; i < s1.length(); i++){
            arrs1[s1.charAt(i) - 'a']++;
        }
        for(int i = left; i < right; i++){
            arrs2[s2.charAt(i) - 'a']++;
        }
        while(right<=s2.length()){
            // Arrays.fill(arrs2,0);
            // for(int i = left; i < right; i++){
            //     arrs2[s2.charAt(i) - 'a']++;
            // }
            if(Arrays.equals(arrs1 , arrs2)){
                return true;
            }
            if (right == s2.length()) {
                break;
            }
            arrs2[s2.charAt(left) - 'a']--;
            left++;

            arrs2[s2.charAt(right) - 'a']++;
            right++;
        }
        return false;
    }
}
