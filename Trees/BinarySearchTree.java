public class BinarySearchTree{
    int data;
    BinarySearchTree left;
    BinarySearchTree right;

    public BinarySearchTree(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
    public static BinarySearchTree buildTree(BinarySearchTree root, int data){
        if(root == null){
            return new BinarySearchTree(data);
        }
        if(data < root.data){
            root.left = buildTree(root.left, data);
        }
        else{
            root.right = buildTree(root.right, data);
        }
        return root;

    }

    public static void preorder(BinarySearchTree node){
        if(node == null){
            return;
        }

        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public static void inorder(BinarySearchTree node){
        if(node == null){
            return;
        }

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public static void postorder(BinarySearchTree node){
        if(node == null){
            return;
        }

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }
    public static void main(String args[]){
        BinarySearchTree root = new BinarySearchTree(50);

        int[] input = { 30, 70, 20, 40, 60, 80, 35, 45};

        for (int val : input) {
            root = buildTree(root, val);
        }
        
        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();

        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();

        System.out.print("Postorder: ");
        postorder(root);
        System.out.println();
        
    }
}