package com.yawolart.array.basic;


//Find the first unsorted element in the array
//Also auto-detect the sorting order (asd/dsc)
public class FirstUnsortedElement {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,6,5};
        System.out.println("The first unsorted element is: " +
                theUnsrotedElement(arr));

    }

    private static Integer theUnsrotedElement(int[] arr){
        if(arr == null || arr.length<2) {
            System.out.println("Only one element in the array");
            return null;
        }
        //if the first elements in the array are equal
        int sameElementCount = 0;
        while (arr[sameElementCount] == arr[sameElementCount+1]){
            sameElementCount++;
            if(sameElementCount >= arr.length-1){
                System.out.println("All element are same");
                return null;
            }
        }
        if(arr[sameElementCount]>arr[sameElementCount+1]){
            System.out.println("Sorting order: DESCENDING");
            for(int i = sameElementCount; i<arr.length-1; i++){
                if(arr[i]<arr[i+1]){
                    return arr[i+1];
                }
            }
        }else{
            System.out.println("Sorting Order: ASCENDING");
            for(int i = sameElementCount; i< arr.length-1; i++){
                if(arr[i]>arr[i+1]){
                    return arr[i+1];
                }
            }
        }
        return null;
    }
}


