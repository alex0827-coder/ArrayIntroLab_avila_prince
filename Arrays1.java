/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package avila;
import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Arrays {

    public static void main(String[] args) {

        int[] numbers = {10, 25, 7, 40, 15};

        System.out.println("FOR LOOP:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        System.out.println("\nWHILE LOOP:");
        int i = 0;
        while (i < numbers.length) {
            System.out.println(numbers[i]);
            i++;
        }

        System.out.println("\nDO-WHILE LOOP:");
        int j = 0;
        do {
            System.out.println(numbers[j]);
            j++;
        } while (j < numbers.length);

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("\nSUM of elements: " + sum);

        int largest = numbers[0];
        for (int num : numbers) {
            if (num > largest) {
                largest = num;
            }
        }
        System.out.println("LARGEST element: " + largest);

        System.out.println("\nARRAY IN REVERSE ORDER:");
        for (int k = numbers.length - 1; k >= 0; k--) {
            System.out.println(numbers[k]);
        }
    }
}

