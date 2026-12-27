class Solution {
    private String getSignature(char[] clist) {
        StringBuilder sb = new StringBuilder();
        if (26 == clist.length) {
            for (int i=0; i < 26; i++) {
                if (clist[i] > 0) {
                    char ch = (char) ('a' + i);
                    sb.append(ch).append(clist[i]);
                }
            }
        }
        return sb.toString();
    }

    public boolean checkInclusion(String s1, String s2) {
        if ((s1.length() > 0) && (s1.length() <= s2.length())) {
            char[] s1list = new char[26];
            char[] s2list = new char[26];

            for (int i=0; i < s1.length(); i++) {
                s1list[s1.charAt(i)-'a']++;               
            }
            String s1sig = getSignature(s1list);

            for (int i=0; i < (s1.length()-1); i++) {
                s2list[s2.charAt(i)-'a']++;
            }
            int pos = (s1.length() - 1);

            while (pos < s2.length()) {
                s2list[s2.charAt(pos)-'a']++;
                String s2sig = getSignature(s2list);           
                if (s1sig.equals(s2sig)) { return true; }
                pos++; s2list[s2.charAt(pos-s1.length())-'a']--;
            }
        }
        return false;
    }
}
