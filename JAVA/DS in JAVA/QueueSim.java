import java.util.*;

class QueueS{
    private int front, rear, size;
    private int queueArr[];
    QueueS(int size){
        this.size=size;
        queueArr = new int[size];
        front = 0;
        rear = -1;
    }
    void insert(int val){
        if(rear == size-1) System.out.println("Queue Overflow");
        else queueArr[++rear]=val;;
    }

    void deletion(){
        if (front>rear) System.out.println("Queue Underflow");
        else System.out.println("Deleted : "+ queueArr[front++]);;
    }

    void display(){
//        if(rear == size-1) System.out.println("Queue Overflow");
//        else {
            System.out.print("Queue : ");
            for (int i = front ; i<=rear; i++){
                System.out.print(" "+queueArr[i]);
            }
            System.out.println();
//        }
    }
}
public class QueueSim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ele, opt, size;
        System.out.println("Enter Size of Queue Array: ");
        size = sc.nextInt();
        QueueS qu1= new QueueS(size);
        System.out.println("1. Insertion\t2. Deletion\t3. Display\t4. Exit");
        while(true) {
            System.out.print("Select Option: ");
            opt = sc.nextInt();
            switch (opt) {
                case 1:
                    System.out.println("Enter Element : ");
                    ele = sc.nextInt();
                    qu1.insert(ele);
                    break;
                case 2:
                    qu1.deletion();
                    break;
                case 3:
                    qu1.display();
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
