package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

// Guarda números en una pila y prueba meter, ver arriba, sacar y contar,
// cuidando cuando está vacía.
public class StackEjercicio1 {

    private String peekTop(Deque<Integer> stack) {
        return stack.isEmpty() ? "Empty stack" : String.valueOf(stack.peek());
    }

    private String popElement(Deque<Integer> stack) {
        return stack.isEmpty() ? "Empty stack" : String.valueOf(stack.pop());
    }

    //Comentario de prueba.
    
    public void run() {
        System.out.println("\n--- Exercise 3.01: Number Registry ---");

        // Prueba 1: mete el 4 y el 7, mira el de arriba, saca uno y revisa cuántos quedan -> 7, 7, 1
        Deque<Integer> stack1 = new ArrayDeque<>();
        stack1.push(4);
        stack1.push(7);
        String c1Peek = peekTop(stack1);
        String c1Pop = popElement(stack1);
        int c1Size = stack1.size();
        System.out.println("Case 1 [push 4, push 7, peek, pop, size] -> " + c1Peek + ", " + c1Pop + ", " + c1Size);

        // Prueba 2: intenta sacar y mirar cuando no hay nada en la pila -> Empty stack, Empty stack
        Deque<Integer> stack2 = new ArrayDeque<>();
        String c2Pop = popElement(stack2);
        String c2Peek = peekTop(stack2);
        System.out.println("Case 2 [pop, peek on empty stack] -> " + c2Pop + ", " + c2Peek);

        // Otra prueba: mete el 10, saca dos veces y mira el tamaño final -> 10, Empty stack, 0
        Deque<Integer> stack3 = new ArrayDeque<>();
        stack3.push(10);
        String c3Pop1 = popElement(stack3);
        String c3Pop2 = popElement(stack3);
        System.out.println("Extra case [push 10, pop, pop, size] -> " + c3Pop1 + ", " + c3Pop2 + ", " + stack3.size());
    }
}