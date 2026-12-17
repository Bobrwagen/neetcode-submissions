class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();
        for (String str : strs) {
            int[] curr = new int[26];
            for (char c : str.toCharArray()) curr[c - 'a']++;
            String key = Arrays.toString(curr);   // "[1, 0, 0, ...]"
            res.computeIfAbsent(key, x -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(res.values());
    }
}