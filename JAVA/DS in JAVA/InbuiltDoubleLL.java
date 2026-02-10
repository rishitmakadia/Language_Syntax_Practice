import java.util.*;
import java.util.LinkedList;

public class InbuiltDoubleLL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> ll4 = new LinkedList<>();
        System.out.println("1. Insert at Beginning\t2. Insert at End\t3. Insert at Position\n" +
                "4. Delete from Beginning\t5. Delete from End\t6. Delete from Position\n" +
                "7. Display\t8. Exit");
        while (true) {
            System.out.print("Select Option: ");
            int opt = sc.nextInt();
            switch (opt) {
                case 1:
                    System.out.print("Enter Value: ");
                    int val1 = sc.nextInt();
                    ll4.addFirst(val1);
                    break;
                case 2:
                    System.out.print("Enter Value: ");
                    int val2 = sc.nextInt();
                    ll4.addLast(val2);
                    break;
                case 3:
                    System.out.print("Enter Value: ");
                    int val3 = sc.nextInt();
                    System.out.print("Enter Position: ");
                    int pos1 = sc.nextInt();
                    if (pos1 < 1 || pos1 > ll4.size()+1) System.out.println("Invalid Position");
                    else ll4.add(pos1-1, val3);
                    break;
                case 4:
                    if (ll4.isEmpty()){
                        System.out.println("Linked List : Empty");
                    }
                    else{
                        int r1=ll4.removeFirst();
                    }
                    break;
                case 5:
                    if (ll4.isEmpty()){
                        System.out.println("Linked List : Empty");
                    }
                    else{
                        int r1=ll4.removeLast();
                    }
                    break;
                case 6:
                    System.out.print("Enter Position: ");
                    int pos2 = sc.nextInt();
                    if (pos2 < 1 || pos2 > ll4.size()+1) System.out.println("Invalid Position");
                    else ll4.remove(pos2-1);
                    break;
                case 7:
                    System.out.print("Double Linked List : "+ ll4);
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
