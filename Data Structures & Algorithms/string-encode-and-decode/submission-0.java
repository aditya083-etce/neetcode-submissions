class Solution {

    public String encode(List<String> strs) {
        StringBuilder encodestr = new StringBuilder();
        for(String str : strs) {
            encodestr.append(str.length()).append('#').append(str);
        }
        return encodestr.toString();
    }

    public List<String> decode(String str) {
        System.out.println(str);
        List<String> res = new ArrayList<>();
        
        int i = 0;

        while (i < str.length()) {
            int j = i;

            while(str.charAt(j) != '#'){
                j++;
            }

            int len = Integer.parseInt(str.substring(i,j));
            res.add(str.substring(j+1,j+1+len));
            i = j + 1 + len;
        }
        return res;
    }
}
