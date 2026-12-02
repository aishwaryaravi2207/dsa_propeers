package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TwoPointers {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int i = 0, j = n-1;
        while(i < j){
            int sum = numbers[i] + numbers[j];
            if(target == sum){
                return new int[]{i+1,j+1};
            }
            else if(target > sum){
                i++;
            }
            else{
                j--;
            }
        }
        return new int[]{};
    }

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i = 0; i < n-2; i++){
            if(i != 0 && nums[i] == nums[i-1]){
                continue;
            }
            int j = i+1;
            int k = n-1;
            while(j < k){
                int sum = nums[i] + nums[j] + nums[k];
                if(sum == 0){
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    res.add(temp);

                    while(j < k && nums[j] == nums[j+1]){
                        j++;
                    }

                    while(k > j && nums[k] == nums[k-1]){
                        k--;
                    }

                    j++;
                    k--;
                }
                else if(sum > 0){
                    k--;
                }
                else{
                    j++;
                }
            }
        }
        return res;
    }

    public int threeSumClosest(int[] nums, int target) {
        int res = 0;
        int diff = Integer.MAX_VALUE;
        int n = nums.length;
        Arrays.sort(nums);
        for(int i = 0; i < n-2; i++) {
            if (i != 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int j = i + 1;
            int k = n - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                int temp = Math.abs(target - sum);
                if (temp == 0) {
                    return target;
                }
                if (temp < diff) {
                    diff = temp;
                    res = sum;
                }
                if (sum > target) {
                    k--;
                } else {
                    j++;
                }
            }
        }
        return res;
    }
    public int removeDuplicates(int[] nums) {
        if(nums.length <= 2){
            return nums.length;
        }
        int write = 2;
        int n = nums.length;
        for(int i  = 2; i < n; i++){
            if(nums[i] != nums[write-2]){
                nums[write++] = nums[i];
            }
        }
        return write;
    }

    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int counter = n-1;
        int[] res = new int[n];
        int i = 0, j = n-1;
        while(i <= j){
            int num1 = nums[i] * nums[i];
            int num2 = nums[j] * nums[j];

            if(num1 > num2){
                res[counter--] = num1;
                i++;
            }
            else if(num2 > num1){
                res[counter--] = num2;
                j--;
            }
            else{
                res[counter--] = num1;
                if(i!=j){
                    res[counter--]= num2;
                }
                i++;
                j--;
            }
        }
        return res;
    }

    public int findUnsortedSubarray(int[] nums) {
        return 0;
    }
}
