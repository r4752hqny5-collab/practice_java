package practice23;

import practice23.task1.ArrayQueue;
import practice23.task1.ArrayQueueADT;
import practice23.task1.ArrayQueueModule;
import practice23.task2.LinkedQueue;

public class QueueTest {
    private static int checks;

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Проверка " + (checks + 1) + " не пройдена.");
        }
        checks++;
    }

    private static void testQueue(Queue queue) {
        check(queue.isEmpty() && queue.size() == 0);
        for (int i = 0; i < 40; i++) {
            queue.enqueue(i);
        }
        for (int i = 0; i < 30; i++) {
            check(queue.element().equals(i));
            check(queue.dequeue().equals(i));
        }
        for (int i = 40; i < 100; i++) {
            queue.enqueue(i);
        }
        check(queue.size() == 70);
        for (int i = 30; i < 100; i++) {
            check(queue.dequeue().equals(i));
        }
        boolean emptyError = false;
        try {
            queue.dequeue();
        } catch (IllegalStateException e) {
            emptyError = true;
        }
        check(emptyError && queue.size() == 0);
        boolean elementError = false;
        try {
            queue.element();
        } catch (IllegalStateException e) {
            elementError = true;
        }
        check(elementError && queue.isEmpty());
        boolean nullError = false;
        try {
            queue.enqueue(null);
        } catch (IllegalArgumentException e) {
            nullError = true;
        }
        check(nullError && queue.isEmpty());
        queue.enqueue("после ошибки");
        check(queue.dequeue().equals("после ошибки"));
        queue.enqueue(1);
        queue.enqueue(2);
        queue.clear();
        check(queue.size() == 0 && queue.isEmpty());
        queue.enqueue(3);
        check(queue.element().equals(3));
        queue.clear();
        queue.clear();
        check(queue.isEmpty());
    }

    private static void testModule() {
        ArrayQueueModule.clear();
        for (int i = 0; i < 40; i++) {
            ArrayQueueModule.enqueue(i);
        }
        for (int i = 0; i < 30; i++) {
            check(ArrayQueueModule.element().equals(i));
            check(ArrayQueueModule.dequeue().equals(i));
        }
        for (int i = 40; i < 100; i++) {
            ArrayQueueModule.enqueue(i);
        }
        check(ArrayQueueModule.size() == 70);
        for (int i = 30; i < 100; i++) {
            check(ArrayQueueModule.dequeue().equals(i));
        }
        boolean error = false;
        try {
            ArrayQueueModule.dequeue();
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error && ArrayQueueModule.isEmpty());
        boolean elementError = false;
        try {
            ArrayQueueModule.element();
        } catch (IllegalStateException e) {
            elementError = true;
        }
        check(elementError && ArrayQueueModule.size() == 0);
        boolean nullError = false;
        try {
            ArrayQueueModule.enqueue(null);
        } catch (IllegalArgumentException e) {
            nullError = true;
        }
        check(nullError && ArrayQueueModule.isEmpty());
        ArrayQueueModule.enqueue("готово");
        check(ArrayQueueModule.element().equals("готово"));
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty());
        ArrayQueueModule.enqueue(7);
        check(ArrayQueueModule.dequeue().equals(7));
    }

    private static void testAdt() {
        ArrayQueueADT queue = new ArrayQueueADT();
        ArrayQueueADT other = new ArrayQueueADT();
        ArrayQueueADT.enqueue(other, "отдельная очередь");
        for (int i = 0; i < 40; i++) {
            ArrayQueueADT.enqueue(queue, i);
        }
        for (int i = 0; i < 30; i++) {
            check(ArrayQueueADT.element(queue).equals(i));
            check(ArrayQueueADT.dequeue(queue).equals(i));
        }
        for (int i = 40; i < 100; i++) {
            ArrayQueueADT.enqueue(queue, i);
        }
        check(ArrayQueueADT.size(queue) == 70);
        for (int i = 30; i < 100; i++) {
            check(ArrayQueueADT.dequeue(queue).equals(i));
        }
        boolean error = false;
        try {
            ArrayQueueADT.dequeue(queue);
        } catch (IllegalStateException e) {
            error = true;
        }
        check(error && ArrayQueueADT.isEmpty(queue));
        boolean elementError = false;
        try {
            ArrayQueueADT.element(queue);
        } catch (IllegalStateException e) {
            elementError = true;
        }
        check(elementError && ArrayQueueADT.size(queue) == 0);
        boolean nullError = false;
        try {
            ArrayQueueADT.enqueue(queue, null);
        } catch (IllegalArgumentException e) {
            nullError = true;
        }
        check(nullError && ArrayQueueADT.isEmpty(queue));
        ArrayQueueADT.enqueue(queue, 1);
        ArrayQueueADT.clear(queue);
        check(ArrayQueueADT.isEmpty(queue));
        ArrayQueueADT.enqueue(queue, 2);
        check(ArrayQueueADT.dequeue(queue).equals(2));
        check(ArrayQueueADT.size(other) == 1);
        check(ArrayQueueADT.dequeue(other).equals("отдельная очередь"));
    }

    public static void main(String[] args) {
        testModule();
        testAdt();
        testQueue(new ArrayQueue());
        testQueue(new LinkedQueue());
        Queue first = new ArrayQueue();
        Queue second = new ArrayQueue();
        first.enqueue(1);
        check(second.isEmpty());
        System.out.println("Проверки очередей пройдены: " + checks);
    }
}
