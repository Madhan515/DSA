package D13T;


import java.util.Stack;

public class ImplementaQueueUsingTwoStacks {

    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>();

    static void enqueue(int x) {
        s1.push(x);
    }

    static int dequeue() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty())
                s2.push(s1.pop());
        }

        return s2.isEmpty() ? -1 : s2.pop();
    }

    static int peek() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty())
                s2.push(s1.pop());
        }

        return s2.isEmpty() ? -1 : s2.peek();
    }

    static boolean isEmpty() {
        return s1.isEmpty() && s2.isEmpty();
    }

    public static void main(String[] args) {

        enqueue(10);
        enqueue(20);
        enqueue(30);

        System.out.println("Dequeued = " + dequeue());
        System.out.println("Front = " + peek());

        System.out.println("Is Empty = " + isEmpty());
    }
}