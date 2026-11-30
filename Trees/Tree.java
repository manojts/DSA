public class Tree{
    private int data;
    private Tree left;
    private Tree right;

    public Tree(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public static Tree buildTree(){
        return buildTree(1);
    }

    private static Tree buildTree(int value){
        if(value > 15){
            return null;
        }

        Tree node = new Tree(value);
        node.left = buildTree(value * 2);
        node.right = buildTree(value * 2 + 1);
        return node;
    }

    public static void preorder(Tree node){
        if(node == null){
            return;
        }

        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public static void inorder(Tree node){
        if(node == null){
            return;
        }

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public static void postorder(Tree node){
        if(node == null){
            return;
        }

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    public static void main(String[] args){
        Tree root = buildTree();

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

    public Tree getLeft(){
        return left;
    }

    public Tree getRight(){
        return right;
    }
}
