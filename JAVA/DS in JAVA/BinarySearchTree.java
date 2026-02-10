import java.util.*;

class BinarySearchTree {
    private TreeSet<Integer> bst;

    BinarySearchTree() {
        bst = new TreeSet<>();
    }

    void insert(int value) {
        if (bst.add(value)) System.out.println(value + " Value added");
        else System.out.println(value + " Value already exists in Tree");
    }

    void preOrder() {
        System.out.println("Pre-Order Traversal : ");
        preOrderTrav(bst.iterator());
    }

    void preOrderTrav(Iterator<Integer> iterator) {
        if (iterator.hasNext()) {
            Integer val = iterator.next();
            System.out.println(val + " ");
            preOrderTrav(iterator);
        }
    }

    void inOrder() {
        System.out.println("In-Order Traversal");
        bst.stream().forEach(val -> System.out.println(val + " "));
    }

    void display() {
        System.out.println("Tree : " + bst);
    }

    void postOrder() {
        System.out.println("Pre-Order Traversal : ");
        List<Integer> list = new ArrayList<>();
        postOrderTrav(list, 0, list.size() - 1);
    }

    void postOrderTrav(List<Integer> list, int low, int high) {
        if (low > high) return;
        int mid = (low + high) / 2;
        postOrderTrav(list, low, mid - 1);
        postOrderTrav(list, mid + 1, high);
        System.out.println(list.get(mid) + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();
        System.out.println("\n1. Insert Element\t2. Inorder Traversal\t3. Preorder Traversal\n" +
                "4. Postorder Traversal\t5. Display Tree Elements\t6. Exit");
        while (true) {
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int value = sc.nextInt();
                    bst.insert(value);
                    break;
                case 2:
                    bst.inOrder();
                    break;
                case 3:
                    bst.preOrder();
                    break;
                case 4:
                    bst.postOrder();
                    break;
                case 5:
                    bst.display();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
