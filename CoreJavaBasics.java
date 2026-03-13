package PA303_2_1;

import java.sql.SQLOutput;
import java.util.Scanner;

public class CoreJavaBasics {
    public static void main(String[] args) {
        problem1();

        problem2();

        int num5 = 20;
        int num6 = 3;
        int total = num5 + num6;
        System.out.println("sum: " + (total));

        double num7 = 20.0;
        int num8 = 3;
        double tots = num7 / num8;
        System.out.println(" Quotient: " + (tots));

        double num9 = 10.5;
        double num10 = 2.3;
        double toll = num9 / num10;

        System.out.println("Quotient: " + (toll));

        double myDouble = 4.56;
        int myInt = (int) myDouble;
        System.out.println(myInt);


        int x;
        int y;
        x = 5;
        y = 6;
        double q;
        q = y / x;
        System.out.println("Quotient " + (q));

        q = (double) y / x;
        System.out.println(q);


    }

    public static void problem1() {
        int num1 = 15;
        int num2 = 10;
        int sum = num1 + num2;
        System.out.println("sum" + (sum));
    }

    public static void problem2() {
        double num1 = 10.0;
        double num2 = 3.5;
        double sum = num1 + num2;
        System.out.println("sum" + (sum));


        final int PUPPY = 30;
        double radius = 10.0;
        double area = PUPPY * radius;
        System.out.println("The area of the circle is: " + area);

        double coffee;
        double muffin;
        int tea;
        coffee = 4.35;
        muffin = 3.25;
        tea = 2;
        double purchaseAmount = coffee + muffin + tea;
        double total_sale;
        final double Sales_Tax = .06;
        double total_tax = Sales_Tax * purchaseAmount;
        total_sale = purchaseAmount + total_tax;







    }
}
;


