class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();

        for (String word : strs) {
            int count[] = new int[26];

            for (int i = 0; i < word.length(); i++) {
                count[word.charAt(i) - 'a']++;
            }

            String key = Arrays.toString(count);

            mp.computeIfAbsent(key, k -> new ArrayList()).add(word);
        }
        return new ArrayList<>(mp.values());
    }
}
