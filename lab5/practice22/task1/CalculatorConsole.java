package practice22.task1;

import java.util.Scanner;

public class CalculatorConsole {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Обратная польская запись: например, 2 3 +");
        System.out.print("Введите выражение: ");
        RpnCalculator calculator = new RpnCalculator();
        try {
            System.out.println("Результат: " + calculator.calculate(scanner.nextLine()));
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
