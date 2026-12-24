class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams = new HashMap<>();
        for (String words : strs) {
            char [] chars = words.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);

            anagrams.putIfAbsent(sortedKey, new ArrayList<>());

            anagrams.get(sortedKey).add(words);
        }
        return new ArrayList<>(anagrams.values());
    }
}
