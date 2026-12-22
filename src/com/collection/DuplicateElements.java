
package com.collection;

import java.util.HashMap;

public class DuplicateElements {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 10, 40, 20, 50, 10};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {

            if (map.containsKey(num)) {

                map.put(num, map.get(num) + 1);

            } else {

                map.put(num, 1);
            }
        }

        System.out.println("Duplicate Elements:");

        for (Integer key : map.keySet()) {

            if (map.get(key) > 1) {

                System.out.println(key + " = " + map.get(key));
            }
        }
    }
}
