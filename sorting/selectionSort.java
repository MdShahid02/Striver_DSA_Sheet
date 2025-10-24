package sorting;

public class selectionSort {
    
    public static void main(String[] args) {
        int [ ]arr = {3,5,7,12,34,7};
        int n= arr.length;
         SelectionSort(arr,n); 

         for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
         }
    }
    static void SelectionSort(int []arr, int n){
         for(int i=0;i< n-1;i++){
            int mini =i;
            for(int j=i+1;j<n;j++){
                if(arr[mini]>arr[j]){
                    mini= j;
                }
            
            int temp= arr[i];
            arr[i]= arr[mini];
            arr[mini]= temp;
            }
         }
    }
}
