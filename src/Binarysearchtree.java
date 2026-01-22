class BST {

    class Node {
        int data;
        Node left, right;
        Node(int d) { data = d; }
    }

    Node root;

    Node insert(Node r, int v) {
        if (r == null) return new Node(v);
        if (v < r.data) r.left = insert(r.left, v);
        else r.right = insert(r.right, v);
        return r;
    }

    void inorder(Node r) {
        if (r != null) {
            inorder(r.left);
            System.out.print(r.data + " ");
            inorder(r.right);
        }
    }

    void preorder(Node r) {
        if (r != null) {
            System.out.print(r.data + " ");
            preorder(r.left);
            preorder(r.right);
        }
    }

    void postorder(Node r) {
        if (r != null) {
            postorder(r.left);
            postorder(r.right);
            System.out.print(r.data + " ");
        }
    }

    boolean search(Node r, int x) {
        if (r == null) return false;
        if (r.data == x) return true;
        return x < r.data ? search(r.left, x) : search(r.right, x);
    }

    int min(Node r) {
        while (r.left != null) r = r.left;
        return r.data;
    }

    int max(Node r) {
        while (r.right != null) r = r.right;
        return r.data;
    }

    int countNodes(Node r) {
        if (r == null) return 0;
        return 1 + countNodes(r.left) + countNodes(r.right);
    }

    int countLeaves(Node r) {
        if (r == null) return 0;
        if (r.left == null && r.right == null) return 1;
        return countLeaves(r.left) + countLeaves(r.right);
    }

    int height(Node r) {
        if (r == null) return -1;
        return 1 + Math.max(height(r.left), height(r.right));
    }

    public static void main(String[] args) {
        BST t = new BST();

        int[] vals = {50,30,70,20,40,60,80};
        for (int x : vals)
            t.root = t.insert(t.root, x);

        t.inorder(t.root);
        System.out.println();
        t.preorder(t.root);
        System.out.println();
        t.postorder(t.root);
        System.out.println();

        System.out.println(t.search(t.root, 60));
        System.out.println("Min: " + t.min(t.root));
        System.out.println("Max: " + t.max(t.root));
        System.out.println("Nodes: " + t.countNodes(t.root));
        System.out.println("Leaves: " + t.countLeaves(t.root));
        System.out.println("Height: " + t.height(t.root));
    }
}
