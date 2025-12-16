import java.util.Scanner;

class Node {
    int data;
    Node left;
    Node right;
    public Node(int data) {
        this.data = data;
        left = right = null;
    }
}
class BinarySearchTreeManager {
    Node root;
    public BinarySearchTreeManager() {
        root = null;
    }
    public void insert(int data) {
        root = insertRec(root, data);
        System.out.println(data + " inserted successfully!");
    }
    public Node insertRec(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }
    public void search(int key) {
        boolean found = searchRec(root, key);
        if (found) {
            System.out.println(key + " found!");
        } else System.out.println(key + " not found!");
    }
    public boolean searchRec(Node root, int key) {
        if (root == null) return false;
        if (key == root.data) return true;
        if (key < root.data) return searchRec(root.left, key);
        else return searchRec(root.right, key);
    }
    public void inorderDisplay() {
        if (root == null) {
            System.out.println("Tree is Empty!");
            return;
        }
        inorderDisplayRec(root);
        System.out.println();
    }
    public void inorderDisplayRec(Node root) {
        if (root != null) {
            inorderDisplayRec(root.left);
            System.out.print(root.data + " ");
            inorderDisplayRec(root.right);
        }
    }
    public void preorderDisplay() {
        if (root == null) {
            System.out.println("Tree is Empty!");
            return;
        }
        preorderDisplayRec(root);
        System.out.println();
    }
    public void preorderDisplayRec(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorderDisplayRec(root.left);
            preorderDisplayRec(root.right);
        }
    }
    public void postorderDisplay () {
        if (root == null) {
            System.out.println("Tree is Empty!");
            return;
        }
        postorderDisplayRec(root);
        System.out.println();
    }
    public void postorderDisplayRec(Node root) {
        if (root != null) {
            postorderDisplayRec(root.left);
            postorderDisplayRec(root.right);
            System.out.print(root.data + " ");
        }
    }
    public void delete(int key) {
        boolean found = searchRec(root, key);
        if (found) {
            root = deleteRec(root, key);
            System.out.println(key + " deleted successfully!");
        }
        else System.out.println(key + " not exist!");
    }
    public Node deleteRec(Node root, int key) {
        if (root == null) return null;
        if (key < root.data) root.left = deleteRec(root.left, key);
        else if (key > root.data) root.right = deleteRec(root.right, key);
        else {
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;
            root.data = minValueRec(root.right);
            root.right = deleteRec(root.right, root.data);
        }
        return root;
    }
    public int minValue() {
        if (root == null) {
            return -1;
        }
        return minValueRec(root);
    }
    public int minValueRec(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.data;
    }
    public int maxValue() {
        if (root == null) {
            return -1;
        }
        return maxValueRec(root);
    }
    public int maxValueRec(Node root) {
        while (root.right != null){
            root = root.right;
        }
        return root.data;
    }
}
public class BinarySearchTree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BinarySearchTreeManager bst = new BinarySearchTreeManager();
        while (true) {
            System.out.println("1. Insert Data");
            System.out.println("2. Search Data");
            System.out.println("3. Display Tree");
            System.out.println("4. Delete Data");
            System.out.println("5. Min and Max Values");
            System.out.println("6. Exit");
            System.out.print("Enter Your Choice: ");
            int choice = scanner.nextInt();
            if (choice == 1) {
                System.out.print("Enter Data: ");
                int data = scanner.nextInt();
                bst.insert(data);
            } else if (choice == 2) {
                System.out.print("Enter Key: ");
                int key = scanner.nextInt();
                bst.search(key);
            } else if (choice == 3) {
                System.out.println("1. PreOrder");
                System.out.println("2. PostOrder");
                System.out.println("3. Inorder");
                int choice2 = scanner.nextInt();
                if (choice2 == 1) {
                    bst.preorderDisplay();
                } else if (choice2 == 2) {
                    bst.postorderDisplay();
                } else if (choice2 == 3) {
                    bst.inorderDisplay();
                } else System.out.println("Error! Enter Valid Input!");
            } else if (choice == 4) {
                System.out.print("Enter Key: ");
                int key = scanner.nextInt();
                bst.delete(key);
            } else if (choice == 5) {
                System.out.println("Minimum Value: " + bst.minValue());
                System.out.println("Maximum Value: " + bst.maxValue());
            }
            else if (choice == 6) {
                System.out.println("Exiting programme...");
                break;
            } else System.out.println("Error! Enter Valid Input!");
        }
    }
}
