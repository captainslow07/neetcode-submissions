class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                char peek = !st.isEmpty()? st.peek(): '\0';
                if (peek != '\0' && ((peek == '(' && ch == ')') || (peek == '{' && ch == '}') || (peek == '[' && ch == ']'))) {
                    st.pop();
                } else {
                    return false;
                }
            }
        }
        return st.size() == 0;
    }
}
