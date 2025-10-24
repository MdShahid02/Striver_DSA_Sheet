package Hashing;

import java.util.HashMap;
import java.util.Scanner;

public class Hashing3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // ✅ Precompute frequencies using HashMap
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int key = arr[i];
            mp.put(key, mp.getOrDefault(key, 0) + 1);
        }

        // Optional: print entire map
        /*
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        */

        // ✅ Answering queries
        int q = sc.nextInt();
        while (q-- > 0) {
            int number = sc.nextInt();
            System.out.println(mp.getOrDefault(number, 0));
        }

        sc.close(); // good practice
    }
}
