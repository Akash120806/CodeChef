import java.util.Arrays;

public class Contest1 {

    static public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;
        int pos = numChildren + 1;
        int candies = 12;
        if (pos <= 8)
            return 0;
        while (pos >= 1) {
            if (candies == 0) {
                time += 5;
                candies = 12;
            }
            if (numAdults < 4) {
                candies = candies - numAdults;
            } else {
                candies = candies - 4;
            }
            numAdults -= 4;
            if (numChildren >= candies) {

                numChildren -= candies;
            } else {
                return time;
            }
            candies = 0;

            pos -= 8;

        }
        return time;
    }
     public int[] rearrangeArray(int[] nums, long k) {
        long sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (sum == k) {
            return new int[0];
        }

        int[] arr =nums;

        long pre = 0;

        if (sum > k) {
            Arrays.sort(arr);

            int left = 0;
            int right = arr.length - 1;

            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        pre = 0;

        for (int i = 0; i < arr.length; i++) {
            pre+= arr[i];

            if (pre == k) {
                int left = 0;
                int right = arr.length - 1;

                while (left < right) {
                    int temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;

                    left++;
                    right--;
                }

                break;
            }
        }

        return arr;
    }
    public static void main(String[] args) {
        int x = candyDistribution(6, 16);
        System.out.println(x);
    }
}
