public class Node {
    private int key;
    private int count;
    private Node left;
    private Node right;

    public Node(int key) {
        this.key = key;
        this.count = 1;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public Node getLeft() {
        return this.left;
    }

    public Node getRight() {
        return this.right;
    }

    public int getCount() {
        return this.count;
    }

    public boolean isLeaf() {
        return (this.left == null) && (this.right == null);
    }
}
