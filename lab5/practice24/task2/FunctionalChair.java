package practice24.task2;

public class FunctionalChair implements Chair {
    public int sum(int first, int second) {
        return first + second;
    }

    @Override
    public void sit() {
        System.out.println("Клиент сидит на многофункциональном стуле.");
    }
}
