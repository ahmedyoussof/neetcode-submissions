class Solution {
    public boolean isSubsequence(String s, String t) {

        if (t.length() == 0 && s.length() == 0) return true;
        if (s.length() == 0) return true;
        if (t.length() ==0) return false;
        int count = 0;

    

        for (int i = 0; i < t.length(); i++) {
            if(t.charAt(i) == s.charAt(count)) {
                count ++;
            }
            if(count == s.length()) break;
        }
        if (count == s.length()) {
            return true;
        }

        return false;
    }
}


