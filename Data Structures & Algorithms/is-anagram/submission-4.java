class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> s1 = new HashMap<>();
        HashMap<Character, Integer> t1 = new HashMap<>();

        if (s.length() != t.length()) {
            return false;
        }

        for (char c : s.toCharArray()) {
            if (s1.containsKey(c)) {
                int current = s1.get(c);
                s1.put(c, current + 1);
            }
            else {
                s1.put(c, 1);
            }
        }

        for (char c : t.toCharArray()) {
            if (t1.containsKey(c)) {
                int current = t1.get(c);
                t1.put(c, current + 1);
            }
            else {
                t1.put(c, 1);
            }
        }

        if (s1.equals(t1)) {
            return true;
        }
        return false;
    }
}
