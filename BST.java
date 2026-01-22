import java.util.*;

class BST {

    class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }

    Node root;

    // Insert node
    Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data)
            root.left = insert(root.left, data);
        else
            root.right = insert(root.right, data);
        return root;
    }

    // Inorder traversal
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Preorder traversal
    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Postorder traversal
    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    // Search node
    boolean search(Node root, int key) {
        if (root == null) return false;
        if (root.data == key) return true;
        return key < root.data ? search(root.left, key) : search(root.right, key);
    }

    // Find minimum node
    Node findMin(Node root) {
        while (root.left != null) root = root.left;
        return root;
    }

    // Find maximum node
    Node findMax(Node root) {
        while (root.right != null) root = root.right;
        return root;
    }

    // Delete node
    Node delete(Node root, int key) {
        if (root == null) return null;
        if (key < root.data) root.left = delete(root.left, key);
        else if (key > root.data) root.right = delete(root.right, key);
        else {
            // Node with only one child or no child
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;

            // Node with two children: get inorder successor
            root.data = findMin(root.right).data;
            root.right = delete(root.right, root.data);
        }
        return root;
    }

    // Count total nodes
    int countNodes(Node root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    // Count leaf nodes
    int countLeafNodes(Node root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 1;
        return countLeafNodes(root.left) + countLeafNodes(root.right);
    }

    // Calculate tree height
    int height(Node root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public static void main(String[] args) {
        BST tree = new BST();

        // Insert elements
        int[] elements = {50, 30, 70, 20, 40, 60, 80};
        for (int el : elements) {
            tree.root = tree.insert(tree.root, el);
        }

        // Traversals
        System.out.print("Inorder traversal: ");
        tree.inorder(tree.root);
        System.out.println();

        System.out.print("Preorder traversal: ");
        tree.preorder(tree.root);
        System.out.println();

        System.out.print("Postorder traversal: ");
        tree.postorder(tree.root);
        System.out.println();

        // Search
        int key = 60;
        System.out.println("Search " + key + ": " + (tree.search(tree.root, key) ? "Found" : "Not Found"));

        // Delete node
        tree.root = tree.delete(tree.root, 80);
        System.out.print("Inorder after deleting 80: ");
        tree.inorder(tree.root);
        System.out.println();

        // Find min and max
        System.out.println("Minimum value: " + tree.findMin(tree.root).data);
        System.out.println("Maximum value: " + tree.findMax(tree.root).data);

        // Count nodes
        System.out.println("Total nodes: " + tree.countNodes(tree.root));
        System.out.println("Leaf nodes: " + tree.countLeafNodes(tree.root));

        // Tree height
        System.out.println("Tree height: " + tree.height(tree.root));
    }
}
