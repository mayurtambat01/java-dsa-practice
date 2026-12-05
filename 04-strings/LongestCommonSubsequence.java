public class LongestCommonSubsequence {

    public static int longestCommonSubsequence(String str1, String str2) {
        int ans = 0;
        for(int i=0;i < str1.length();i++){
            for(int j=0;j < str2.length();j++){
                if(str1.charAt(i) == str2.charAt(j)){
                    ans++;
                }
            }
        }
        return ans;
    }    

    public static void main(String[] args){
        String str1 = "abcdefghijk";
        String str2 = "acegik";
        System.out.println(longestCommonSubsequence(str1,str2));
    }

}
