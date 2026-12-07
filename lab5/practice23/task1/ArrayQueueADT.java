package practice23.task1;

/*
 * Каждый объект хранит отдельную очередь; ссылка queue передаётся явно.
 * Обозначения: Q = [q0, ..., q(n-1)] — очередь перед операцией, n — её размер.
 * Q_old — последовательность до вызова. q0 извлекается первым (FIFO).
 * Инвариант на границах публичных операций:
 * elements != null, elements.length > 0; 0 <= head < elements.length;
 * 0 <= size <= elements.length.
 * Элемент qi находится в elements[(head + i) % elements.length] при 0 <= i < size.
 * Все элементы очереди отличны от null; остальные ячейки равны null.
 * При расширении массива сохраняются порядок FIFO и все элементы очереди.
 */
public class ArrayQueueADT {
    private Object[] elements = new Object[5];
    private int head;
    private int size;

    /*
     * Дополнительное предусловие: queue != null; Q и n относятся к queue.
     * Предусловие: element != null.
     * Постусловие: Q = Q_old + [element], size = n + 1; прежний порядок сохранён.
     * Если element == null, выбрасывается IllegalArgumentException; очередь не меняется.
     */
    public static void enqueue(ArrayQueueADT queue, Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null в очередь.");
        }
        if (queue.size == queue.elements.length) {
            Object[] bigger = new Object[queue.elements.length * 2];
            for (int i = 0; i < queue.size; i++) {
                bigger[i] = queue.elements[(queue.head + i) % queue.elements.length];
            }
            queue.elements = bigger;
            queue.head = 0;
        }
        queue.elements[(queue.head + queue.size) % queue.elements.length] = element;
        queue.size++;
    }

    /*
     * Дополнительное предусловие: queue != null; Q и n относятся к queue.
     * Предусловие: n > 0.
     * Постусловие: возвращён q0; очередь и её размер не изменены.
     * Для пустой очереди выбрасывается IllegalStateException без изменения состояния.
     */
    public static Object element(ArrayQueueADT queue) {
        checkNotEmpty(queue);
        return queue.elements[queue.head];
    }

    /*
     * Дополнительное предусловие: queue != null; Q и n относятся к queue.
     * Предусловие: n > 0.
     * Постусловие: возвращён прежний q0, Q = [q1, ..., q(n-1)], size = n - 1.
     * Для пустой очереди выбрасывается IllegalStateException без изменения состояния.
     */
    public static Object dequeue(ArrayQueueADT queue) {
        checkNotEmpty(queue);
        Object result = queue.elements[queue.head];
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return result;
    }

    /*
     * Дополнительное предусловие: queue != null; Q и n относятся к queue.
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: возвращено n; очередь не изменена.
     */
    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }

    /*
     * Дополнительное предусловие: queue != null; Q и n относятся к queue.
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: возвращено true тогда и только тогда, когда n == 0; очередь не изменена.
     */
    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }

    /*
     * Дополнительное предусловие: queue != null; Q и n относятся к queue.
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: Q = [], size = 0, isEmpty() == true.
     */
    public static void clear(ArrayQueueADT queue) {
        queue.elements = new Object[5];
        queue.head = 0;
        queue.size = 0;
    }

    private static void checkNotEmpty(ArrayQueueADT queue) {
        if (isEmpty(queue)) {
            throw new IllegalStateException("Очередь пуста.");
        }
    }
}
