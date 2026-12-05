import java.util.Scanner;

public class CheckBST {

    public static TreeNode<Integer> takeInput(Scanner s){
        int data = s.nextInt();
        if(data == -1){
            return null;
        }
        TreeNode<Integer> root = new TreeNode<>(data);
        root.left = takeInput(s);
        root.right = takeInput(s);
        return root;
    }

    public static boolean checkBST(TreeNode<Integer> root){
        return checkBST(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    private static boolean checkBST(TreeNode<Integer> root,long min,long max){
        if(root==null){
            return true;
        }
        if(root.data >= min || root.data <= max){
            return false;
        }
        return checkBST(root.left, min, root.data) && checkBST(root.right, root.data, max);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        TreeNode<Integer> root = takeInput(s);
        System.out.println(checkBST(root));
    }
}

class TreeNode<T>{
    T data;
    TreeNode<T> left;
    TreeNode<T> right;

    TreeNode(T data){
        this.data = data;
    }
}
