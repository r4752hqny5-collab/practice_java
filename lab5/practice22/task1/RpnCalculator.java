package practice22.task1;

import java.util.Scanner;

public class RpnCalculator {
    public double calculate(String expression) {
        if (expression == null || expression.length() == 0) {
            throw new IllegalArgumentException("Введите выражение в обратной польской записи.");
        }
        ArrayStack stack = new ArrayStack(expression.length());
        Scanner scanner = new Scanner(expression);
        while (scanner.hasNext()) {
            String token = scanner.next();
            if (isOperation(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Недостаточно чисел для операции " + token);
                }
                double right = stack.pop();
                double left = stack.pop();
                stack.push(apply(left, right, token));
            } else {
                double value;
                try {
                    value = Double.parseDouble(token);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Неизвестное число или операция: " + token);
                }
                checkNumber(value);
                stack.push(value);
            }
        }
        scanner.close();
        if (stack.size() != 1) {
            throw new IllegalArgumentException("В выражении должен получиться один результат.");
        }
        return stack.pop();
    }

    private boolean isOperation(String token) {
        return token.equals("+") || token.equals("-")
                || token.equals("*") || token.equals("/");
    }

    private double apply(double left, double right, String operation) {
        double result;
        switch (operation) {
            case "+":
                result = left + right;
                break;
            case "-":
                result = left - right;
                break;
            case "*":
                result = left * right;
                break;
            default:
                if (right == 0) {
                    throw new ArithmeticException("Деление на ноль.");
                }
                result = left / right;
        }
        checkNumber(result);
        return result;
    }

    private void checkNumber(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new ArithmeticException("Число или результат выходит за допустимые границы.");
        }
    }
}
