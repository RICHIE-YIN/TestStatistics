package com.pluralsight;

import java.lang.reflect.Array;
import java.util.Arrays;

public class TestStatistics {
    public static void main(String[] args) {
        int numbers[] = {56, 45, 12, 48, 27, 97, 72, 51, 64, 72};
        int i = 0;
        int arr[] = new int[numbers.length];
        int max = numbers[0];
        int min = numbers[0];
        double median;
        int addedNumbers = 0;

        for(i = 0; i < numbers.length; i++) {
            if(numbers[i] > max) {
                max = numbers[i];
            }
            if(numbers[i] < min) {
                min = numbers[i];
            }
            arr[i] = numbers[i];
            addedNumbers += numbers[i];

        }

        if (arr.length % 2 == 0) {
            median = (arr[arr.length / 2] + arr[arr.length / 2 - 1]) / 2;
        } else {
            median = arr[arr.length / 2];
        }

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Median: " + median);
    }
}
