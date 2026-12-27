class Solution {
    private boolean matchSignature(char[] clist1, char[] clist2) {
        for (int i=0; i < 26; i++) {
            if (clist1[i] != clist2[i]) { return false; }
        }
        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        if ((s1.length() > 0) && (s1.length() <= s2.length())) {
            char[] s1list = new char[26];
            char[] s2list = new char[26];

            for (int i=0; i < s1.length(); i++) {
                s1list[s1.charAt(i)-'a']++;               
            }
            for (int i=0; i < (s1.length()-1); i++) {
                s2list[s2.charAt(i)-'a']++;
            }
            int pos = (s1.length() - 1);

            while (pos < s2.length()) {
                s2list[s2.charAt(pos)-'a']++;
                if (matchSignature(s1list, s2list)) { return true; }
                pos++; s2list[s2.charAt(pos-s1.length())-'a']--;
            }
        }
        return false;
    }
}
