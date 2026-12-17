import java.util.*;

class sol {
    public int minDifference(int[] arr) {
        if (arr.length == 1)
            return arr[0];
        if (arr.length == 2)
            return Math.abs(arr[0] - arr[1]);
        int sum = 0;
        for (int x : arr) {
            sum += x;
        }

        int mid = (int) (Math.ceil(sum / 2));
        boolean dp[][] = new boolean[arr.length + 1][mid + 1];
        for (boolean[] row : dp) {
            Arrays.fill(row, false);
        }
        for (int i = 0; i < arr.length + 1; i++) {
            dp[i][0] = true;
        }
        dp[0][0] = true;
        int x = 0;
        int target = mid;

        for (int i = 1; i < arr.length + 1; i++) {
            for (int j = 1; j < mid + 1; j++) {
                dp[i][j] = dp[i - 1][j];
                dp[i][j] = ts(i, j, dp, arr);
                System.out.println(dp[i][j]);
            }

        }
        // if(dp[arr.length][mid]==true)return 0;
        for (int i = 1; i <= arr.length; i++) {

            if (dp[i][target] == true) {
                x = Math.abs(sum - target);
                return x - target;
            } else {
                if (target > 0)
                    target = target - 1;

            }

        }
        return Math.abs(x - target);

    }

    static public boolean ts(int i, int j, boolean[][] dp, int[] arr) {
        if (i - 1 >= 0 && j - 1 >= 0 && j - arr[i - 1] >= 0) {
            return dp[i][j] || dp[i][j - arr[i - 1]];
        }
        return dp[i][j];
    }

    static public int maxProfit(int[] prices) {
        if (prices.length == 1)
            return 0;
        if (prices.length == 2 && prices[0] - prices[1] < 0)
            return 0;
        int profit = 0;
        int buy = 0;
        int sell = 0;
        int[] dp = new int[prices.length];
        Arrays.fill(dp, 0);
        for (int i = 0; i < prices.length; i++) {
            buy = prices[i];
            int j = i + 1;
            if (j < prices.length)
                sell = prices[j];
            if (dp[i] == 0 && j < prices.length)
                profit = Math.max(sell - buy, profit);
            dp[i] = profit;
            // { 7,1,5,3,6,4 };
            // { 0,4,4,4,5,5}

        }
        return dp[prices.length - 1];
    }

    static public int perfectSum(int[] arr, int K) {
        int k = K;
        if (arr.length == 1 && arr[0] == k)
            return 0;
        int[][] dp = new int[arr.length + 1][k + 1];

        // int count = 0;
        dp[0][0] = 1;
        for (int i = 0; i < arr.length + 1; i++) {
            dp[i][0] = 1;
        }
        for (int i = 1; i < arr.length + 1; i++) {
            for (int j = 1; j < k + 1; j++) {
                dp[i][j] = dp[i - 1][j];
                if (i - 1 >= 0 && j - arr[i - 1] >= 0) {
                    dp[i][j] += dp[i - 1][j - arr[i - 1]];
                    System.out.println(dp[i][j]);
                }
            }
        }
        return dp[arr.length][k];
    }

    static public int countPartitions(int diff, int[] arr) {
        int mod = 100000007;
        if (arr.length == 1)
            return 0;
        if (arr.length == 2 && arr[0] - arr[1] == diff)
            return 1;

        int sum = 0;
        for (int x : arr) {
            sum += x;
        }
        int mid = sum / 2;
        mid = mid + diff;
        int[][] dp = new int[arr.length + 1][mid + 1];
        for (int[] row : dp) {
            row[0] = 1;
        }

        for (int i = 1; i <= arr.length; i++) {
            for (int j = 1; j <= mid; j++) {
                dp[i][j] = dp[i - 1][j];
                if (j - arr[i - 1] >= 0) {
                    // System.out.println(dp[i-1][j - arr[i - 1]]);
                    dp[i][j] += dp[i - 1][j - arr[i - 1]] % mod;
                    // System.out.println(dp[i][j]);
                }
            }
        }
        System.out.println(dp[arr.length][mid]);
        // System.out.println(dp[arr.length][diff]);
        return dp[arr.length][mid] % mod;
    }


    public int knapsack01(int[] wt, int[] val, int n, int W) {
    int sumw=0;
    for(int x : wt){
        sumw+=x;
     }
     if(sumw == W){
        int sum=0;
        for(int x : val){
            sum+=x;
        }
        return sum;
     }

     int weight =0 ;
     int dp[][] = new  int [val.length][val.length];
     for(int i =1 ; i<= val.length;i++){
        for(int j = 1 ;j<= val.length;j++){
          //  dp[i][j]=dp[i-1][j];
            weight = wt[i-1]+wt[j-1];
            if(i!=j && weight<=W ){
                dp[i][j]=Math.max(dp[i-1][j] , val[i-1]+val[j-1]);
            }
            if(i==j){
                dp[i][j]= val[i-1];
            }
        }
     }
     int x=0;
     for(int profit :dp[val.length]){
        x=Math.max(x , profit);
     }
     return x;
    }
    
     static public int findTargetSumWays(int[] nums, int target) {
        int sum =0 ;
        for(int i :nums)sum+=i;
        sum=Math.abs(sum);
        if(target>Math.abs(sum)) return 0;
        int tar = sum-target;
        int count =0;
        int[][] dp = new int [nums.length+1][nums.length+1];
         for(int i =1 ; i<nums.length +1 ; i++){
            dp[i][0]=nums[i-1];
        }
        for(int i = 1 ; i <nums.length ; i++){
            for(int j = 1 ; j<nums.length ; j++){
                dp[i][j]=dp[i][j-1];
                if(i!=j){
                    if(dp[i][j-1]<tar){
                        dp[i][j]=dp[i][j-1]+nums[j-1];
                        System.out.println(dp[i][j]);
                        System.out.println(count);
                        System.out.println();
                    }
                    else if(dp[i][j-1]>tar){
                        dp[i][j]=dp[i][j-1]-nums[j-1];
                        System.out.println(dp[i][j]);
                        System.out.println(count);
                        System.out.println();
                    }
                    else{
                        count++;
                        System.out.println(count);
                        System.out.println();
                        break;
                    }
                }
            }
        }

        return count;

    }

}

public class tuf2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = { 1,2,3,6,4 };

        sol obj = new sol();
        int x = sol.findTargetSumWays(arr, 4);
        

    }

}