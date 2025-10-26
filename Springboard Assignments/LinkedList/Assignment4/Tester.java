package LinkedList.Assignment4;

import java.util.LinkedList;

class Queue {
    private LinkedList<String> queue;
    private int maxSize;

    public Queue(int maxSize) {
        this.maxSize = maxSize;
        this.queue = new LinkedList<>();
    }

    public LinkedList<String> getQueue() {
        return this.queue;
    }

    public boolean isFull() {
        return this.queue.size() == this.maxSize;
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public boolean enqueue(String data) {
        if (isFull()) {
            return false;
        }
        queue.addLast(data);
        return true;
    }

    public boolean dequeue() {
        if (isEmpty()) {
            return false;
        }
        queue.removeFirst();
        return true;
    }
}

class Tester {

    public static void main(String arga[]){
        Queue queue= new Queue(5);
        
        queue.enqueue("Emily");
        queue.enqueue("Lily");
        queue.enqueue("Rachel");
        queue.enqueue("Rose");
        
        queue.dequeue();
        queue.dequeue();
    
        System.out.println(queue.getQueue());
    }
}