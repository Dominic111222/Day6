import java.util.Stack;

public class BalancedParetheses {

    public static boolean isBalanced(String str) {
        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {

            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty()) return false;
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String expr = "(a+b)*(a-b)";

        if (isBalanced(expr)) {
            System.out.println("Valid Expression: " + expr);
        } else {
            System.out.println("Invalid Expression");
        }
    }
}