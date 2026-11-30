class Solution {
    private int eval(int opr1, int opr2, char op) {
        int val = 0;
        switch (op) {
            case '+': val = (opr1 + opr2); break;
            case '-': val = (opr1 - opr2); break;
            case '*': val = (opr1 * opr2); break;
            case '/': val = (opr1 / opr2); break;
        }
        return val;
    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (String tok : tokens) {
            if (Character.isDigit(tok.charAt(0))) {
                stack.push(Integer.parseInt(tok));
            } else if (tok.length() > 1) {
                stack.push(Integer.parseInt(tok));
            } else {
                int opr2 = stack.pop(), opr1 = stack.pop();
                stack.push(eval(opr1, opr2, tok.charAt(0)));
            }
        }
        return stack.pop();
    }
}
