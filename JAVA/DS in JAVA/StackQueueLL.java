import java.util.*;
import java.util.LinkedList;

class sqLL {
    private LinkedList<Integer> stack;
    private LinkedList<Integer> queue;

    sqLL() {
        stack = new LinkedList<>();
        queue = new LinkedList<>();
    }

    void push(int val) {
        stack.addLast(val);
    }

    void pop() {
        if (stack.isEmpty()) System.out.println("Linked List (Stack): Empty");
        else {
            int rem1 = stack.removeFirst();
        }
    }

    void displayStack() {
        if (stack.isEmpty()) System.out.println("Linked List (Stack): Empty");
        else {
            System.out.println("Stack : " + stack);
        }
    }

    void enque(int val) {
        queue.addLast(val);
    }

    void deque() {
        if (stack.isEmpty()) System.out.println("Linked List (Queue): Empty");
        else {
            int rem2 = queue.removeFirst();
        }

    }

    void displayQueue() {
        if (stack.isEmpty()) System.out.println("Linked List (Queue): Empty");
        else {
            System.out.println("Stack : " + stack);
        }
    }

}

public class StackQueueLL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sqLL name = new sqLL();
        System.out.println("1. Push (Stack)\t2. Pop (Stack)\t3. Display (Stack)\n" +
                "4. Enque (Queue)\t5. Deque (Queue)\t6. Display (Queue)\n" +
                "7. Exit");
        while (true) {
            System.out.print("Select Option: ");
            int opt = sc.nextInt();
            switch (opt){
                case 1:
                    System.out.print("Enter value to push: ");
                    name.push(sc.nextInt());
                    break;
                case 2:
                    name.pop();
                    break;
                case 3:
                    name.displayStack();
                    break;
                case 4:
                    System.out.print("Enter value to push: ");
                    name.enque(sc.nextInt());
                    break;
                case 5:
                    name.deque();
                    break;
                case 6:
                    name.displayQueue();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid Option");
                    break;
            }
        }
    }
}
