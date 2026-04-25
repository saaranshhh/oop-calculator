import calculator.core.Calculator;
import calculator.ui.ConsoleUI;

/**
 * Application entry point.
 *
 * Wires together the Calculator core with the ConsoleUI —
 * keeping construction separate from business logic (Dependency Inversion).
 */
public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        ConsoleUI  ui         = new ConsoleUI(calculator);
        ui.run();
    }
}
