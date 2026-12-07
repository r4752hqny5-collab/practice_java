package practice24.task2;

public class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магический стул творит магию.");
    }

    @Override
    public void sit() {
        System.out.println("Клиент сидит на магическом стуле.");
    }
}
