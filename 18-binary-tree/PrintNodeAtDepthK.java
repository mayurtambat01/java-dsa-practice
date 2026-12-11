import java.util.Scanner;

public class PrintNodeAtDepthK {
    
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
    public static void printAtDepthK(BinaryTree<Integer> root,int k){
        if(root==null){
            return;
        }
        if(k==0){
            System.out.print(root.data+" ");
            return;
        }
        printAtDepthK(root.left, k-1);
        printAtDepthK(root.right, k-1);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        printAtDepthK(root, 2);
    }
}
