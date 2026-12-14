class Solution {
    public boolean isValid(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        Set<Character> closer = new HashSet<>();
        closer.add('[');
        closer.add('{');
        closer.add('(');

        Map<Character, Character> complement = new HashMap<>();
        complement.put(']', '[');
        complement.put('}', '{');
        complement.put(')', '(');

        for(int i = 0; i < s.length(); i++) {

            if(closer.contains(s.charAt(i))) stack.push(s.charAt(i));
            else {
                if(stack.peek() == complement.get(s.charAt(i))) stack.pop();
                else return false;
            }

        }

        if(stack.isEmpty()) return true;
        return false;
    }
}
