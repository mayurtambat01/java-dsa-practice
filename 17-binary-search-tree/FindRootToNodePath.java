import java.util.ArrayList;

public class FindRootToNodePath {
    
    public static ArrayList<Integer> getRootToNodePath(BinaryTree<Integer> root,int k){
        if(root==null){
            return null;
        }
        if(root.data==k){
            ArrayList<Integer> output = new ArrayList<>();
            output.add(root.data);
            return output;
        }
        ArrayList<Integer> leftOutput = getRootToNodePath(root.left, k);
        if(leftOutput != null){
            leftOutput.add(root.data);
            return leftOutput;
        }
        ArrayList<Integer> rightOutput = getRootToNodePath(root.right, k);
        if(rightOutput != null){
            rightOutput.add(root.data);
            return rightOutput;
        }else{
            return null;
        }
    }
}
