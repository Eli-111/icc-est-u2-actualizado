package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo1 {

    //Class StackDemo1

    private static void verify(boolean isCorrect) {
        if (!isCorrect) {
            throw new AssertionError("Verification failed");
        }
    }

    private static boolean isBalanced(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        String opening = "([{";
        String closing = ")]}";

        for (char c : text.toCharArray()) {
            if (opening.indexOf(c) >= 0) {
                stack.push(c);
            } else if (closing.indexOf(c) >= 0) {
                int type = closing.indexOf(c);
                if (stack.isEmpty() || stack.pop() != opening.charAt(type)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public void run() {
        System.out.println("\n--- Demo 1: Delimiter Validation ---");
        try {
            String[] inputs = { "([])", "([)]", "", "(", ")", "a{b[c]}" };
            boolean[] expected = { true, false, true, false, false, true };

            for (int i = 0; i < inputs.length; i++) {
                verify(isBalanced(inputs[i]) == expected[i]);
                String displayText = inputs[i].isEmpty() ? "(empty string)" : inputs[i];
                System.out.println(displayText + " -> " + (isBalanced(inputs[i]) ? "valid" : "invalid"));
            }
        } catch (AssertionError e) {
            System.out.println("Error in Demo 1: " + e.getMessage());
        }
    }
}