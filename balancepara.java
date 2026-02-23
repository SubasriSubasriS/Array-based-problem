import java.util.*;

class balancepara {
    static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            // Push opening brackets
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } 
            // Handle closing brackets
            else {
                if (stack.isEmpty()) return false;
 
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }

        // If stack is empty → balanced
        return stack.isEmpty();
    }

    // Demo main
    public static void main(String[] args) {
        System.out.println(isBalanced("([])"));   // true
        System.out.println(isBalanced("([)]"));   // false
        System.out.println(isBalanced("{[()]}")); // true
        System.out.println(isBalanced("((("));    // false
    }
}
