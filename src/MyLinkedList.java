import java.util.Iterator;

public class MyLinkedList implements MyList {
    private class MyNode {
        Student element;
        MyNode next;
        MyNode prev;

        MyNode(Student element) {
            this.element = element;
        }
    }

    private MyNode head;
    private MyNode tail;
    private int size = 0;

    @Override
    public void add(Student item) {
        addLast(item);
    }

    @Override
    public void addFirst(Student item) {
        MyNode node = new MyNode(item);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    @Override
    public void addLast(Student item) {
        MyNode node = new MyNode(item);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            node.prev = tail;
            tail.next = node;
            tail = node;
        }
        size++;
    }

    @Override
    public void add(Student item, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
        if (index == 0) {
            addFirst(item);
            return;
        }
        if (index == size) {
            addLast(item);
            return;
        }
        MyNode after = getNode(index);
        MyNode before = after.prev;
        MyNode node = new MyNode(item);
        node.prev = before;
        node.next = after;
        before.next = node;
        after.prev = node;
        size++;
    }

    @Override
    public void set(Student item, int index) {
        getNode(index).element = item;
    }

    @Override
    public Student get(int index) {
        return getNode(index).element;
    }

    @Override
    public Student getFirst() {
        return get(0);
    }

    @Override
    public Student getLast() {
        return get(size - 1);
    }

    @Override
    public Student remove(int index) {
        return unlink(getNode(index));
    }

    @Override
    public Student removeFirst() {
        return remove(0);
    }

    @Override
    public Student removeLast() {
        return remove(size - 1);
    }

    @Override
    public void sort() {
        for (int i = 0; i < size - 1; i++) {
            MyNode cur = head;
            for (int j = 0; j < size - 1 - i; j++) {
                if (cur.element.compareTo(cur.next.element) > 0) {
                    Student temp = cur.element;
                    cur.element = cur.next.element;
                    cur.next.element = temp;
                }
                cur = cur.next;
            }
        }
    }

    @Override
    public int indexOf(Student item) {
        int i = 0;
        for (MyNode cur = head; cur != null; cur = cur.next) {
            if (cur.element.equals(item)) return i;
            i++;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Student item) {
        int i = size - 1;
        for (MyNode cur = tail; cur != null; cur = cur.prev) {
            if (cur.element.equals(item)) return i;
            i--;
        }
        return -1;
    }

    @Override
    public boolean exists(Student item) {
        return indexOf(item) != -1;
    }

    @Override
    public Student[] toArray() {
        Student[] result = new Student[size];
        int i = 0;
        for (MyNode cur = head; cur != null; cur = cur.next) {
            result[i++] = cur.element;
        }
        return result;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<Student> iterator() {
        return new MyIterator();
    }

    private class MyIterator implements Iterator<Student> {
        private MyNode cur = head;

        @Override
        public boolean hasNext() {
            return cur != null;
        }

        @Override
        public Student next() {
            if (cur == null) throw new IndexOutOfBoundsException("No more elements");
            Student item = cur.element;
            cur = cur.next;
            return item;
        }
    }
    private MyNode getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
        MyNode cur;
        if (index < size / 2) {
            cur = head;
            for (int i = 0; i < index; i++) cur = cur.next;
        } else {
            cur = tail;
            for (int i = size - 1; i > index; i--) cur = cur.prev;
        }
        return cur;
    }
    private Student unlink(MyNode node) {
        if (node.prev == null) head = node.next;
        else node.prev.next = node.next;

        if (node.next == null) tail = node.prev;
        else node.next.prev = node.prev;

        size--;
        return node.element;
    }
}