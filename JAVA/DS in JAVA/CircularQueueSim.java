import java.util.*;

class circularQueue {
    private int front, rear, size;
    private int[] cqArr;

    public circularQueue(int size) {
        this.size = size;
        cqArr = new int[size];
        front = rear = -1;
    }

    void insert(int val) {
        if ((rear + 1) % size == front) {
            System.out.println("Circular Queue Overflow");
        } else {
            if (front == -1) front = 0;
            rear = (rear + 1) % size;
            cqArr[rear] = val;
        }
    }

    void delete() {
        if (front == -1) System.out.println("Circular Queue Underflow");
        else {
            if (front == rear) front = rear = -1;
            else front = (front + 1) % size;
        }
    }

    void display(){
        if (front == -1) System.out.println("Circular Queue Empty");
        else {
            System.out.print("Circular Queue Elements: ");
            for (int i = front; ; i = (i + 1) % size) {
                System.out.print(cqArr[i] + " ");
                if (i == rear) break;
            }
            System.out.println();
        }
    }
}

public class CircularQueueSim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ele, opt, size;
        System.out.println("Enter Size of Queue Array: ");
        size = sc.nextInt();
        circularQueue cq1= new circularQueue(size);
        System.out.println("1. Insertion\t2. Deletion\t3. Display\t4. Exit");
        while(true) {
            System.out.print("Select Option: ");
            opt = sc.nextInt();
            switch (opt) {
                case 1:
                    System.out.println("Enter Element : ");
                    ele = sc.nextInt();
                    cq1.insert(ele);
                    break;
                case 2:
                    cq1.delete();
                    break;
                case 3:
                    cq1.display();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid Option");
                    break;
            }
        }
    }
}
