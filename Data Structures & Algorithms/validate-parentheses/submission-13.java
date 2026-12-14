class Solution {
    public boolean isValid(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        Map<Character, Character> complement = new HashMap<>();
        complement.put(']', '[');
        complement.put('}', '{');
        complement.put(')', '(');

        for(int i = 0; i < s.length(); i++) {

            if(s.charAt(i) == '[' || s.charAt(i) == '{' || s.charAt(i) == '(') stack.push(s.charAt(i));
            else {
                if(stack.peek() == complement.get(s.charAt(i))) stack.pop();
                //if(stack.peek() == '}' || stack.peek() == ')' || stack.peek() == ']') stack.pop();
                else return false;
            }

        }

        if(stack.isEmpty()) return true;
        return false;
    }
}
