package com.github.marciokleber.binarysearch;

import java.util.List;
import java.util.Scanner;

public class BinarySearch {

    public int algorithms(List<Integer> orderedList, int maxValueElementList, int searchElement) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Guessing Game – I'll try to guess the number you're thinking of from the list.("+ maxValueElementList+")");

        for(int i = 0; i <= maxValueElementList; i++ ){
            orderedList.add(i);
        }

        boolean guessed = false;

        int low = 0;
        int high = maxValueElementList;

        int times = 0;

        while (!guessed){
            times++;

            System.out.println("time: " + times);

            int mid = (low + high) / 2;

            System.out.println("The number you are thinking of is " + mid);

            int control = control(sc);

            switch(control) {
                case 1:
                    low = mid + 1;
                    break;
                case 2:
                    high = mid - 1;
                    break;

                case 0:
                    System.out.println("You got it right!");
                    guessed = true;
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }



        sc.close();

        return 0;
    }

    private Integer control(Scanner sc){
        System.out.println("Choose an option below:");
        System.out.println("1 - low");
        System.out.println("2 - high");
        System.out.println("0 - guessed");

        return sc.nextInt();

    }

}
