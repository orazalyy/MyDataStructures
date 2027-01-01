public interface MyList extends Iterable<Student> {
    void add(Student item);
    void set(Student item, int index);
    void add(Student item, int index);
    void addFirst(Student item);
    void addLast(Student item);
    Student get(int index);
    Student getFirst();
    Student getLast();
    Student remove(int index);
    Student removeFirst();
    Student removeLast();
    void sort();
    int indexOf(Student item);
    int lastIndexOf(Student item);
    boolean exists(Student item);
    Student[] toArray();
    void clear();
    int size();
}