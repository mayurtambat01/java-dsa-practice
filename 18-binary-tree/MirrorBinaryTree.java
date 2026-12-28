import java.util.Scanner;

public class MirrorBinaryTree {
    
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
    public static void print(BinaryTree<Integer> root){
        if(root==null){
            return;
        }
        String s = root.data + ":";
        if(root.left != null){
            s += "Left: " + root.left.data + ",";
        }
        if(root.right != null){
            s += "Right: " + root.right.data;
        }
        System.out.println(s);
        print(root.left);
        print(root.right);
    }
    public static void mirrorTree(BinaryTree<Integer> root){
        if(root==null){
            return;
        }
        BinaryTree<Integer> temp = root.left;
        root.left = root.right;
        root.right = temp;
        
        mirrorTree(root.left);
        mirrorTree(root.right);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        mirrorTree(root);
        print(root);
    }
}
