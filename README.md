# Calculator

Calculator project built in two versions: Java (terminal) and Web (HTML + CSS + JS).

## Features

- ➕ Addition
- ➖ Subtraction
- ✖️ Multiplication
- ➗ Division (with protection against division by zero)
- % Percentage
- Support for decimal numbers
- Chained operations

## Java Version (terminal)

### Prerequisites

Java JDK 8 or higher installed

### How to run

# Compile
javac src/Calculadora.java -d out

# Run
java -cp out Calculadora

### Usage example

╔══════════════════════════╗
║        CALCULATOR        ║
╚══════════════════════════╝
Available operations:
  1 → Addition       (+)
  2 → Subtraction    (-)
  3 → Multiplication (×)
  4 → Division       (÷)
  5 → Percentage     (%)
  0 → Exit

Choose an operation: 1
Enter the first number: 150
Enter the second number: 75
Operation: 150.00 + 75.00
──────────────────────────
Result: 225
──────────────────────────

## Web Version

### How to use

Open the index.html file directly in your browser — no installation required.

### Additional web version features

- Physical keyboard support (digits, operators, Enter, Backspace, Escape)
- Displays the current expression on screen as you type
- Chained operations (e.g., 5 + 3 × 2)

## Project structure

calculadora/
├── index.html            # Web version (HTML + CSS + JS)
├── src/
│   └── Calculadora.java  # Java version (terminal)
└── README.md

## Technologies

| Version | Technologies |
|---------|---------------|
| Java    | Java SE, Scanner |
| Web     | HTML5, CSS3, JavaScript (ES6) |

Project built to practice programming logic.
