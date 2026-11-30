public class BinaryTree{
    private int data;
    private BinaryTree left;
    private BinaryTree right;

    public BinaryTree(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public static BinaryTree buildBinaryTree(){
        return buildBinaryTree(1);
    }

    private static BinaryTree buildBinaryTree(int value){
        if(value > 15){
            return null;
        }

        BinaryTree node = new BinaryTree(value);
        node.left = buildBinaryTree(value * 2);
        node.right = buildBinaryTree(value * 2 + 1);
        return node;
    }

    public static void preorder(BinaryTree node){
        if(node == null){
            return;
        }

        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public static void inorder(BinaryTree node){
        if(node == null){
            return;
        }

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public static void postorder(BinaryTree node){
        if(node == null){
            return;
        }

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    public static void main(String[] args){
        BinaryTree root = buildBinaryTree();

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

    public int getData(){
        return data;
    }

    public BinaryTree getLeft(){
        return left;
    }

    public BinaryTree getRight(){
        return right;
    }
}
