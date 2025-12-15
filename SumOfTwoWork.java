import java.util.*;

public class SumOfTwoWork {
    public static void main(String[] args) {
        int[] array = new int[]{1, 3, 4, -1};
        int k = 8;
        System.out.println(Arrays.toString(knjk(array, k)));
    }



    static int[] sumOfPairHashSet(int[] nums, int k) {
        int a = 0;
        int v = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == k)
                    return new int[]{nums[i], nums[j]};
            }
        }

        return nums;
    }





    static int[] knjk(int[] nums, int k) {
        int a = 0;
        int v = a +1;
        int doomy = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (Math.abs(k - (nums[i] + nums[j])) < doomy) {
                    doomy = Math.abs(k - (nums[i] + nums[j]));
                    a = nums[i];
                    v = nums[j];
                }
            }
        }
        return new int[]{a,v};
    }
}