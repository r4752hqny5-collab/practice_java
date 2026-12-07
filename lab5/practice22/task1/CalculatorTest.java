package practice22.task1;

public class CalculatorTest {
    private static int checks;

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Проверка " + (checks + 1) + " не пройдена.");
        }
        checks++;
    }

    private static void expectError(RpnCalculator calculator, String expression) {
        boolean error = false;
        try {
            calculator.calculate(expression);
        } catch (RuntimeException e) {
            error = true;
        }
        check(error);
    }

    public static void main(String[] args) {
        RpnCalculator calculator = new RpnCalculator();
        check(calculator.calculate("2 3 +") == 5);
        check(calculator.calculate("2 3 * 4 5 * +") == 26);
        check(calculator.calculate("8 3 -") == 5);
        check(calculator.calculate("8 2 /") == 4);
        check(calculator.calculate("-3 2.5 *") == -7.5);
        check(calculator.calculate("  2\t3\n+  ") == 5);
        check(calculator.calculate("42") == 42);
        check(calculator.calculate("2 3 4 5 6 * + - /") == 2.0 / -31);

        String[] invalid = {
            "", "   ", "1 2 + *", "1 +", "2 3", "+", "hello",
            "1 0 /", "1 -0.0 /", "NaN", "Infinity", "1e309", "1e308 1e308 *"
        };
        for (int i = 0; i < invalid.length; i++) {
            expectError(calculator, invalid[i]);
        }
        expectError(calculator, null);
        check(calculator.calculate("5 4 +") == 9);

        ArrayStack stack = new ArrayStack(2);
        check(stack.isEmpty());
        stack.push(10);
        stack.push(20);
        check(stack.isFull());
        boolean overflow = false;
        try {
            stack.push(30);
        } catch (IllegalStateException e) {
            overflow = true;
        }
        check(overflow && stack.size() == 2);
        check(stack.peek() == 20 && stack.size() == 2);
        check(stack.pop() == 20);
        check(stack.pop() == 10);
        boolean underflow = false;
        try {
            stack.pop();
        } catch (IllegalStateException e) {
            underflow = true;
        }
        check(underflow && stack.size() == 0 && stack.isEmpty());
        stack.push(7);
        check(stack.pop() == 7);
        System.out.println("Проверки калькулятора и стека пройдены: " + checks);
    }
}
