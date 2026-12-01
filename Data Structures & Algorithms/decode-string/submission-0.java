class Solution {
    public String decodeString(String s) {
        Stack<StringBuilder> stringStack = new Stack<>();
        Stack<Integer> numberStack = new Stack<>();

        StringBuilder current = new StringBuilder();
        int num = 0;

        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }
            else if(ch == '[') {
                stringStack.push(current);
                numberStack.push(num);
                current = new StringBuilder();
                num = 0;
            }
            else if(ch == ']') {
                int repeat = numberStack.pop();
                StringBuilder previous = stringStack.pop();

                for(int i = 0; i < repeat; i++)
                    previous.append(current);

                current = previous;
            }
            else {
                current.append(ch);
            }
        }

        return current.toString();
    }
}