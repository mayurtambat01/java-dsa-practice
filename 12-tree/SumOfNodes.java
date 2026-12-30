import java.util.ArrayList;
import java.util.Scanner;

public class SumOfNodes {
    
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
    public static int sumOfNode(TreeNode<Integer> root){
        if(root==null){
            return 0;
        }
        int sum = root.data;
        for(int i=0;i < root.children.size();i++){
            sum += sumOfNode(root.children.get(i));
        }
        return sum;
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
        System.out.println(sumOfNode(root));
    }
}
