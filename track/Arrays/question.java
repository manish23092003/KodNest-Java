import java.util.Stack;

class question {
    public static String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();
        StringBuilder current = new StringBuilder();
        int k = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                // Build multi-digit numbers (e.g., 12[a])
                k = k * 10 + (ch - '0');
            } else if (ch == '[') {
                // Push current number and string to stacks, then reset
                countStack.push(k);
                stringStack.push(current);
                current = new StringBuilder();
                k = 0;
            } else if (ch == ']') {
                // Pop the previous string and repeat count
                StringBuilder decoded = stringStack.pop();
                int repeatTimes = countStack.pop();
                for (int j = 0; j < repeatTimes; j++) {
                    decoded.append(current);
                }
                current = decoded;
            } else {
                // Regular character (e.g. 'a', 'b')
                current.append(ch);
            }
        }

        return current.toString();
    }

    public static void main(String[] args) {
        String str = "3[ab]";
        System.out.println(decodeString(str));
    }
}
