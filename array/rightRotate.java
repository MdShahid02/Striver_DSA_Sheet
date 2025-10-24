package array;

public class rightRotate {
    public static void main(String[] args) {
       int  array[]={1,2,3,4,5};
       rotate(array, 3);
       int n= array.length;
       for(int i=0;i<n;i++){
        System.out.print(array[i] + " ");
     }
    }

        public static void rotate(int[] nums, int k) {
          
          int []temp= new int [k];
          int n= nums.length;
          k= k%n;
          for(int i=0;i<k;i++){
            temp[i] = nums[n-k+i];
           
          }
          for(int i=n-k-1;i>=0;i--){
            nums[i+k]= nums[i];
            System.out.println(i);
          }
          for(int i=0;i<k;i++){
            nums[i]=temp[i];
          }
        }
    }
    

