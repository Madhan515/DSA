package D13T;
    
import java.util.Stack;

public class BalancedParentheses {
    public static void main(String[] args) {
        String s = "{[()]}";
        Stack<Character> stack = new Stack<>();

        boolean balanced = true;

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {

                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }

                char top = stack.pop();

                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    balanced = false;
                    break;
                }
            }
        }

        balanced = balanced && stack.isEmpty();

        System.out.println(balanced ? "Balanced" : "Not Balanced");
    }
}