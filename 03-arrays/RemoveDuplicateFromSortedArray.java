public class RemoveDuplicateFromSortedArray {

    public static int removeDuplicate(int arr[]){
        if(arr.length==0){
            return 0;
        }
        int k=1;
        for(int i=1;i < arr.length;i++){
            if(arr[i] != arr[k-1]){
                arr[k] = arr[i];
                k++;
            }
        }
        return k;
    }

    public static void main(String[] args) {
        int arr[] = {10,20,20,30,40,50};
        System.out.println(removeDuplicate(arr));
    }    
}