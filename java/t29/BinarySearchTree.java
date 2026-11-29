package t29;

public class BinarySearchTree {

    private TreeNode root;

    public void insert(int value) {

        root = insert(root, value);
    }

    private TreeNode insert(TreeNode node, int value) {

        if (node == null) {
            return new TreeNode(value);
        }

        if (value < node.value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }

        return node;
    }

    public int depth() {

        return depth(root);
    }

    private int depth(TreeNode node) {

        if (node == null) {
            return 0;
        }

        return 1 + Math.max(depth(node.left), depth(node.right));
    }
}