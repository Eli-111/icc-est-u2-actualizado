package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

// Saca hasta k elementos de arriba de la pila y devuelve un arreglo en el orden en que salieron.
// Si k es mayor que el tamaño, solo saca los que haya. Si k es 0, no toca la pila.
public class StackEjercicio3 {

    //Comentario de prueba.

    private int[] popLastK(Deque<Integer> stack, int k) {
        if (k < 0) {
            throw new IllegalArgumentException("k cannot be negative");
        }
        int count = Math.min(k, stack.size());
        int[] popped = new int[count];
        for (int i = 0; i < count; i++) {
            popped[i] = stack.pop();
        }
        return popped;
    }

    private Deque<Integer> createStack(int... elementsBottomToTop) { // Acepta varios números seguidos (varargs) y los apila en orden.
        Deque<Integer> stack = new ArrayDeque<>();
        for (int n : elementsBottomToTop) {
            stack.push(n);
        }
        return stack;
    }

    private String formatBottomToTop(Deque<Integer> stack) {
        List<Integer> list = new ArrayList<>(stack);
        Collections.reverse(list);
        return list.toString();
    }

    public void run() {
        System.out.println("\n--- Exercise 3.03: Extracting Last k Elements ---");

        // Prueba 1: pila [1, 2, 3], saca 2 -> devuelve [3, 2] y queda [1]
        Deque<Integer> s1 = createStack(1, 2, 3);
        int[] r1 = popLastK(s1, 2);
        System.out.println("[1, 2, 3]; k=2 -> Return: " + Arrays.toString(r1) + "; Final state: " + formatBottomToTop(s1));

        // Prueba 2: pila [1], pide sacar 5 -> saca solo lo que hay [1] y queda vacía []
        Deque<Integer> s2 = createStack(1);
        int[] r2 = popLastK(s2, 5);
        System.out.println("[1]; k=5 -> Return: " + Arrays.toString(r2) + "; Final state: " + formatBottomToTop(s2));

        // Prueba 3: pila [1], pide sacar 0 -> no saca nada [] y queda igual [1]
        Deque<Integer> s3 = createStack(1);
        int[] r3 = popLastK(s3, 0);
        System.out.println("[1]; k=0 -> Return: " + Arrays.toString(r3) + "; Final state: " + formatBottomToTop(s3));

        // Prueba extra: pila [10, 20, 30, 40], saca 3 -> devuelve [40, 30, 20] y queda [10]
        Deque<Integer> s4 = createStack(10, 20, 30, 40);
        int[] r4 = popLastK(s4, 3);
        System.out.println("[10, 20, 30, 40]; k=3 (extra) -> Return: " + Arrays.toString(r4) + "; Final state: " + formatBottomToTop(s4));
    }
}