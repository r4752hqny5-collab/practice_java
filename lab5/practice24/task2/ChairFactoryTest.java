package practice24.task2;

public class ChairFactoryTest {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        VictorianChair victorian = factory.createVictorianChair();
        MagicChair magic = factory.createMagicChair();
        FunctionalChair functional = factory.createFunctionalChair();
        Client client = new Client();
        client.setChair(victorian);
        client.sit();
        client.sit(magic);
        magic.doMagic();
        client.sit(functional);
        System.out.println("Сумма 2 и 3: " + functional.sum(2, 3));
        if (victorian.getAge() != 100 || functional.sum(2, 3) != 5
                || factory.createMagicChair() == magic) {
            throw new AssertionError("Фабрика стульев работает неверно.");
        }
        System.out.println("Проверки фабрики пройдены.");
    }
}
