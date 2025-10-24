package array;

public class move_zeros {
    public static void main(String[] args) {
        int arr[]= {1,2,0,46,743,23,0,1};
        int n=arr.length;
        move_Zeros(arr, n);
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
         }
    }
static void move_Zeros(int[] arr, int n){
    int i=-1;

    for(int j=0;j<n;j++){
        if(arr[j]==0){
            i=j;
            break;
        }
    }
    for(int j= i+1;j<n;j++){
        if(arr[j]!=0){
            int temp= arr[j];
            arr[j]= arr[i];
            arr[i]= temp;
            i++;
        }
     
    }
}
    
}
