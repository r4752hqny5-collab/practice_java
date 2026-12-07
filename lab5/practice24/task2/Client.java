package practice24.task2;

public class Client {
    private Chair chair;

    public void setChair(Chair chair) {
        if (chair == null) {
            throw new IllegalArgumentException("Нужно выбрать стул.");
        }
        this.chair = chair;
    }

    public void sit() {
        if (chair == null) {
            throw new IllegalStateException("Стул ещё не выбран.");
        }
        chair.sit();
    }

    public void sit(Chair chair) {
        setChair(chair);
        sit();
    }
}
