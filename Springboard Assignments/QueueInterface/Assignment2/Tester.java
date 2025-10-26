package QueueInterface.Assignment2;

import java.util.ArrayDeque;
import java.util.Deque;

class Tester {

    public static Deque<Character> updateStack(Deque<Character> inputStack) {
        // Create a temporary Deque to hold the bottom three elements
        Deque<Character> tempQueue = new ArrayDeque<>();

        // Move the bottom three elements from the stack to the temporary queue.
        // Adding to the front of the tempQueue preserves their original order.
        for (int i = 0; i < 3; i++) {
            if (!inputStack.isEmpty()) {
                tempQueue.addFirst(inputStack.removeLast());
            }
        }

        // Move the elements from the temporary queue back to the top of the input stack.
        // Removing from the back of the tempQueue and pushing ensures the order is maintained.
        while (!tempQueue.isEmpty()) {
            inputStack.push(tempQueue.removeLast());
        }
        
        return inputStack;
    }
    
    public static void main(String[] args) {
        
        Deque<Character> inputStack = new ArrayDeque<Character>();
        inputStack.push('E');
        inputStack.push('D');
        inputStack.push('C');
        inputStack.push('B');
        inputStack.push('A');
        
        Deque<Character> resultStack = updateStack(inputStack);
        
        System.out.println("The alphabets in updated stack are:");
        for(Character alphabet: resultStack)
            System.out.println(alphabet);
    }
}