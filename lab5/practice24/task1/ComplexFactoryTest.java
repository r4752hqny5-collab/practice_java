package practice24.task1;

public class ComplexFactoryTest {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        Complex zero = factory.createComplex();
        Complex first = factory.createComplex(3, 4);
        Complex second = factory.createComplex(-2, -5);
        System.out.println("По умолчанию: " + zero);
        System.out.println("Первое число: " + first);
        System.out.println("Второе число: " + second);
        if (zero.getReal() != 0 || zero.getImaginary() != 0
                || first.getReal() != 3 || first.getImaginary() != 4
                || second.getReal() != -2 || second.getImaginary() != -5
                || factory.createComplex() == zero) {
            throw new AssertionError("Фабрика комплексных чисел работает неверно.");
        }
        System.out.println("Проверки фабрики пройдены.");
    }
}
