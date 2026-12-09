import java.util.Scanner;

public class TakeInputBinaryTree {

    public static BinaryTree<Integer> takeInput(Scanner s){
        int data = s.nextInt();
        if(data == -1){
            return null;
        }
        BinaryTree<Integer> root = new BinaryTree<>(data);
        root.left = takeInput(s);
        root.right = takeInput(s);
        return root;
    }
    public static void print(BinaryTree<Integer> root){
        if(root==null){
            return;
        }
        String s = root.data + ":";
        if(root.left != null){
            s += "L- "+ root.left.data + ",";
        }
        if(root.right != null){
            s += "R- "+root.right.data;
        }
        System.out.println(s);
        print(root.left);
        print(root.right);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        print(root);
    }
}
