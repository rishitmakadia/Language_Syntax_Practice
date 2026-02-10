import java.util.*;

class Node {
    int data;
    NodeD next;

    Node(int d) {
        this.data = d;
        this.next = null;
    }
}

class SinglyLinkedList {
    private NodeD head;

    void insertBeg(int val) {
        NodeD newN = new NodeD(val);
        newN.next = head;
        head = newN;
    }

    void insertEnd(int val) {
        NodeD newN = new NodeD(val);
        if (head == null) head = newN;
        else {
            NodeD temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newN;
        }
    }

    void insertPos(int val, int pos) {
        NodeD newN = new NodeD(val);
        if (pos == 1) {
            newN.next = head;
            head = newN;
        } else {
            NodeD temp = head;
            for (int i = 0; i < pos - 1 && temp != null; i++) {
                temp = temp.next;
            }
            if (temp == null) {
                System.out.println("Position out of range");
                return;
            }
            newN.next = temp.next;
            temp.next = newN;
        }
    }

    void display() {
        if (head == null) {
            System.out.println("Linked List : Empty");
            return;
        }
        NodeD temp = head;
        System.out.println("Linked List: ");
        while (temp != null) {
            System.out.print(" " + temp.data);
            temp = temp.next;
        }
        System.out.println();
    }

    void deleteBeg() {
        if (head == null) {
            System.out.println("Linked List : Empty");
            return;
        }
        head = head.next;
    }

    void deleteEnd() {
        if (head == null) {
            System.out.println("Linked List : Empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        NodeD temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    void deletePos(int pos) {
        if (head == null) {
            System.out.println("Linked List : Empty");
            return;
        }
        if (pos == 1) {
            head = head.next;
            return;
        }
        NodeD temp = head;
        for (int i = 0; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null || temp.next == null) {
            System.out.println("Position out of range");
            return;
        }
        temp.next = temp.next.next;
    }

    void sort() {
        if (head == null || head.next == null) return;
        NodeD current, index;
        for (current = head; current.next != null; current = current.next) {
            for (index = current.next; index != null; index = index.next) {
                if (current.data <= index.data) {
                    int temp = current.data;
                    current.data = index.data;
                    index.data = temp;
                }
            }
        }
    }

    void reverse() {
        if (head == null || head.next == null) return;
        NodeD temp, curr, prev;
        prev = null;
        temp = head;
        while (temp != null) {
            curr = temp.next;
            temp.next = prev;
            prev = temp;
            temp = curr;
        }
        head = prev;
    }

    void concatenate(SinglyLinkedList s1) {
        if (head==null) {
            head=s1.head;
            return;
        }
        else{
            NodeD temp = head;
            while (temp.next != null){
                temp = temp.next;
            }
            temp.next = s1.head;
        }
    }
}

public class LLSim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList syl = new SinglyLinkedList();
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
                    syl.insertBeg(val1);
                    break;
                case 2:
                    System.out.print("Enter Value: ");
                    int val2 = sc.nextInt();
                    syl.insertEnd(val2);
                    break;
                case 3:
                    System.out.print("Enter Value: ");
                    int val3 = sc.nextInt();
                    System.out.print("Enter Position: ");
                    int pos1 = sc.nextInt();
                    syl.insertPos(val3, pos1);
                    break;
                case 4:
                    syl.deleteBeg();
                    break;
                case 5:
                    syl.deleteEnd();
                    break;
                case 6:
                    System.out.print("Enter Position: ");
                    int pos2 = sc.nextInt();
                    syl.deletePos(pos2);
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
