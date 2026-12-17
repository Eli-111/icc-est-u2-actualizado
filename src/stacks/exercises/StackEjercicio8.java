package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

// Revisa si los paréntesis, corchetes y llaves están bien cerrados; devuelve -1 si todo está bien
// o el índice donde aparece el primer error (o el largo del texto si faltan cierres al final).
public class StackEjercicio8 {

    //Comentario de prueba.

    private int diagnoseDelimiters(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        Deque<Character> openings = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                openings.push(c); // Guardo el signo de apertura en la pila.
            } else if (c == ')' || c == ']' || c == '}') {
                if (openings.isEmpty()) { // Hay un cierre sin ninguna apertura previa.
                    return i;
                }
                char top = openings.pop();
                if (!matches(top, c)) { // El cierre no corresponde con la última apertura.
                    return i;
                }
            }
        }

        // Si no quedan aperturas sin cerrar devuelve -1; si sobran, devuelve el largo del texto.
        return openings.isEmpty() ? -1 : text.length();
    }

    private boolean matches(char opening, char closing) { // Verifica que cada apertura tenga su cierre exacto.
        return (opening == '(' && closing == ')')
                || (opening == '[' && closing == ']')
                || (opening == '{' && closing == '}');
    }

    public void run() {
        System.out.println("\n--- Exercise 3.08: Delimiter Diagnostics ---");

        String[] testCases = { // Casos de prueba para revisar aciertos y errores.
            "([])",
            "a)",
            "a(",
            "{[]}",
            "((x + y)" // Prueba extra.
        };

        for (String input : testCases) {
            System.out.println("\"" + input + "\" -> " + diagnoseDelimiters(input));
        }
    }
}