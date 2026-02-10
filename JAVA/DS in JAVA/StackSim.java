import java.sql.SQLOutput;
import java.util.*;

class Stack{
    private int maxSize;
    private int[] stack;
    private int top=-1;

    Stack(int n){
        this.maxSize=n;
        stack = new int[maxSize];
    }

    void push (int ele){
        if (top == maxSize-1){
            System.out.println("Stack Overflow");
        }
        else{
            stack[++top]=ele;
        }
    }

    void pop() {
        if (top < 0) System.out.println("Stack Underflow");
        else top--;
    }

    void display(){
        System.out.println("Stack Elements :");
        for (int i=top; i>=0; i--){
            System.out.print(" "+ stack[i]);
        }
        System.out.println();
    }
}

public class StackSim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ele, opt, size;
        System.out.println("Enter Size of Stack Array: ");
        size = sc.nextInt();
        Stack sa1= new Stack(size);
        System.out.println("1. Push\t2. Pop\t3. Display\t4. Exit");
        while(true){
            System.out.print("Select Option: ");
            opt = sc.nextInt();
            switch (opt){
                case 1:
                    System.out.println("Enter Element : ");
                    ele=sc.nextInt();
                    sa1.push(ele);
                    break;
                case 2:
                    sa1.pop();
                    break;
                case 3:
                    sa1.display();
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
