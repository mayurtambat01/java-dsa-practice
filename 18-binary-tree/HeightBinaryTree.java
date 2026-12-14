import java.util.Scanner;

public class HeightBinaryTree {
    
    public static BinaryTree<Integer> takeInput(Scanner s){
        int data = s.nextInt();
        if(data == -1){
            return null;
        }
        BinaryTree<Integer> root = new BinaryTree<Integer>(data);
        root.left = takeInput(s);
        root.right = takeInput(s);
        return root;
    }
    public static int height(BinaryTree<Integer> root){
        if(root==null){
            return 0;
        }
        int lh = height(root.left);
        int rh = height(root.right);
        return 1 + Math.max(lh, rh);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        System.out.println(height(root));
    }
}
