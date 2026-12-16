package stacks.exercises;

// Ejecuta en orden todos los ejercicios de pilas configurados en el paquete.
public class StacksEjercicios {

    public StacksEjercicios() {
        // Crea y ejecuta cada ejercicio del 1 al 8 (omitiendo el 4).
        StackEjercicio1 exercise1 = new StackEjercicio1();
        exercise1.run();

        StackEjercicio2 exercise2 = new StackEjercicio2();
        exercise2.run();

        StackEjercicio3 exercise3 = new StackEjercicio3();
        exercise3.run();

        StackEjercicio5 exercise5 = new StackEjercicio5();
        exercise5.run();

        StackEjercicio6 exercise6 = new StackEjercicio6();
        exercise6.run();

        StackEjercicio7 exercise7 = new StackEjercicio7();
        exercise7.run();

        StackEjercicio8 exercise8 = new StackEjercicio8();
        exercise8.run();
    }
}