class Solution {
    // need to study this problem later at leisure
    // check various possible ways to solve (6 in total)
    // here we are using method 6 (greedy) as described
    public boolean checkValidString(String s) {
        int leftMin = 0, leftMax = 0;
        for (int i=0; i < s.length(); i++) {
            char ch = s.charAt(i);
            switch (ch) {
                case '(':
                    leftMin++; leftMax++;
                    break;
                case ')':
                    --leftMin; --leftMax;
                    break;
                case '*':
                    --leftMin; ++leftMax;
                    break;
            }
            if (leftMin < 0) { leftMin = 0; }
            if (leftMax < 0) { return false; }
        }
        return (0 == leftMin);
    }
}
