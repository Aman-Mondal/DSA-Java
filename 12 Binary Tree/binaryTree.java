public class binaryTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;

        // Build tree using preorder traversal give -1 is null
        public Node buildTree(int[] nodes) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }

        // Inorder Traversal
        public void inodr(Node root) {
            if (root == null) {
                return;
            }
            inodr(root.left);
            System.out.print(root.data+" ");
            inodr(root.right);
        }

        // Preorder Traversal
        public void preodr(Node root) {
            if (root == null) {
                return;
            }
            System.out.print(root.data+" ");
            preodr(root.left);
            preodr(root.right);
        }

        // Postorder Traversal
        public void postodr(Node root) {
            if (root == null) {
                return;
            }
            postodr(root.left);
            postodr(root.right);
            System.out.print(root.data+" ");
        }

        // height of tree
        public int height(Node root) {
            if(root == null) {
                return 0;
            }
            int lht = height(root.left);
            int rht = height(root.right);
            return Math.max(lht, rht)+1;
        }
    }

    public static void main(String[] args) {
        int[] nodes = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        tree.preodr(root);
        System.out.println();
        tree.inodr(root);
        System.out.println();
        tree.postodr(root);
        System.out.println();
        System.out.println(tree.height(root));
    }
}