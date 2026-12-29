class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        sb.append(strs.size()).append('#');
        for(String str : strs ){
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }
    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        int j = str.indexOf('#', i);
        int count = Integer.parseInt(str.substring(i, j));
        i = j + 1;
        for (int k = 0; k < count; k++) {
            j = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, j));
            i = j + 1;
            String decoded = str.substring(i, i + length);
            result.add(decoded);
            i += length;
        }
        return result;
    }
}
