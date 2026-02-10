import java.util.Scanner;

class NodeT {
    int data;
    NodeT left, right;

    NodeT(int data) {
        this.data = data;
        left = right = null;
    }
}

class BinarySearchTreeC {
    private NodeT root;

    BinarySearchTreeC() {
        root = null;
    }

    void insert(int data) {
        root = insertRec(root, data);
        System.out.println(root + " added to BST");
    }

    NodeT insertRec(NodeT root, int value) {
        if (root == null) {
            root = new NodeT(value);
            return root;
        }
        if (value < root.data) root.left = insertRec(root.left, value);
        else if (value > root.data) root.right = insertRec(root.right, value);
        return root;
    }

    void inorder() {
        System.out.println("Inorder Traversal");
        inorderRec(root);
    }
    void inorderRec(NodeT root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }

    void postorder() {
        System.out.println("Postorder Traversal");
        postorderRec(root);
    }

    void postorderRec(NodeT root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.print(root.data + " ");
        }
    }

    void preorder() {
        System.out.println("Preorder Traversal");
        preorderRec(root);
    }

    void preorderRec(NodeT root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }
}

public class BST_c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinarySearchTreeC bst = new BinarySearchTreeC();
        System.out.println("\n1. Insert Element\t2. Inorder Traversal\n" +
                "3. Preorder Traversal\t4. Postorder Traversal\t5. Exit");
        while (true) {
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to insert: ");
                    int value = sc.nextInt();
                    bst.insert(value);
                    break;
                case 2:
                    bst.inorder();
                    break;
                case 3:
                    bst.preorder();
                    break;
                case 4:
                    bst.postorder();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

    }
}
