package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

// Crea una copia aparte de una pila con los mismos elementos y en el mismo orden,
// sin alterar la pila original.
public class StackEjercicio6 {

    //Comentario de prueba.

    private Deque<Integer> copyStack(Deque<Integer> original) {
        Deque<Integer> auxiliary = new ArrayDeque<>();
        Deque<Integer> copy = new ArrayDeque<>();

        // Paso la pila original a una auxiliar (queda en orden inverso).
        while (!original.isEmpty()) {
            auxiliary.push(original.pop());
        }

        // Devuelvo los datos a la original y al mismo tiempo lleno la copia en el orden correcto.
        while (!auxiliary.isEmpty()) {
            int value = auxiliary.pop();
            original.push(value);
            copy.push(value);
        }

        return copy;
    }

    private Deque<Integer> createStack(int... elementsBottomToTop) { // Recibe varios números y los apila desde la base hasta el tope.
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
        System.out.println("\n--- Exercise 3.06: Independent Stack Copy ---");

        // Prueba 1: pila con [1, 2, 3]
        Deque<Integer> s1 = createStack(1, 2, 3);
        Deque<Integer> c1 = copyStack(s1);
        System.out.println("Input [1, 2, 3] -> Original: " + formatBottomToTop(s1) + " | Copy: " + formatBottomToTop(c1));

        // Prueba 2: pila vacía []
        Deque<Integer> s2 = createStack();
        Deque<Integer> c2 = copyStack(s2);
        System.out.println("Input [] -> Original: " + formatBottomToTop(s2) + " | Copy: " + formatBottomToTop(c2));

        // Prueba 3: pila con elementos repetidos [5, 5]
        Deque<Integer> s3 = createStack(5, 5);
        Deque<Integer> c3 = copyStack(s3);
        System.out.println("Input [5, 5] -> Original: " + formatBottomToTop(s3) + " | Copy: " + formatBottomToTop(c3));

        // Prueba extra: cambio la copia para comprobar que la original no se afecta
        Deque<Integer> s4 = createStack(9, 8, 7);
        Deque<Integer> c4 = copyStack(s4);
        c4.pop();
        c4.push(99);
        System.out.println("Independence [9, 8, 7] (extra) -> Original intact: " + formatBottomToTop(s4) + " | Modified copy: " + formatBottomToTop(c4));
    }
}