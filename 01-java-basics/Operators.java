
public class Operators {

    public static void main(String[] args) {

        int a = 10;
        int b = 3;

        // 1. Arithmetic Operators
        System.out.println("=== Arithmetic Operators ===");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // 2. Unary Operators
        System.out.println("\n=== Unary Operators ===");
        int x = 5;
        System.out.println("Post-increment: " + x++);
        System.out.println("After post-increment: " + x);
        System.out.println("Pre-increment: " + (++x));

        // 3. Relational Operators
        System.out.println("\n=== Relational Operators ===");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        // 4. Logical Operators
        System.out.println("\n=== Logical Operators ===");
        boolean first = true;
        boolean second = false;

        System.out.println("AND: " + (first && second));
        System.out.println("OR: " + (first || second));
        System.out.println("NOT: " + (!first));

        // 5. Assignment Operators
        System.out.println("\n=== Assignment Operators ===");
        int number = 10;
        number += 5;
        System.out.println("After += 5: " + number);

        number *= 2;
        System.out.println("After *= 2: " + number);

        // 6. Ternary Operator
        System.out.println("\n=== Ternary Operator ===");
        int age = 24;

        String eligibility = (age >= 18)
                ? "Eligible"
                : "Not Eligible";

        System.out.println("Eligibility: " + eligibility);

        // 7. Bitwise Operators
        System.out.println("\n=== Bitwise Operators ===");
        System.out.println("AND: " + (a & b));
        System.out.println("OR: " + (a | b));
        System.out.println("XOR: " + (a ^ b));
        System.out.println("Left Shift: " + (a << 1));

        // 8. Operator Precedence
        System.out.println("\n=== Operator Precedence ===");
        System.out.println("10 + 5 * 2 = " + (10 + 5 * 2));
        System.out.println("(10 + 5) * 2 = " + ((10 + 5) * 2));
    }
}
