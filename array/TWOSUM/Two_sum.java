package array.TWOSUM;

public class Two_sum {
    public static void main(String[] args) {
    int[] nums= {1,3,5,7,9};
    int target=6;
    int ans[]=twoSum(nums,target);;
    for(int x: ans){
        System.out.println(x);
    }
    }
    static int[] twoSum(int[] nums, int target){
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]== target){
                    return new int[]{i,j};
                }
           }
        }
        return new int[2];
    }
}
