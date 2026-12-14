import java.util.Scanner;

public class CountNodes {
    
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
    public static int countNodes(BinaryTree<Integer> root){
        if(root==null){
            return 0;
        }
        int ans = 1;
        ans += countNodes(root.left);
        ans += countNodes(root.right);
        return ans;
    }

    public static  void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        System.out.println(countNodes(root));
    }
}
