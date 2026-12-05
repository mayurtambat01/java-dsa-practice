import java.util.ArrayList;
import java.util.HashMap;

public class RemoveDuplicate {
    
    public static ArrayList<Integer> removeDuplicates(int arr[]){
        ArrayList<Integer> result = new ArrayList<>();
        HashMap<Integer,Boolean> seen = new HashMap<>();
        for(int i=0;i < arr.length;i++){
            if(seen.containsKey(arr[i])){
                continue;
            }
            result.add(arr[i]);
            seen.put(arr[i], true);
        }
        return result;
    }

    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,1,2,3,4,5,1,2};
        ArrayList<Integer> result = removeDuplicates(arr);
        for(int i=0;i < result.size();i++){
            System.out.print(result.get(i)+" ");
        }
    }
}
