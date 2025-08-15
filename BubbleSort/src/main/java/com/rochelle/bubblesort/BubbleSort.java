/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.rochelle.bubblesort;

/**
 *
 * @author 27790
 */
public class BubbleSort {

    public static void bubbleSort(int[] arr) {
        int i, j, temp;
        int k = arr.length - 1;
        for (i = 0; i < arr.length - 1; i++) {

            for (j = 0; j < k; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }
            }
            k--;
        }
    }

    // method to print array 
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] scores = {78, 92, 45, 60, 89, 55, 100, 5, 3, 25, 79, 64, 32, 46, 52, 107, 204, 1};

        System.out.println("Before sorting:");
        printArray(scores);

        bubbleSort(scores);

        System.out.println("After sorting:");
        printArray(scores);
    }

}
