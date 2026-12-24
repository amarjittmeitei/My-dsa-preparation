package com.yawolart.array.basic;

import java.util.Arrays;

public class UnionOfTwoArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 1};
        int[] arr2 = {2, 3, 4, 5};

        int[] union = doUnion(arr1, arr2);

        System.out.print("The union: ");
        for (int i : union) {
            System.out.print(i + " ");
        }
    }

    private static int[] doUnion(int[] arr1, int[] arr2) {
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        int[] union = new int[arr1.length + arr2.length];
        int i = 0, j = 0, count = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                if (count == 0 || union[count - 1] != arr1[i]) {
                    union[count++] = arr1[i];
                }
                i++;
            } else {
                if (count == 0 || union[count - 1] != arr2[j]) {
                    union[count++] = arr2[j];
                }
                j++;
            }
        }

        // Remaining elements in arr1
        while (i < arr1.length) {
            if (count == 0 || union[count - 1] != arr1[i]) {
                union[count++] = arr1[i];
            }
            i++;
        }

        while (j < arr2.length) {
            if (count == 0 || union[count - 1] != arr2[j]) {
                union[count++] = arr2[j];
            }
            j++;
        }

        return Arrays.copyOf(union, count);
    }
}
