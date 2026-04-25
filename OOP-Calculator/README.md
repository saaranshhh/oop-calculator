# Object-Oriented Calculator — Java

A modular arithmetic calculator built to demonstrate core **OOP principles** in Java:
encapsulation, abstraction, and modularity.

---

## Features

| Operation      | Symbol | Example         |
|----------------|--------|-----------------|
| Addition       | `+`    | `12 + 8 = 20`   |
| Subtraction    | `-`    | `15 - 6 = 9`    |
| Multiplication | `*`    | `7 * 6 = 42`    |
| Division       | `/`    | `10 / 4 = 2.5`  |

- Calculation **history** tracking with the `history` command  
- **Error handling** — divide-by-zero and invalid operators are caught gracefully  
- Extensible design — add a new operation in one class, zero changes elsewhere  

---

## Project Structure

```
src/
├── Main.java                          ← Entry point
├── CalculatorTest.java                ← Test runner
└── calculator/
    ├── operations/
    │   ├── Operation.java             ← Interface (abstraction)
    │   ├── Addition.java
    │   ├── Subtraction.java
    │   ├── Multiplication.java
    │   └── Division.java
    ├── core/
    │   ├── Calculator.java            ← Core logic
    │   ├── OperationRegistry.java     ← Extensible operation map
    │   └── CalculationResult.java     ← Immutable result object
    └── ui/
        └── ConsoleUI.java             ← User interface (separated from logic)
```

---

## OOP Design Principles

### Encapsulation
All fields are `private`. The `Calculator` class exposes only a clean `calculate()` method; internal state (history, registry) is never directly accessible. `CalculationResult` is fully immutable.

### Abstraction
All four operations implement the `Operation` interface. The `Calculator` class depends **only** on this interface — it has no knowledge of `Addition`, `Division`, etc. New operations can be swapped in without touching the core.

### Modularity
Each responsibility lives in its own class:
- **`Operation`** — what an operation *is*
- **`OperationRegistry`** — which operations are *available*
- **`Calculator`** — how a calculation is *executed*
- **`CalculationResult`** — what a result *looks like*
- **`ConsoleUI`** — how the user *interacts*

---

## How to Run

### Prerequisites
- Java 8 or higher

### Compile

```bash
# From the project root
javac -d out -cp src $(find src -name "*.java")
```

### Run the Calculator

```bash
java -cp out Main
```

### Run Tests

```bash
java -cp out CalculatorTest
```

---

## Example Session

```
╔═══════════════════════════════════════════╗
║       OOP Calculator  ·  Java Edition     ║
╚═══════════════════════════════════════════╝

  Enter expression (e.g. 10 + 5): 25 / 4
  ✔  25.0000 / 4.00000 = 6.25000

  Enter expression (e.g. 10 + 5): 7 * 8
  ✔  7.00000 * 8.00000 = 56.0000

  Enter expression (e.g. 10 + 5): 5 / 0
  ✘  Error [Division]: Division by zero is undefined.

  Enter expression (e.g. 10 + 5): history
  #    Calculation
  1    25.0000 / 4.00000 = 6.25000
  2    7.00000 * 8.00000 = 56.0000
  3    Error [Division]: Division by zero is undefined.
```

---

## Extending the Calculator

To add a new operation (e.g. Modulo):

```java
// 1. Create the class — that's it, no other file changes needed
public class Modulo implements Operation {
    public double execute(double a, double b) { return a % b; }
    public String getSymbol() { return "%"; }
    public String getName()   { return "Modulo"; }
}

// 2. Register it at startup
calculator.registerOperation(new Modulo());
```

---

## Tech Stack

- **Language**: Java 8+  
- **Paradigm**: Object-Oriented Programming  
- **Dependencies**: None (pure Java, no frameworks)
