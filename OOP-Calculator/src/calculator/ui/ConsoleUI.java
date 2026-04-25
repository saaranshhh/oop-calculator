package calculator.ui;

import calculator.core.Calculator;
import calculator.core.CalculationResult;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based user interface for the OOP Calculator.
 *
 * Separated from the core Calculator to respect the Single Responsibility
 * Principle — the Calculator computes, the UI communicates.
 */
public class ConsoleUI {

    private static final String DIVIDER = "─".repeat(45);
    private static final String BANNER  =
            "\n" +
            "╔═══════════════════════════════════════════╗\n" +
            "║       OOP Calculator  ·  Java Edition     ║\n" +
            "╚═══════════════════════════════════════════╝\n";

    private final Calculator calculator;
    private final Scanner    scanner;

    public ConsoleUI(Calculator calculator) {
        this.calculator = calculator;
        this.scanner    = new Scanner(System.in);
    }

    /** Starts the interactive REPL loop. */
    public void run() {
        System.out.println(BANNER);
        System.out.println("  Supported operators:  +   -   *   /");
        System.out.println("  Commands:  history   clear   help   exit");
        System.out.println(DIVIDER);

        while (true) {
            System.out.print("\n  Enter expression (e.g. 10 + 5): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty())          continue;
            if (handleCommand(input))     continue;

            processExpression(input);
        }
    }

    // ---------------------------------------------------------------
    // Private helpers
    // ---------------------------------------------------------------

    /** Returns true if the input was a recognized command (not an expression). */
    private boolean handleCommand(String input) {
        switch (input.toLowerCase()) {
            case "exit":
            case "quit":
                System.out.println("\n  Goodbye!\n");
                System.exit(0);
                return true;

            case "history":
                printHistory();
                return true;

            case "clear":
                calculator.clearHistory();
                System.out.println("  History cleared.");
                return true;

            case "help":
                printHelp();
                return true;

            default:
                return false;
        }
    }

    private void processExpression(String input) {
        String[] tokens = input.split("\\s+");

        if (tokens.length != 3) {
            System.out.println("  ⚠  Format: <number> <operator> <number>   e.g.  12 * 3");
            return;
        }

        double a, b;
        try {
            a = Double.parseDouble(tokens[0]);
            b = Double.parseDouble(tokens[2]);
        } catch (NumberFormatException e) {
            System.out.println("  ⚠  '" + tokens[0] + "' or '" + tokens[2] + "' is not a valid number.");
            return;
        }

        CalculationResult result = calculator.calculate(a, tokens[1], b);

        if (result.isSuccess()) {
            System.out.printf("%n  ✔  %s%n", result);
        } else {
            System.out.printf("%n  ✘  %s%n", result);
        }
    }

    private void printHistory() {
        List<CalculationResult> history = calculator.getHistory();
        System.out.println("\n  " + DIVIDER.substring(2));
        System.out.printf("  %-3s  %-35s%n", "#", "Calculation");
        System.out.println("  " + DIVIDER.substring(2));
        if (history.isEmpty()) {
            System.out.println("  (no history yet)");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.printf("  %-3d  %s%n", i + 1, history.get(i));
            }
        }
        System.out.println("  " + DIVIDER.substring(2));
    }

    private void printHelp() {
        System.out.println("\n  " + DIVIDER.substring(2));
        System.out.println("  Operators : +  (add)   -  (subtract)   *  (multiply)   /  (divide)");
        System.out.println("  Commands  : history · clear · help · exit");
        System.out.println("  Example   : 25 / 4");
        System.out.println("  " + DIVIDER.substring(2));
    }
}
