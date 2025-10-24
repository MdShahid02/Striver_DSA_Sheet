package array.TWOSUM;

import java.util.HashMap;

public class Two_sum1 {
    public static void main(String[] args) {
        int[] nums= {1,3,5,7,9};
        int target=6;
        int ans[]=twoSum(nums,target);;
        for(int x: ans){
            System.out.println(x);
        }
        }
    static int [] twoSum(int []nums, int target) {
         HashMap<Integer,Integer> mpp= new HashMap<>();
         int[] ans= new int[2];
         for(int i=0;i<nums.length;i++){
          int num= nums[i];
          int numneeded= target-num;
          if(mpp.containsKey(numneeded)){
             ans[0]=mpp.get(numneeded);
             ans[1]= i;
          }
          else{
            mpp.put(num,i);
          }
         }
         return ans;
    }
}
