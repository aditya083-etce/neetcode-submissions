class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();

        for (String word : strs) {
            int count[] = new int[26];

            for (int i = 0; i < word.length(); i++) {
                count[word.charAt(i) - 'a']++;
            }
            
            String key = Arrays.toString(count);

            if (mp.containsKey(key)) {
                mp.get(key).add(word);
            } else {
                List<String> ls = new ArrayList<>();
                ls.add(word);
                mp.put(key, ls);
            }
        }
        return new ArrayList<>(mp.values());
    }
}
