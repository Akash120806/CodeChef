
import java.util.*;

class Solution {
    public boolean isSubsetSum(int[] arr, int target) {
         boolean dp[]= new boolean[target +1];
        Arrays.fill(dp,false);
        dp[0]=true;
        for(int i =0 ; i<arr.length ; i++){
            for(int j =target ; j>= 0; j--){
                if(j-arr[i]>=0){
                      dp[j]=dp[j-arr[i]] || dp[j];
                }
              
            }
        }
        return dp[target];
    }
}

public class Tuf1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        Solution obj = new Solution();
        boolean result = obj.isSubsetSum(arr, target);

        System.out.println(result);

        sc.close();
    }
}
