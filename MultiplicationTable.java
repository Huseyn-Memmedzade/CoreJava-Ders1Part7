package yenipabka;

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int number = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            int salam = i * number;
            System.out.println(number + " * " + i + " = " + salam);

        }
    }


}
