package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

// Pasa un número decimal a binario guardando los residuos en una pila.
public class StackEjercicio5 {

    //Comentario de prueba.

    private String decimalToBinary(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        if (number == 0) {
            return "0";
        }

        Deque<Integer> remainders = new ArrayDeque<>();
        int current = number;
        while (current > 0) {
            remainders.push(current % 2); // Guardo el residuo de dividir entre 2.
            current /= 2; // Sigo dividiendo el cociente entre 2.
        }

        StringBuilder binary = new StringBuilder();
        while (!remainders.isEmpty()) { // Saco los residuos en orden inverso para formar el binario.
            binary.append(remainders.pop());
        }
        return binary.toString();
    }

    public void run() {
        System.out.println("\n--- Exercise 3.05: Decimal to Binary Conversion ---");

        int[] testCases = { 13, 8, 0, 25 }; // Números de ejemplo y uno extra (25).

        for (int n : testCases) {
            System.out.println(n + " -> " + decimalToBinary(n));
        }
    }
}