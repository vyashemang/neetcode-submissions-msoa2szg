class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> ms = new HashMap<>();
        HashMap<Character, Integer> mt = new HashMap<>();

        for (char c : s.toCharArray()) {
            ms.put(c, ms.getOrDefault(c, 0) + 1);
        }

        for (char c : t.toCharArray()) {
            mt.put(c, mt.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            ms.put(s.charAt(i), ms.getOrDefault(s.charAt(i), 0) + 1);
            mt.put(t.charAt(i), mt.getOrDefault(t.charAt(i), 0) + 1);

        }
        
        return ms.equals(mt);
        
    }
}
