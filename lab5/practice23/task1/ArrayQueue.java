package practice23.task1;

import practice23.AbstractQueue;

/*
 * Обозначения: Q = [q0, ..., q(n-1)] — очередь перед операцией, n — её размер.
 * Q_old — последовательность до вызова. q0 извлекается первым (FIFO).
 * Инвариант на границах публичных операций:
 * elements != null, elements.length > 0; 0 <= head < elements.length;
 * 0 <= size <= elements.length.
 * Элемент qi находится в elements[(head + i) % elements.length] при 0 <= i < size.
 * Все элементы очереди отличны от null; остальные ячейки равны null.
 * При расширении массива сохраняются порядок FIFO и все элементы очереди.
 * Публичные методы и их контракты наследуются из AbstractQueue (см. также Queue).
 * Полный инвариант восстанавливается после обновления size в AbstractQueue.
 */
public class ArrayQueue extends AbstractQueue {
    private Object[] elements = new Object[5];
    private int head;

    /*
     * Предусловие: element != null, инвариант выполнен.
     * Постусловие: element добавлен в конец хранилища; прежний порядок сохранён.
     * size здесь не меняется: его увеличивает AbstractQueue.enqueue.
     */
    @Override
    protected void enqueueImpl(Object element) {
        if (size == elements.length) {
            Object[] bigger = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                bigger[i] = elements[(head + i) % elements.length];
            }
            elements = bigger;
            head = 0;
        }
        elements[(head + size) % elements.length] = element;
    }

    /*
     * Предусловие: size > 0, инвариант выполнен.
     * Постусловие: возвращён первый элемент; состояние не изменено.
     */
    @Override
    protected Object elementImpl() {
        return elements[head];
    }

    /*
     * Предусловие: size > 0, инвариант выполнен.
     * Постусловие: первый элемент удалён из хранилища; порядок остальных сохранён.
     * size здесь не меняется: его уменьшает AbstractQueue.dequeue.
     */
    @Override
    protected void dequeueImpl() {
        elements[head] = null;
        head = (head + 1) % elements.length;
    }

    /*
     * Предусловие: инвариант выполнен.
     * Постусловие: хранилище пусто; size здесь не меняется.
     * AbstractQueue.clear затем устанавливает size = 0.
     */
    @Override
    protected void clearImpl() {
        elements = new Object[5];
        head = 0;
    }
}
