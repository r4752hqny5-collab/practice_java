package practice23;

/*
 * Обозначения: Q = [q0, ..., q(n-1)] — очередь перед операцией, n — её размер.
 * Q_old — последовательность до вызова. q0 извлекается первым (FIFO).
 * Инвариант: size >= 0 и равен числу хранимых элементов.
 * После конструктора и каждой публичной операции выполняется инвариант конкретной очереди.
 * Общие проверки и изменение size выполняются здесь. Наследники изменяют только хранилище.
 * Между внутренними шагами операции соответствие size и хранилища может временно нарушаться.
 */
public abstract class AbstractQueue implements Queue {
    protected int size;

    /*
     * Предусловие: element != null.
     * Постусловие: Q = Q_old + [element], size = n + 1; прежний порядок сохранён.
     * Если element == null, выбрасывается IllegalArgumentException; очередь не меняется.
     */
    @Override
    public void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null в очередь.");
        }
        enqueueImpl(element);
        size++;
    }

    /*
     * Предусловие: n > 0.
     * Постусловие: возвращён q0; очередь и её размер не изменены.
     * Для пустой очереди выбрасывается IllegalStateException без изменения состояния.
     */
    @Override
    public Object element() {
        checkNotEmpty();
        return elementImpl();
    }

    /*
     * Предусловие: n > 0.
     * Постусловие: возвращён прежний q0, Q = [q1, ..., q(n-1)], size = n - 1.
     * Для пустой очереди выбрасывается IllegalStateException без изменения состояния.
     */
    @Override
    public Object dequeue() {
        checkNotEmpty();
        Object result = elementImpl();
        dequeueImpl();
        size--;
        return result;
    }

    /*
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: возвращено n; очередь не изменена.
     */
    @Override
    public int size() {
        return size;
    }

    /*
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: возвращено true тогда и только тогда, когда n == 0; очередь не изменена.
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /*
     * Предусловие: нет дополнительных ограничений.
     * Постусловие: Q = [], size = 0, isEmpty() == true.
     */
    @Override
    public void clear() {
        clearImpl();
        size = 0;
    }

    /*
     * Предусловие: инвариант очереди выполнен.
     * Постусловие: очередь не изменена; при size == 0 выбрасывается IllegalStateException.
     */
    private void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста.");
        }
    }

    /*
     * Предусловие: element != null, инвариант выполнен.
     * Постусловие: к хранилищу добавлен element; поле size не изменено.
     * AbstractQueue.enqueue увеличит size и восстановит полный инвариант.
     */
    protected abstract void enqueueImpl(Object element);
    /*
     * Предусловие: size > 0, инвариант выполнен.
     * Постусловие: возвращён первый элемент; состояние не изменено.
     */
    protected abstract Object elementImpl();
    /*
     * Предусловие: size > 0, инвариант выполнен.
     * Постусловие: первый элемент удалён из хранилища; поле size не изменено.
     * AbstractQueue.dequeue уменьшит size и восстановит полный инвариант.
     */
    protected abstract void dequeueImpl();
    /*
     * Предусловие: инвариант выполнен.
     * Постусловие: хранилище очищено; поле size не изменено.
     * AbstractQueue.clear установит size = 0 и восстановит полный инвариант.
     */
    protected abstract void clearImpl();
}
