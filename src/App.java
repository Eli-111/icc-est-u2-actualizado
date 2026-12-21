import stacks.StacksEjemplos;
import stacks.demos.StacksDemos;
import stacks.exercises.StacksEjercicios;

//Class App

public class App {

    public static void main(String[] args) throws Exception {
        // Inicia cada bloque de práctica en orden secuencial.
        StacksEjemplos examples = new StacksEjemplos();
        StacksDemos demos = new StacksDemos();
        StacksEjercicios exercises = new StacksEjercicios();

        // Evita advertencias por variables creadas solo para disparar su constructor.
        if (examples != null && demos != null && exercises != null) {
            System.out.println("\nAll stack modules finished executing.");
        }
    }
}