

package com.mycompany.test;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Test {

    public static void main(String[] args) {
        System.out.print("please input the number a : ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.print("please input the number b : ");
        int b = sc.nextInt();
        int c = a+b;
        System.out.print("The result of a + b is " + c);
    }
}
