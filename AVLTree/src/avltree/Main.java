package avltree;

public class Main {
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();
        int[] data = {10, 20, 30, 40, 50, 25};
        for (int x : data) {
            tree.insert(x);
        }

        System.out.print("Inorder ban dau: ");
        tree.inorder();
        
        // Search
        System.out.println("Tim 25: " + tree.search(25)); // true
        System.out.println("Tim 99: " + tree.search(99)); // false

        // Delete
        tree.delete(40);
        System.out.print("Sau khi xoa 40: ");
        tree.inorder();
    }
}
