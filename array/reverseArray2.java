package array;

public class reverseArray2 {


static void reverseArr(int [] arr, int n){
    int left = 0;
    int right= n-1;
    while(left<right){
        int temp = arr[left];
        arr[left]= arr[right];
        arr[right] = temp; 

        left++;
        right--;
    
    }

}

    
    public static void main(String[] args) {

        int [] arr= {6,5,4,3,2,1};
        int n= arr.length;
        for(int x : arr){
            System.out.print(x + " ");
            
        }
        System.out.println();
        reverseArr(arr,n);
        for(int x : arr){
            System.out.print(x + " ");
        }

    }
}
