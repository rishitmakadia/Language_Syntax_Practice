import java.util.Scanner;
import java.util.LinkedList;

public class InbuiltLL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> sll = new LinkedList<>();
        System.out.println("1. Insert at Beginning\t2. Insert at End\t3. Insert at Position\n" +
                "4. Delete from Beginning\t5. Delete from End\t6. Delete from Position\n" +
                "7. Display\t8. Exit");
        while (true){
            System.out.print("Select Option: ");
            int opt = sc.nextInt();
            switch (opt) {
                case 1:
                    System.out.print("Enter Value: ");
                    int val1 = sc.nextInt();
                    sll.addFirst(val1);
                    break;
                case 2:
                    System.out.print("Enter Value: ");
                    int val2 = sc.nextInt();
                    sll.addLast(val2);
                    break;
                case 3:
                    System.out.print("Enter Value: ");
                    int val3 = sc.nextInt();
                    System.out.print("Enter Position: ");
                    int pos1 = sc.nextInt();
                    if (pos1 < 1 || pos1 > sll.size() + 1) {
                        System.out.println("Invalid position!");
                    } else {
                        sll.add(pos1 - 1, val3);  // Insertion at specific position
                    }
                    break;
                case 4:
                    if (sll.isEmpty()){
                        System.out.println("Linked List : Empty");
                    }
                    else{
                        int r1=sll.removeFirst();
                    }
                    break;
                case 5:
                    if (sll.isEmpty()){
                        System.out.println("Linked List : Empty");
                    }
                    else{
                        int r2=sll.removeLast();
                    }
                    break;
                case 6:
                    System.out.print("Enter Position: ");
                    int pos2 = sc.nextInt();
                    if (sll.isEmpty()){
                        System.out.println("Linked List : Empty");
                    }
                    else{
                        if(pos2<1 || pos2>sll.size()){
                            System.out.println("Invalid position!");
                        }
                        else {
                            int r3= sll.remove(pos2-1);
                        }
                    }
                    break;
                case 7:
                    System.out.println("Linked List : "+sll);
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Incorrect Option");
                    break;
            }
        }
    }
}
