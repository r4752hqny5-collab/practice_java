package practice23.task2;

import practice23.AbstractQueue;

/*
 * Обозначения: Q = [q0, ..., q(n-1)] — очередь перед операцией, n — её размер.
 * Q_old — последовательность до вызова. q0 извлекается первым (FIFO).
 * Инвариант на границах публичных операций: size >= 0.
 * size == 0 тогда и только тогда, когда head == null и tail == null.
 * При size > 0: head != null, tail != null, tail.next == null.
 * От head по next достижимо ровно size узлов; циклов нет; tail — последний узел.
 * Все value не равны null; порядок узлов соответствует порядку FIFO.
 * Публичные методы и их контракты наследуются из AbstractQueue (см. также Queue).
 * Полный инвариант восстанавливается после обновления size в AbstractQueue.
 */
public class LinkedQueue extends AbstractQueue {
    private Node head;
    private Node tail;

    private static class Node {
        private Object value;
        private Node next;

        private Node(Object value) {
            this.value = value;
        }
    }

    /*
     * Предусловие: element != null, инвариант выполнен.
     * Постусловие: element добавлен в конец хранилища; прежний порядок сохранён.
     * size здесь не меняется: его увеличивает AbstractQueue.enqueue.
     */
    @Override
    protected void enqueueImpl(Object element) {
        Node node = new Node(element);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
    }

    /*
     * Предусловие: size > 0, инвариант выполнен.
     * Постусловие: возвращён первый элемент; состояние не изменено.
     */
    @Override
    protected Object elementImpl() {
        return head.value;
    }

    /*
     * Предусловие: size > 0, инвариант выполнен.
     * Постусловие: первый элемент удалён из хранилища; порядок остальных сохранён.
     * size здесь не меняется: его уменьшает AbstractQueue.dequeue.
     */
    @Override
    protected void dequeueImpl() {
        head = head.next;
        if (head == null) {
            tail = null;
        }
    }

    /*
     * Предусловие: инвариант выполнен.
     * Постусловие: хранилище пусто; size здесь не меняется.
     * AbstractQueue.clear затем устанавливает size = 0.
     */
    @Override
    protected void clearImpl() {
        head = null;
        tail = null;
    }
}
