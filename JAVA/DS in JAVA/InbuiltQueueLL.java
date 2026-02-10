import java.util.*;
//import java.util.Queue;

public class InbuiltQueueLL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> que = new LinkedList<>();
        System.out.println("1. Enqueue\t2. Dequeue\t3. Display\t4. Peek\t5. Exit");
        while (true) {
            System.out.print("Select Option: ");
            int opt = sc.nextInt();
            switch (opt) {
                case 1:
                    System.out.println("Enter Element : ");
                    int ele = sc.nextInt();
                    que.add(ele);
                    break;
                case 2:
                    if (que.isEmpty()) {
                        System.out.println("Stack Underflow");
                    } else {
                        que.poll();
                    }
                    break;
                case 3:
                    System.out.println("Stack Elements : " + que);
                    break;
                case 4:
                    if (que.isEmpty()) {
                        System.out.println("Stack Underflow");
                    } else {
                        System.out.println("Top Element : " + que.peek());
                    }
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid Option");
                    break;
            }
        }
    }
}
