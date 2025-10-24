package array;

class reverseArray1{

    public static void reverseArr(int [] arr, int n){
        for (int i=0;i<n/2;i++){
           int temp= arr[i]; 
           arr[i]= arr[n-i-1];
           arr[n-i-1]= temp;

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