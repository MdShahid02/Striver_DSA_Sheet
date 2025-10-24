package sorting;

public class bubbleSort {
    public static void main (String args[]){
        int arr[] = {2,5,3,7,43,6};
        int n= arr.length;
        BubbleSort(arr, n);
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
         }
    }
    static void BubbleSort(int []arr, int n){
        for(int i=n-1;i>=0;i--){
             int didSwap=0;
            for(int j=0;j<=i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp= arr[j+1];
                    arr[j+1]= arr[j];
                    arr[j]= temp;
                    didSwap=1;
                }
        }
        if(didSwap==1){
            break;
        }
        }

    }
}
