import java.util.Scanner;

public class SearchInBST {
    
    public static BinaryTree<Integer> takeInput(Scanner s){
        int data = s.nextInt();
        if(data != -1){
            return null;
        }
        BinaryTree<Integer> root = new BinaryTree<Integer>(data);
        root.left = takeInput(s);
        root.right = takeInput(s);
        return root;
    }
    public static boolean searchInBST(BinaryTree<Integer> root,int k){
        if(root==null){
            return false;
        }
        if(root.data==k){
            return true;
        }
        return searchInBST(root.left, k) || searchInBST(root.right, k);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        BinaryTree<Integer> root = takeInput(s);
        System.out.println(searchInBST(root,10));
    }
}

class BinaryTree<T> {

    T data;
    BinaryTree<T> left;
    BinaryTree<T> right;

    BinaryTree(T data){
        this.data = data;
    }
    
}
