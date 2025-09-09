//Question: Calculate number of digits in an integer without using loop.
package strings;

import java.util.Scanner;

public class numOfDigit {
    public static void main(String[] args) {

        // Step 1: Convert integer to string
        System.out.print("Enter an integer: ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        String b=a+"";

        // Step 2: Find the length of the string
        System.out.println("Number of digits: " + b.length());
    }
}
