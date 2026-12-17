package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

// Borra todas las apariciones de un valor de la pila manteniendo el orden de los demás elementos,
// y devuelve cuántos se borraron.
public class StackEjercicio7 {
    //Comentario de prueba.

    private int removeValue(Deque<Integer> stack, int target) {
        Deque<Integer> auxiliary = new ArrayDeque<>();
        int removedCount = 0;

        // Saco cada elemento: si coincide con el buscado lo cuento y lo descarto; si no, lo guardo aparte.
        while (!stack.isEmpty()) {
            int current = stack.pop();
            if (current == target) {
                removedCount++;
            } else {
                auxiliary.push(current);
            }
        }

        // Regreso los elementos que quedaron a la pila original para conservar su orden.
        while (!auxiliary.isEmpty()) {
            stack.push(auxiliary.pop());
        }

        return removedCount;
    }

    private Deque<Integer> createStack(int... elementsBottomToTop) { // Recibe varios números y los mete en la pila desde la base al tope.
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
        System.out.println("\n--- Exercise 3.07: Removing a Value ---");

        // Prueba 1: pila [2, 4, 2, 7], quito el 2 -> queda [4, 7] y borra 2
        Deque<Integer> s1 = createStack(2, 4, 2, 7);
        int r1 = removeValue(s1, 2);
        System.out.println("[2, 4, 2, 7]; target=2 -> Final state: " + formatBottomToTop(s1) + "; Removed: " + r1);

        // Prueba 2: pila [1, 3], busco quitar el 8 -> queda igual [1, 3] y borra 0
        Deque<Integer> s2 = createStack(1, 3);
        int r2 = removeValue(s2, 8);
        System.out.println("[1, 3]; target=8 -> Final state: " + formatBottomToTop(s2) + "; Removed: " + r2);

        // Prueba 3: pila [5, 5], quito el 5 -> queda vacía [] y borra 2
        Deque<Integer> s3 = createStack(5, 5);
        int r3 = removeValue(s3, 5);
        System.out.println("[5, 5]; target=5 -> Final state: " + formatBottomToTop(s3) + "; Removed: " + r3);

        // Prueba extra: pila [1, 4, 4, 9, 4], quito el 4 -> queda [1, 9] y borra 3
        Deque<Integer> s4 = createStack(1, 4, 4, 9, 4);
        int r4 = removeValue(s4, 4);
        System.out.println("[1, 4, 4, 9, 4]; target=4 (extra) -> Final state: " + formatBottomToTop(s4) + "; Removed: " + r4);
    }
}