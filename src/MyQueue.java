public class MyQueue {
    private MyList list = new MyLinkedList();

    public void enqueue(Student item) {
        list.addLast(item);
    }

    public Student dequeue() {
        Student temp = list.getFirst();
        list.removeFirst();
        return temp;
    }

    public Student peek() {
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }
}