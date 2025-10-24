package array;

import java.util.ArrayList;
import java.util.HashMap;

public class Union_array {
    public static void main(String[] args) {
        int [] a1= {1,2,3,4,67,};
        int [] a2 ={11,22,33,5,6,7};
        int s1= a1.length;
        int s2= a2.length;
        
        ArrayList<Integer> Union =unionArray(a1,a2,s1,s2);
        for (int val: Union)
        System.out.print(val+" ");
    }


    
    static ArrayList<Integer> unionArray(int[] a1, int[ ]a2, int s1,int s2){
     HashMap<Integer,Integer> fq= new HashMap<>();
     ArrayList<Integer> Union =new ArrayList<>();

     for(int i=0;i<s1;i++){
        fq.put(a1[i],fq.getOrDefault(a1[i], 0)+1 );

     }
     
     for(int i=0;i<s2;i++){
        fq.put(a2[i],fq.getOrDefault(a2[i], 0)+1 );

  }
  for(int it: fq.keySet()){
    Union.add(it);
  }
  return Union;
}

}
