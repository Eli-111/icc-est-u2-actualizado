package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

// Da vuelta a las letras de un texto usando una pila.
public class StackEjercicio2 {

    //Comentario de prueba.

    private String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i)); // Tomo cada letra y la meto en la pila.
        }

        StringBuilder reversed = new StringBuilder(text.length());

        while (!stack.isEmpty()) { // Saco las letras una por una y armo el texto al revés.
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    public void run() {
        System.out.println("\n--- Exercise 3.02: Character Reversal ---");

        String[] testCases = { // Textos de ejemplo para probar el método.
            "Java",
            "a b",
            "",
            "Pilas2026" // Prueba extra.
        };

        for (String input : testCases) {
            String output = reverse(input);
            String inputLabel = input.isEmpty() ? "(empty string)" : "\"" + input + "\"";
            String outputLabel = output.isEmpty() ? "(empty string)" : "\"" + output + "\"";
            System.out.println(inputLabel + " -> " + outputLabel);
        }
    }
}