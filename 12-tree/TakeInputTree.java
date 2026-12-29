import java.util.ArrayList;
import java.util.Scanner;

public class TakeInputTree{
	
	public static TreeNode<Integer> takeInput(Scanner s){
		int n = s.nextInt();
		TreeNode<Integer> root = new TreeNode<Integer>(n);
		int childCount = s.nextInt();
		for(int i=0;i < childCount;i++) {
			TreeNode<Integer> temp = takeInput(s);
			root.children.add(temp);
		}
		return root;
	}
	public static void print(TreeNode<Integer> root) {
		if(root==null) {
			return;
		}
		String s = root.data + ":";
		for(int i=0;i < root.children.size();i++) {
			s += root.children.get(i).data + ",";
		}
		System.out.println(s);
		for(int i=0;i < root.children.size();i++) {
			print(root.children.get(i));
		}
	}
    static class TreeNode<T> {
    
        public T data;
        public ArrayList<TreeNode<T>> children;

        public TreeNode(T data){
            this.data = data;
            children = new ArrayList<TreeNode<T>>();
        }
    }
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		TreeNode<Integer> root = takeInput(s);
		print(root);
	}
}

