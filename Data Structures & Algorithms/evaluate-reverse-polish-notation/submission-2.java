class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> s = new Stack<>();
        List<String> operands = Arrays.asList(new String[]{"+", "-", "*", "/"});
        for (int i=0; i<tokens.length; i++) {
            String token = tokens[i];
            if (!operands.contains(token)) {
                s.push(token);
            } else {
                if (s.size() >= 2) {
                    computeAndPushResult(s, token);
                }
            }
        }
        return !s.isEmpty()?Integer.parseInt(s.pop()):-1;
    }

    public void computeAndPushResult(Stack<String> s, String token) {
        int a = Integer.parseInt(s.pop());
        int b = Integer.parseInt(s.pop());
        int result = 0;
        switch(token) {
            case "+": result = b+a; break;
            case "-": result = b-a; break;
            case "*": result = a*b; break;
            case "/": result = a!=0? b/a:0; break;
        }
        //System.out.println(a + token + b + "=" + result);
        s.push(String.valueOf(result));
    }
}
