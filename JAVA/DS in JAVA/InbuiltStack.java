import java.util.Scanner;
import java.util.Stack;

public class InbuiltStack {
    public static void main(String[] args) {
        Stack<Integer> stk = new Stack<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Push\t2. Pop\t3. Display\t4. Peek\t5. Exit");
        while (true) {
            System.out.print("Select Option: ");
            int opt = sc.nextInt();
            switch (opt) {
                case 1:
                    System.out.println("Enter Element : ");
                    int ele = sc.nextInt();
                    stk.push(ele);
                    break;
                case 2:
                    if (stk.isEmpty()) {
                        System.out.println("Stack Underflow");
                    } else {
                        stk.pop();
                    }
                    break;
                case 3:
                    if (stk.isEmpty()) {
                        System.out.println("Stack Underflow");
                    } else {
                        System.out.println("Stack Elements : " + stk);
                    }
                    break;
                case 4:
                    if (stk.isEmpty()) {
                        System.out.println("Stack Underflow");
                    } else {
                        System.out.println("Top Element : " + stk.peek());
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
