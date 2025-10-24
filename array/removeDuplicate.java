package array;

public class removeDuplicate {
    public static void main(String[] args) {
        
    

    int [] arr={1,1,2,2,3,4,4,5,66};
    int n= arr.length;
     int size =RemoveDuplicate(arr,n);
    for(int i=0;i<size;i++){
        System.out.print(arr[i] + " ");}
    }
    public static int RemoveDuplicate(int[] arr, int n){
        int i=0;
        for(int j=1;j<n;j++){
            if(arr[i]!=arr[j]){
                i++;
                arr[i]= arr[j];
            }
        }
        return i+1;
    }
}
