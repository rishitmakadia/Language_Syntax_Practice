import java.util.*;
import java.util.Collection;
import java.util.LinkedList;


public class SortRevConcat {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        LinkedList<Integer> ll1 = new LinkedList<>();
        LinkedList<Integer> ll2 = new LinkedList<>();
        System.out.println("1. Insert into L1\t2. Insert into L2\t3. Sort LL\n" +
                "4. Reverse LL\t5. Concatenate LL\t6. Display L1\n" +
                "7. Display L2\t8. Exit");
        while(true){
            System.out.print("Select Option: ");
            int opt = sc.nextInt();
            switch (opt){
                case 1:
                    System.out.print("Enter Value: ");
                    int val1 = sc.nextInt();
                    ll1.addFirst(val1);
                    break;
                case 2:
                    System.out.print("Enter Value: ");
                    int val2 = sc.nextInt();
                    ll2.addFirst(val2);
                    break;
                case 3:
                    if (ll1.isEmpty()) System.out.println("Linked List : Empty");
                    else{
                        Collections.sort(ll1);
                        System.out.println("Sorted LL : "+ll1);
                    }
                    break;
                case 4:
                    if (ll1.isEmpty()) System.out.println("Linked List : Empty");
                    else{
                        Collections.reverse(ll1);
                        System.out.println("Reversed LL : "+ll1);
                    }
                    break;
                case 5:
                    ll1.addAll(ll2);
                    System.out.println("Concatenated LL : "+ ll1);
                    break;
                case 6:
                    System.out.println("Linked List 1 : "+ll1);
                    break;
                case 7:
                    System.out.println("Linked List 2 : "+ll1);
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Invalid Option");
                    break;
            }
        }
    }
}

