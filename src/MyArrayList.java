import java.util.Iterator;

public class MyArrayList implements MyList {
    private Student[] arr = new Student[16];
    private int length;


    private void grow(){
        Student temp[] = new Student[arr.length * 2];
        for(int i = 0; i < length; ++i){
            temp[i] = arr[i];
        }
        arr = temp;
    }

    private void checkIndex(int index){
        if(index < 0 || index >= length){
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + length);
        }
    }

    @Override
    public void add(Student item) {
        if(length == arr.length) grow();
        arr[length++] = item;
    }

    @Override
    public void set(Student item, int index) {
        checkIndex(index);
        arr[index] = item;
    }

    @Override
    public void add(Student item, int index) {
        if(index < 0 || index > length){
            throw new IndexOutOfBoundsException("Index: " + index + ", size:" + length);
        }
        if(length == arr.length) grow();
        for(int i = length; i > index; --i){
            arr[i] = arr[i - 1];
        }
        arr[index] = item;
        length++;
    }

    @Override
    public void addFirst(Student item) {
        add(item, 0);
    }

    @Override
    public void addLast(Student item) {
        add(item, length);
    }

    @Override
    public Student get(int index) {
        return arr[index];
    }

    @Override
    public Student getFirst() {
        return arr[0];
    }

    @Override
    public Student getLast() {
        return get(length - 1);
    }

    @Override
    public Student remove(int index) {
        checkIndex(index);
        Student removed = arr[index];
        for(int i = index; i < length - 1; i++){
            arr[i] = arr[i + 1];
        }
        length--;
        arr[length] = null;
        return removed;
    }

    @Override
    public Student removeFirst() {
        return remove(0);
    }

    @Override
    public Student removeLast() {
        return remove(length - 1);
    }

    @Override
    public void sort() {
        for(int i = 0; i < length; ++i){
            for(int j = 0; j < length - i - 1; j++){
                if(arr[j].compareTo(arr[j + 1]) > 0){
                    Student temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    @Override
    public int indexOf(Student item) {
        for(int i = 0; i < length; i++){
            if(arr[i].equals(item)){
                return i;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Student item) {
        for(int i = length - 1; i >= 0; --i){
            if(arr[i].equals(item)){
                return i;
            }
        }
        return -1;
    }

    @Override
    public boolean exists(Student item) {
        if(indexOf(item) != -1){
            return true;
        }
        return false;
    }

    @Override
    public Student[] toArray() {
        Student[] New = new Student[length];
        for(int i = 0; i < length; i++){
            New[i] = arr[i];
        }
        return New;
    }

    @Override
    public void clear() {
        arr = new Student[16];
        length = 0;
    }

    @Override
    public int size() {
        return length;
    }

    @Override
    public Iterator<Student> iterator() {
        return new MyIterator();
    }
    private class MyIterator implements Iterator<Student> {
        private int cur = 0;

        @Override
        public boolean hasNext() {
            return cur < length;
        }

        @Override
        public Student next() {
            if (!hasNext()) throw new IndexOutOfBoundsException("No more elements");
            return arr[cur++];
        }
    }
}