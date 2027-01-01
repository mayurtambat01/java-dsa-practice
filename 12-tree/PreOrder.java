import java.util.ArrayList;
import java.util.Scanner;

public class PreOrder {
    
    public static void preOrder(TreeNode<Integer> root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        for(int i=0;i < root.children.size();i++){
            preOrder(root.children.get(i));
        }
    }
    public static TreeNode<Integer> takeInput(Scanner s){
        int n = s.nextInt();
        TreeNode<Integer> root = new TreeNode<>(n);
        int childCount = s.nextInt();
        for(int i=0;i < childCount;i++){
            TreeNode<Integer> temp = takeInput(s);
            root.children.add(temp);
        }
        return root;
    }

    static class TreeNode<T>{
        T data;
        ArrayList<TreeNode<T>> children;

        TreeNode(T data){
            this.data = data;
            children = new ArrayList<>();
        }
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        TreeNode<Integer> root = takeInput(s);
        preOrder(root);
    }
}
