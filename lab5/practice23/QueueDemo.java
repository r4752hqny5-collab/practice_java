package practice23;

import practice23.task1.ArrayQueue;
import practice23.task1.ArrayQueueADT;
import practice23.task1.ArrayQueueModule;
import practice23.task2.LinkedQueue;

public class QueueDemo {
    public static void main(String[] args) {
        ArrayQueueModule.clear();
        ArrayQueueModule.enqueue("Первый");
        ArrayQueueModule.enqueue("Второй");
        System.out.println("Модуль: " + ArrayQueueModule.dequeue());
        System.out.println("Осталось: " + ArrayQueueModule.size());

        ArrayQueueADT adt = new ArrayQueueADT();
        ArrayQueueADT.enqueue(adt, 10);
        ArrayQueueADT.enqueue(adt, 20);
        System.out.println("АТД: " + ArrayQueueADT.dequeue(adt));
        System.out.println("Следующий: " + ArrayQueueADT.element(adt));

        Queue[] queues = {new ArrayQueue(), new LinkedQueue()};
        for (int i = 0; i < queues.length; i++) {
            Queue queue = queues[i];
            System.out.println(queue.getClass());
            queue.enqueue(1);
            queue.enqueue(2);
            queue.enqueue(3);
            while (!queue.isEmpty()) {
                System.out.println(queue.dequeue());
            }
            queue.clear();
            System.out.println("Пуста: " + queue.isEmpty());
        }
    }
}
