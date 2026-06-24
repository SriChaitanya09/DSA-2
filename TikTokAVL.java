class Node {
    int key;
    int height;
    boolean deleted;

    Node left, right;

    Node(int key) {
        this.key = key;
        this.height = 1;
        this.deleted = false;
    }
}

public class TikTokAVL {

    Node root;

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int getBalance(Node n) {
        return (n == null) ? 0 :
                height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int key) {

        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        node.height = 1 + Math.max(
                height(node.left),
                height(node.right));

        int balance = getBalance(node);

        if (balance > 1 &&
                key < node.left.key)
            return rightRotate(node);

        if (balance < -1 &&
                key > node.right.key)
            return leftRotate(node);

        if (balance > 1 &&
                key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 &&
                key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    Node search(Node node, int key) {

        if (node == null || node.key == key)
            return node;

        if (key < node.key)
            return search(node.left, key);

        return search(node.right, key);
    }

    void lazyDelete(int key) {

        Node node = search(root, key);

        if (node != null)
            node.deleted = true;
    }

    void inorder(Node node) {

        if (node == null)
            return;

        inorder(node.left);

        if (!node.deleted)
            System.out.print(node.key + " ");

        inorder(node.right);
    }

    public static void main(String[] args) {

        TikTokAVL tree = new TikTokAVL();

        tree.root = tree.insert(tree.root, 101);
        tree.root = tree.insert(tree.root, 102);
        tree.root = tree.insert(tree.root, 103);
        tree.root = tree.insert(tree.root, 104);
        tree.root = tree.insert(tree.root, 105);

        tree.lazyDelete(102);
        tree.lazyDelete(104);

        System.out.println("Feed Posts:");

        tree.inorder(tree.root);
    }
}