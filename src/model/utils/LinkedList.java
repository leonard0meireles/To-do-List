package model.utils;

import java.util.Iterator;
import java.util.function.Consumer;

/**
 * Linked list implemented by the author to understand how it works.
 * 
 * @author Leonardo
 */
public class LinkedList<T> implements Iterable<T> {
    private Node<T> head;
    private int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Add a new element at the start of the Linked List.
     * 
     * @param T
     * @param item
     */
    public <T> void addAtStart(T item) {
        Node<T> node = new Node<T>(item);
        if (this.isEmpty()) {
            setHead(node);
            setSize(1);
            return;
        }
        Node<T> aux = getHead();
        setHead(node);
        node.setNext(aux);
    }

    /**
     * Add a new element at the end of the Linked List.
     * 
     * @param T
     * @param item
     */
    public <T> void addAtEnd(T item) {
        Node node = new Node<T>(item);
        if (this.isEmpty()) {
            this.head = node;
            this.size++;
            return;
        }

        Node current = this.head;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        current.setNext(node);
        this.size++;
    }

    /**
     * Get an element on the list by the index on a Linked List.
     * 
     * @param T
     * @param index
     * @return object if exists, else null.
     */
    public T get(int index) {
        Node<T> current = getNode(index);
        if (current != null) {
            return current.getValue();
        }
        return null;
    }

    /**
     * Get the node by the index of the element on a Linked List.
     * 
     * @param index
     * @return node
     * @throws null if the index is out of bounds.
     */
    private <T> Node getNode(int index) {
        if (index < 0 || index > this.size()) {
            return null;
        }
        int i = 0;
        Node current = this.getHead();
        while (i != index) {
            current = current.getNext();
            i++;
        }
        return current;
    }

    /**
     * Add an element in the list on the position.
     * If position is zero, will add at the start;
     * If position does not exists, throws IndexOutOfBoundsException;
     * 
     * @param element
     * @param position
     */
    public <T> void addAtPosition(int position, T element) {
        if (position == 0) {
            this.addAtStart(element);
            return;
        }
        if (getNode(position) == null) {
            this.addAtEnd(element);
            return;
        }
        Node node = new Node<T>(element);
        Node aux = getNode(position - 1);
        node.setNext(aux.getNext());
        aux.setNext(node);
        this.setSize(this.size() + 1);
    }

    /**
     * Returns the index of the element in a Linked List.
     * 
     * @param element
     * @return index of the element type T or -1 if the element was not found in a
     *         list.
     */
    public int indexOf(T element) {
        Node current = this.head;
        int i = 0;
        while (current != null) {
            if (current.getValue().equals(element)) {
                return i;
            }
            current = current.getNext();
            i++;
        }
        return -1;
    }

    /**
     * Verify if an element exist in a list.
     * 
     * @param element
     * @return true if the element exists, else false;
     */
    public boolean contains(T element) {
        int indexElem = this.indexOf(element);
        if (indexElem != -1) {
            return true;
        }
        return false;
    }

    /**
     * Remove an element by a position.
     * 
     * @param index
     * @return element removed or null if the position does not exists.
     */
    public T removeAtPosition(int index) {
        if (this.isEmpty() || this.get(index) == null) {
            return null;
        }
        T item = null;
        Node<T> aux = null;
        if (index == 0) {
            item = this.head.getValue();
            this.setHead(this.head.getNext());
            this.size--;
            return item;
        }
        if (index == this.size - 1) {
            item = this.get(index);
            aux = this.getNode(index - 1);
            aux.setNext(null);
            this.size--;
            return item;
        }
        aux = this.getNode(index - 1);
        item = (aux.getNext()).getValue();
        aux.setNext((aux.getNext()).getNext());
        this.size--;
        return item;
    }

    /**
     * Remove the first occurence of an element on a list.
     * 
     * @param element
     * @return true if the the list contains the element, else false.
     */
    public boolean remove(T element) {
        int index = this.indexOf(element);
        if (this.isEmpty() || index == -1) {
            return false;
        }
        this.removeAtPosition(index);
        return true;
    }

    /**
     * print nodes in the linked list.
     */
    public void printLinkedList() {
        Node current = this.head;
        while (current != null) {
            System.out.println(current.value);
            current = current.next;
        }
    }

    /**
     * 
     * @return true, if is empty, otherwise false
     */
    public boolean isEmpty() {
        return (getHead() == null) ? true : false;
    }

    /**
     * Clear the list and erase all the list data.
     */
    public void clear() {
        setHead(null);
        setSize(0);
    }

    /**
     * Returns the first element in the linked list, otherwise, the head
     * 
     * @return head
     */
    public Node<T> getHead() {
        return this.head;
    }

    private void setHead(Node node) {
        this.head = node;
    }

    /**
     * Get the size of the list.
     * 
     * @return the size of the linked list, if it is empty, returns zero;
     */
    public int size() {
        return this.size;
    }

    private void setSize(int size) {
        this.size = size;
    }

    public Node<T> getTail() {
        return this.getNode(size - 1);
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        Iterable.super.forEach(action);
    }

    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator(this);
    }

    public Object[] toArray() {
        Object[] vect = new Object[size()];
        Node<T> current = this.head;
        for (int i = 0; i < size(); i++) {
            vect[i] = current.getValue();
            current = current.getNext();
        }
        return vect;
    }

    @Override
    public String toString() {
        if (this.isEmpty() == true) {
            return "[]";
        }
        StringBuilder builder = new StringBuilder("[");
        Node<T> current = this.head;
        while (current.getNext() != null) {
            builder.append(current.getValue()).append(",");
            current = current.getNext();
        }
        builder.append(current.getValue()).append("]");
        return builder.toString();
    }

    class LinkedListIterator implements Iterator<T> {

        Node<T> current;

        public LinkedListIterator(LinkedList list) {
            current = list.getHead();
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            T value = current.getValue();
            current = current.getNext();
            return value;
        }

        @Override
        public void remove() {
            Iterator.super.remove();
        }

        @Override
        public void forEachRemaining(Consumer<? super T> action) {
            Iterator.super.forEachRemaining(action);
        }

    }

    class Node<T> {
        private T value;
        private Node<T> next;

        public Node(T value) {
            this.value = value;
            this.next = null;
        }

        public T getValue() {
            return value;
        }

        private void setValue(T value) {
            this.value = value;
        }

        public Node<T> getNext() {
            return next;
        }

        private void setNext(Node<T> next) {
            this.next = next;
        }

        @Override
        public String toString() {
            return super.toString();
        }
    }

}
