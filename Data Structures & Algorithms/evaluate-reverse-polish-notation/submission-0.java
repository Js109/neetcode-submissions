
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            if ("+".equals(token) || "-".equals(token)
                    || "*".equals(token) || "/".equals(token)) {

                int first = stack.pop(); 
                int second = stack.pop();
                int res;

                switch (token) {
                    case "+":
                        res = second + first;
                        break;
                    case "-":
                        res = second - first;
                        break;
                    case "*":
                        res = second * first;
                        break;
                    case "/":
                        res = second / first;
                        break;
                    default:
                        throw new IllegalArgumentException(
                                "Unknown operator: " + token);
                }

                stack.push(res);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }
}
