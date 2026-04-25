package calculator.core;

import calculator.operations.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Registry that maps operator symbols to their Operation implementations.
 *
 * Demonstrates modularity — new operations can be registered without touching
 * any existing class. Demonstrates encapsulation — the internal map is hidden
 * behind a clean API.
 */
public class OperationRegistry {

    private final Map<String, Operation> registry;

    public OperationRegistry() {
        registry = new HashMap<>();
        registerDefaults();
    }

    /**
     * Registers the four standard arithmetic operations.
     */
    private void registerDefaults() {
        register(new Addition());
        register(new Subtraction());
        register(new Multiplication());
        register(new Division());
    }

    /**
     * Registers a new operation, making it available to the Calculator.
     * Extensibility hook — add any custom operation without modifying existing code.
     *
     * @param operation the operation to register
     */
    public void register(Operation operation) {
        if (operation == null || operation.getSymbol() == null) {
            throw new IllegalArgumentException("Operation and its symbol must not be null.");
        }
        registry.put(operation.getSymbol(), operation);
    }

    /**
     * Looks up an Operation by its symbol.
     *
     * @param symbol the operator symbol (e.g. "+")
     * @return the corresponding Operation, or {@code null} if not found
     */
    public Operation get(String symbol) {
        return registry.get(symbol);
    }

    /**
     * Returns an unmodifiable view of all registered symbols.
     */
    public Set<String> availableSymbols() {
        return Collections.unmodifiableSet(registry.keySet());
    }

    public boolean supports(String symbol) {
        return registry.containsKey(symbol);
    }
}
