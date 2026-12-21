package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo2 {

    //Class StackDemo2

    private static String reverseWords(String text) {
        String cleaned = text.strip();
        if (cleaned.isEmpty()) {
            return "";
        }

        Deque<String> stack = new ArrayDeque<>();
        for (String word : cleaned.split("\\s+")) {
            stack.push(word);
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(stack.pop());
        }
        return result.toString();
    }

    public void run() {
        System.out.println("\n--- Demo 2: Word Order Reversal ---");
        try {
            String[] inputs = {
                "Java usa pilas",
                "uno dos tres",
                "uno dos",
                "Java",
                "   "
            };

            for (String input : inputs) {
                String output = reverseWords(input);
                String displayInput = input.trim().isEmpty() ? " " : input;
                String displayOutput = output.isEmpty() ? "(empty string)" : output;
                System.out.println(displayInput + " -> " + displayOutput);
            }
        } catch (Exception e) {
            System.out.println("Error in Demo 2: " + e.getMessage());
        }
    }
}