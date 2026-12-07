package practice23.task1;

/*
 * Одна общая очередь: состояние хранится в статических полях.
 * Обозначения: Q = [q0, ..., q(n-1)] — очередь перед операцией, n — её размер.
 * Q_old — последовательность до вызова. q0 извлекается первым (FIFO).
 * Инвариант на границах публичных операций:
 * elements != null, elements.length > 0; 0 <= head < elements.length;
 * 0 <= size <= elements.length.
 * Элемент qi находится в elements[(head + i) % elements.length] при 0 <= i < size.
 * Все элементы очереди отличны от null; остальные ячейки равны null.
 * При расширении массива сохраняются порядок FIFO и все элементы очереди.
 */
public class ArrayQueueModule {
    private static Object[] elements = new Object[5];
    private static int head;
    private static int size;

    private ArrayQueueModule() {
    }

    /*
     * Предусловие: element != null.
     * Постусловие: Q = Q_old + [element], size = n + 1; прежний порядок сохранён.
     * Если element == null, выбрасывается IllegalArgumentException; очередь не меняется.
     */
    public static void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null в очередь.");
        }
        if (size == elements.length) {
            Object[] bigger = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                bigger[i] = elements[(head + i) % elements.length];
            }
            elements = bigger;
            head = 0;
        }
        elements[(head + size) % elements.length] = element;
        size++;
    }

    /*
     * Предусловие: n > 0.
     * Постусловие: возвращён q0; очередь и её размер не изменены.
     * Для пустой очереди выбрасывается IllegalStateException без изменения состояния.
     */
    public static Object element() {
        checkNotEmpty();
        return elements[head];
    }

    /*
     * Предусловие: n > 0.
     * Постусловие: возвращён прежний q0, Q = [q1, ..., q(n-1)], size = n - 1.
     * Для пустой очереди выбрасывается IllegalStateException без изменения состояния.
     */
    public static Object dequeue() {
        checkNotEmpty();
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    /*
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: возвращено n; очередь не изменена.
     */
    public static int size() {
        return size;
    }

    /*
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: возвращено true тогда и только тогда, когда n == 0; очередь не изменена.
     */
    public static boolean isEmpty() {
        return size == 0;
    }

    /*
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: Q = [], size = 0, isEmpty() == true.
     */
    public static void clear() {
        elements = new Object[5];
        head = 0;
        size = 0;
    }

    private static void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста.");
        }
    }
}
