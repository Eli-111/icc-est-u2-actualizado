package stacks;

import java.util.Map;
import java.util.Stack;
import models.Person;

// Ejecuta cuatro ejemplos distintos para practicar operaciones básicas y validación con pilas.
public class StacksEjemplos {

    // Mapa con cada símbolo de cierre relacionado con su símbolo de apertura esperado.
    private static final Map<Character, Character> CLOSING_PAIRS = Map.of(
        ')', '(',
        ']', '[',
        '}', '{'
    );

    public StacksEjemplos() {
        runArrayStackExample();
        runIntegerStackExample();
        runPersonStackExample();
        System.out.println("Validator: " + areDelimitersBalanced("(()[])"));
    }

    private void runArrayStackExample() {
        System.out.println("Example 1: Array Stack");

        int[] values = new int[5];
        int count = 0;

        // Inserta tres valores consecutivos usando el contador como índice.
        for (int item : new int[]{10, 20, 30}) {
            values[count] = item;
            count++;
        }

        // Consulta el último elemento insertado sin mover el contador.
        System.out.println("Top: " + values[count - 1]);

        // Extrae el elemento del tope y actualiza la cantidad de elementos activos.
        count--;
        int removed = values[count];
        System.out.println("Popped -> " + removed);
        System.out.println("New Top -> " + values[count - 1]);
        System.out.println("Size -> " + count);
        System.out.println("Capacity -> " + values.length);
    }

    private void runIntegerStackExample() {
        System.out.println("\nExample 2: Stack");
        Stack<Integer> numbers = new Stack<>();

        // Apila valores del 10 al 50 de diez en diez.
        for (int v = 10; v <= 50; v += 10) {
            numbers.push(v);
        }

        System.out.println("Size:\t " + numbers.size());
        System.out.println("Top:\t " + numbers.peek());
        System.out.println("Size:\t " + numbers.size());
        System.out.println("Top:\t " + numbers.pop());
        System.out.println("Size:\t " + numbers.size());
        System.out.println("Top:\t " + numbers);
    }

    private void runPersonStackExample() {
        System.out.println("\nExample 3: Object Stack");
        Stack<Person> people = new Stack<>();

        // Carga varias personas en la pila en el orden indicado.
        Person[] initialPeople = {
            new Person(1, "Juan", 20),
            new Person(2, "Maria", 22),
            new Person(3, "Ana", 24),
            new Person(4, "Pedro", 25),
            new Person(5, "Juan", 30)
        };
        for (Person person : initialPeople) {
            people.push(person);
        }

        System.out.println("Stack:\t " + people);

        // Guarda el último elemento extraído, descarta el siguiente y muestra otro.
        Person savedPerson = people.pop();
        people.pop();
        System.out.println(people.pop());

        // Revisa el tope actual sin eliminarlo y devuelve la persona guardada.
        people.peek();
        people.push(savedPerson);
        System.out.println("Size\t " + people.size());
    }

    private boolean areDelimitersBalanced(String text) {
        System.out.println("\nExample 4: Validator");
        Stack<Character> openSymbols = new Stack<>();

        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);

            if (CLOSING_PAIRS.containsValue(current)) {
                // Guarda cualquier signo que abre.
                openSymbols.push(current);
            } else if (CLOSING_PAIRS.containsKey(current)) {
                // Si no hay aperturas o no coincide con la última, la expresión no es válida.
                if (openSymbols.isEmpty() || openSymbols.pop() != CLOSING_PAIRS.get(current)) {
                    return false;
                }
            }
        }

        // Solo es válido si no queda ningún símbolo sin cerrar.
        return openSymbols.isEmpty();
    }
}