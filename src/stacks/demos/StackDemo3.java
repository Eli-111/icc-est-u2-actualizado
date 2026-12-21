package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {

    //Class StackDemo3

    private static int evaluate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Empty expression");
        }

        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : expression.strip().split("\\s+")) {
            if (!token.equals("+") && !token.equals("-")
                    && !token.equals("*") && !token.equals("/")) {
                stack.push(Integer.parseInt(token));
                continue;
            }

            if (stack.size() < 2) {
                throw new IllegalArgumentException("Insufficient operands");
            }

            int right = stack.pop();
            int left = stack.pop();
            int result;

            switch (token) {
                case "+":
                    result = left + right;
                    break;
                case "-":
                    result = left - right;
                    break;
                case "*":
                    result = left * right;
                    break;
                default:
                    if (right == 0) {
                        throw new IllegalArgumentException("Division by zero");
                    }
                    result = left / right;
                    break;
            }
            stack.push(result);
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Leftover operands");
        }
        return stack.pop();
    }

    public void run() {
        System.out.println("\n--- Demo 3: Postfix Expression Evaluation ---");
        String[] inputs = {
            "8 3 - 2 *",
            "7 2 /",
            "-4 2 *",
            "5",
            "2 +",
            "2 3",
            "4 0 /",
            "x"
        };

        for (String input : inputs) {
            try {
                int result = evaluate(input);
                System.out.println(input + " -> " + result);
            } catch (NumberFormatException e) {
                System.out.println(input + " -> Error: NumberFormatException (invalid token)");
            } catch (IllegalArgumentException e) {
                System.out.println(input + " -> Error: " + e.getMessage());
            }
        }
    }
}