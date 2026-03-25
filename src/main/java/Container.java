/**
 * Пользовательский контейнер для хранения целых чисел.
 * Реализован на основе односвязного списка.
 */
public class Container {

    /**
     * Внутренний вспомогательный класс, представляющий узел списка.
     */
    private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private int size;

    /**
     * Добавляет элемент в конец
     * @param value число для добавления
     */
    public void add(int value) {
        if (head == null) {
            head = new Node(value);
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(value);
        }
        size++;
    }

    /**
     * Возвращает значение по индексу
     * @param index позиция в списке
     * @return значение числа
     * @throws IndexOutOfBoundsException если индекс неверный
     */
    public int get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;
    }

    /**
     * Удаляет элемент по индексу
     * @param index позиция удаляемого элемента
     */
    public void remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();

        if (index == 0) {
            head = head.next;
        } else {
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            current.next = current.next.next;
        }
        size--;
    }

    /**
     * Возвращает текущий размер контейнера
     */
    public int size() {
        return size;
    }
}