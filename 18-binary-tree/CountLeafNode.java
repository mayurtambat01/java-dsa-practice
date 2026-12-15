import java.util.Scanner;

public class CountLeafNode {
    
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
    public static int count(BinaryTree<Integer> root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return 1;
        }
        return count(root.left) + count(root.right);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        System.out.println(count(root));
    }
}
