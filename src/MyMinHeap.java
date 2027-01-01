public class MyMinHeap {
    private MyList list = new MyArrayList();

    public Student getMin(){
        return list.getFirst();
    }

    public boolean isEmpty(){
        return list.size() == 0;
    }

    public int size(){
        return list.size();
    }

    private void swap(int a, int b) {
        Student temp = list.get(a);
        list.set(list.get(b), a);
        list.set(temp, b);
    }

    private void siftUp(int i){
        while(i > 0){
            int parent = (i - 1) / 2;
            if(list.get(i).compareTo(list.get(parent)) >= 0){
                return;
            }

            swap(i, parent);
            i = parent;
        }
    }

    private void siftDown(int i){
        while(true){
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int min = i;
            //1. if left < list.size() and left less than min then min = left;
            if(left < list.size() && list.get(left).compareTo(list.get(min)) < 0){
                min = left;
            }
            //2. the same thing for Right...
            if(right < list.size() && list.get(right).compareTo(list.get(min)) < 0){
                min = right;
            }
            //3. if min == i then return;
            if(min == i) {
                return;
            }
            swap(i, min);

            i = min; //gigving
        }



    }
    public void insert(Student item){
        list.addLast(item);
        siftUp(list.size() - 1); // moveup
    }

    public Student extractMin(){
        Student min = list.getFirst();
        Student last = list.removeLast();
        if(list.size() > 0){
            list.set(last, 0); // last to up
            siftDown(0);
        }
        return min;
    }


}
