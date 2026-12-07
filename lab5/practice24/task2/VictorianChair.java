package practice24.task2;

public class VictorianChair implements Chair {
    private int age;

    public VictorianChair(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст стула не может быть отрицательным.");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public void sit() {
        System.out.println("Клиент сидит на викторианском стуле возрастом " + age + " лет.");
    }
}
