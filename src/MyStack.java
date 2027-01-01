public class MyStack {
    private MyList list = new MyArrayList();

    public void push(Student item) {
        list.addLast(item);
    }

    public Student pop() {
        Student popped = list.getLast();
        list.removeLast();
        return popped;
    }

    public Student peek() {
        return list.getLast();
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }
}