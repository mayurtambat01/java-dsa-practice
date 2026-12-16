import java.util.Scanner;

public class RemoveLeafNode {
    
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
    public static BinaryTree<Integer> removeLeaf(BinaryTree<Integer> root){
        if(root==null){
            return null;
        }
        if(root.left==null && root.right==null){
            return null;
        }
        root.left = removeLeaf(root.left);
        root.right = removeLeaf(root.right);
        return root;
    }
    public static void print(BinaryTree<Integer> root){
        if(root==null){
            return;
        }
        String s = root.data + ":";
        if(root.left != null){
            s += "L- " + root.left.data + ",";
        }
        if(root.right != null){
            s += "R- " + root.right.data;
        }
        System.out.println(s);
        print(root.left);
        print(root.right);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        BinaryTree<Integer> newRoot = removeLeaf(root);
        print(newRoot);

    }
}
