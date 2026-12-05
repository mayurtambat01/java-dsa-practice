public class ClimbingStairs {
    
    public static int climbingStair(int n){
        return helper(n);
    }
    private static int helper(int n){
        if(n <= 2){
            return n;
        }
        int firstAns = helper(n-1);
        int secondAns = helper(n-2);
        return firstAns + secondAns;
    }

    public static void main(String[] args){
        int n = 2;
        int ways = climbingStair(n);
        System.out.println("Number of ways to climbs "+n+" Stairs is "+ways);
    }
}
