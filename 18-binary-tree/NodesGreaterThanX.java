import java.util.Scanner;

public class NodesGreaterThanX {
    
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
    public static int greaterThanX(BinaryTree<Integer> root,int x){
        if(root==null){
            return 0;
        }
        int smallOutput = greaterThanX(root.left, x) + greaterThanX(root.right, x);
        if(root.data >= x){
            return smallOutput;
        }else{
            return smallOutput + 1;
        }
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int x = 30;
        BinaryTree<Integer> root = takeInput(s);
        System.out.println(greaterThanX(root, x));
    }
}
