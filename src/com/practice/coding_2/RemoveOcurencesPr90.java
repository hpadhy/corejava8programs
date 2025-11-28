package com.practice.coding_2;

import java.util.Arrays;

public class RemoveOcurencesPr90 {
    public static int[] removeElements(int[] array, int key) {
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != key) {
                array[index++] = array[i];
            }
        }
        return Arrays.copyOf(array, index);
    }

    public static void main(String[] args) {
        int[] array = {3, 9, 2, 3, 1, 7, 2, 3, 5};
        int key = 3;
        array = removeElements(array, key);
        System.out.println(Arrays.toString(array));

        //2nd way
        Integer[] array1 = {3, 9, 2, 3, 1, 7, 2, 3, 5};
        int key1 = 3;

        Integer[] result = Arrays.stream(array1)
                .filter(e -> e != key1)
                .toArray(Integer[]::new);

        System.out.println(Arrays.toString(result));
    }
}
