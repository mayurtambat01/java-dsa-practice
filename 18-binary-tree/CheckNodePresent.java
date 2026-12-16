import java.util.Scanner;

public class CheckNodePresent {
    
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
    public static boolean isPresent(BinaryTree<Integer> root,int k){
        if(root==null){
            return false;
        }
        if(root.data==k){
            return true;
        }
        return isPresent(root.left, k) || isPresent(root.right, k);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        System.out.println(isPresent(root,10));
    }
}
