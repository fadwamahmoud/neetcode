import java.util.HashMap;

class Solution {
    public boolean isAnagram(String s, String t) {

        HashMap<Character, Integer> sChars = new HashMap<Character, Integer>();
        HashMap<Character, Integer> tChars = new HashMap<Character, Integer>();


        if (s.length() != t.length())
            return false;
        
        // build 2 maps and check for equality
        for (int i = 0; i < s.length(); i++) {
            if(sChars.containsKey(s.charAt(i))){
                Integer updatedValue = sChars.get(s.charAt(i)) + 1;
                sChars.put(s.charAt(i), updatedValue);
            }
            else sChars.put(s.charAt(i), 1);

            if(tChars.containsKey(t.charAt(i))){
                Integer updatedValue = tChars.get(t.charAt(i)) + 1;
                tChars.put(t.charAt(i), updatedValue);
            }
            else tChars.put(t.charAt(i), 1);
        }

        if(sChars.equals(tChars)) return true;
        return false;
    }
}
