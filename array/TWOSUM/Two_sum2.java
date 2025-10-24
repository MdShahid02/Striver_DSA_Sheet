package array.TWOSUM;

import java.util.Arrays;

public class Two_sum2 {
    public static void main(String[] args) {
        int[] nums= {1,3,5,7,9};
        int target=6;
        int ans[]=twoSum(nums,target);;
        for(int x: ans){
            System.out.println(x);
        }
        }
        static int[] twoSum(int nums[], int target){
            int left= 0;int right= nums.length-1;
            int[] ans= new int[2];
            Arrays.sort(nums);
            while(left<right){
                if(nums[left]+nums[right]==target){
                    ans[0]= left;
                    ans[1]= right;
                }else if(nums[left]+nums[right]<target){
                    left++;
                }else{
                    right--;
                }
            }
            return ans;

        }
}
