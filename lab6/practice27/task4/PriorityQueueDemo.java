package practice27.task4;

import java.util.Set;
import java.util.TreeSet;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        Set<Integer> queue = new TreeSet<>();
        int[] priorities = {7, 3, 10, 1, 8, 2, 6, 4, 9, 5};
        for (int priority : priorities) {
            queue.add(priority);
        }

        System.out.println("Очередь из " + queue.size() + " элементов: " + queue);
        System.out.println("Извлечение по возрастанию приоритета:");
        for (int i = 0; i < 3 && !queue.isEmpty(); i++) {
            int first = queue.iterator().next();
            queue.remove(first);
            System.out.println(first);
        }
        System.out.println("Осталось элементов: " + queue.size());
    }
}
