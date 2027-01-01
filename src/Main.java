public class Main {
    public static void main(String[] args) {
        testStack();
        testQueue();
        testHeap();
    }
    static void testStack() {
        System.out.println("=== MyStack ===");
        MyStack stack = new MyStack();
        stack.push(new Student("Aliya", 19, 3.8));
        stack.push(new Student("Dias", 20, 2.9));
        stack.push(new Student("Timur", 18, 3.4));

        System.out.println("peek: " + stack.peek());
        System.out.println("size: " + stack.size());
        while (!stack.isEmpty()) {
            System.out.println("pop: " + stack.pop());
        }
    }

    static void testQueue() {
        System.out.println("=== MyQueue ===");
        MyQueue q = new MyQueue();
        q.enqueue(new Student("oriko", 18, 4.0));
        q.enqueue(new Student("Armashok", 18, 8.0));
        q.enqueue(new Student("dias", 18, 3.0));
        q.enqueue(new Student("asduag", 18, 0.0));

        System.out.println("peek: " + q.peek());
        System.out.println("size: " + q.size());
        while(!q.isEmpty()){
            System.out.println("dequeue: " + q.dequeue());
        }
    }

    static void testHeap(){
        System.out.println("=== MyHeap ===");
        MyMinHeap mh = new MyMinHeap();
        mh.insert(new Student("Oriko", 18, 4.0));
        mh.insert(new Student("Koke", 18, 7.0));
        mh.insert(new Student("Jake", 18, 1.0));
        mh.insert(new Student("Bake", 18, 0.0));
        System.out.println("min: " + mh.getMin());
        System.out.println("size: " + mh.size());

        while(!mh.isEmpty()){
            System.out.println("extractMin: " + mh.extractMin());
        }

    }



}