package Hashing;

import java.util.HashMap;
import java.util.Scanner;

public class countingFreqInArray {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Read input
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Step 2: Fill array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: Count frequencies using HashMap
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Step 4: Print result
        for (Integer key : freqMap.keySet()) {
            System.out.println(key + " → " + freqMap.get(key));
        }

        sc.close();
    }
}

