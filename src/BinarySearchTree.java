
public class BinarySearchTree {

    // Node of the Binary Search Tree
    private static class Node {

        int quantity;
        int count;

        Node left;
        Node right;

        Node(int quantity) {

            this.quantity = quantity;
            this.count = 1;

            left = null;
            right = null;
        }
    }

    private Node root;

    // Insert a Quantity into the BST
    public void insert(int quantity) {

        root = insertNode(root, quantity);
    }

    private Node insertNode(Node current, int quantity) {

        if (current == null) {

            return new Node(quantity);
        }

        if (quantity < current.quantity) {

            current.left =
                    insertNode(current.left, quantity);

        } else if (quantity > current.quantity) {

            current.right =
                    insertNode(current.right, quantity);

        } else {

            // Count duplicate Quantity values
            current.count++;
        }

        return current;
    }

    // Search for a Quantity
    public int search(int target) {

        Node current = root;

        while (current != null) {

            if (target == current.quantity) {

                return current.count;

            } else if (target < current.quantity) {

                current = current.left;

            } else {

                current = current.right;
            }
        }

        return 0;
    }
}
