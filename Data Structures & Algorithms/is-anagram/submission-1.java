class Solution {
    public boolean isAnagram(String s, String t) {
        // Should have same length
        // sort them and then compare
        if (s.length() != t.length()) {
            return false;
        }
            Map<Character, Integer> counts = new HashMap<>();

            for (int i = 0; i < s.length(); i++) {
                char s1 = s.charAt(i);
                char t1 = t.charAt(i);

                counts.put(s1, counts.getOrDefault(s1, 0) + 1);
                counts.put(t1, counts.getOrDefault(t1, 0) - 1);
            }

            for (int c : counts.values()) {
                if (c != 0) {
                    return false;
                } 
            }
            return true;
    }
}
