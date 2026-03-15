package com.example.exam5;

public class MaxAlgorithm {

    public void findMax(){

        int[] arr = {3, 7, 2, 9, 5};
        int max = arr[0];

        for (int i = 1; i < arr.length; i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }

        System.out.println("Max = " + max);
    }
}
