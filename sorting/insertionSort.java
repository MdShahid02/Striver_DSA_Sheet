package sorting;

public class insertionSort {
    public static void main(String[] args) {
        int arr[]= {2,5,3,7,3,9};
        int n= arr.length;
        InsertionSort(arr,n);
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
         }
    }
    static void InsertionSort(int [ ]arr ,int n){
        for(int i=0;i<n;i++){
            int j=i;
            while(j>0 && arr[j-1]>arr[j]){
                int temp= arr[j];
                arr[j]= arr[j-1];
                arr[j-1]=temp;
                j--;
            }
        }
    }
}
