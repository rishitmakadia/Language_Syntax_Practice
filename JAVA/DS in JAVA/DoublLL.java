import java.util.*;

class NodeD {
    int data;
    NodeD next, prev;

    NodeD(int val) {
        this.data = val;
        this.next = null;
        this.prev = null;
    }
}

class dLL {
    private NodeD head;

    void insertAtBeg(int val) {
        NodeD newN = new NodeD(val);
        if (head != null) {
            newN.next = head;
            head.prev = newN;
        }
        head = newN;
    }

    void insertAtEnd(int val) {
        NodeD newN = new NodeD(val);
        if (head == null) {
            head = newN;
        } else {
            NodeD temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newN;
            newN.prev = temp;
        }
    }

    void insertAtPos(int val, int pos) {
        NodeD newN = new NodeD(val);
        if (pos == 1) {
            insertAtBeg(val);
        }
        NodeD temp = head;
        for (int i = 0; i < pos - 2 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Position out of range");
            return;
        }
        newN.next = temp.next;
        if (temp.next != null) {
            temp.next.prev = newN;
        }
        temp.next = newN;
        newN.prev = temp;
    }

    void deleteAtBeg() {
        if (head == null) {
            System.out.println("Linked List : Empty");
            return;
        }
        head = head.next;
        if (head != null) {
            head.prev = null;
        }
    }

    void deleteAtEnd() {
        if (head == null) {
            System.out.println("Linked List : Empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        NodeD temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.prev.next = null;
    }

    void deleteAtPos(int pos) {
        if (head == null) {
            System.out.println("Linked List : Empty");
            return;
        }
        if (pos == 1) {
            deleteAtBeg();
            return;
        }
        NodeD temp = head;
        for (int i = 0; i < pos - 2 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Position out of range");
            return;
        }
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
    }
    void display(){
        if (head == null) {
            System.out.println("Linked List : Empty");
            return;
        }
        NodeD temp = head;
        System.out.print("Double Linked List : ");
        while (temp!= null){
            System.out.print(" "+temp.data);
            temp = temp.next;
        }
        System.out.println();
    }
}

public class DoublLL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        dLL syl = new dLL();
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
                    syl.insertAtBeg(val1);
                    break;
                case 2:
                    System.out.print("Enter Value: ");
                    int val2 = sc.nextInt();
                    syl.insertAtEnd(val2);
                    break;
                case 3:
                    System.out.print("Enter Value: ");
                    int val3 = sc.nextInt();
                    System.out.print("Enter Position: ");
                    int pos1 = sc.nextInt();
                    syl.insertAtPos(val3, pos1);
                    break;
                case 4:
                    syl.deleteAtBeg();
                    break;
                case 5:
                    syl.deleteAtEnd();
                    break;
                case 6:
                    System.out.print("Enter Position: ");
                    int pos2 = sc.nextInt();
                    syl.deleteAtPos(pos2);
                    break;
                case 7:
                    syl.display();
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
