class Solution {
    class Temperature {
        public final int val, indx;
        public Temperature(int v, int i) { val = v; indx = i; }
    }

    private void solveWithStack(int[] temps, int[] res) {
        Stack<Temperature> stack = new Stack<>();
        for (int i=0; i < temps.length; i++) {
            while (! stack.isEmpty()) {
                Temperature temp = stack.peek();
                if (temps[i] <= temp.val) { break; }
                res[temp.indx] = (i - temp.indx);
                stack.pop();
            }
            stack.push(new Temperature(temps[i], i));
        }
        return;
    }

    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        solveWithStack(temperatures, res);
        // solveWithDP(temperatures, res);
        return res;
    }
}
