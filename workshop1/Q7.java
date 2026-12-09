package workshop1;

import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the principal amount: ");
        double principal = input.nextDouble();
        System.out.print("Enter the rate of interest (%): ");
        double rate = input.nextDouble();
        System.out.print("Enter the time period (years): ");
        double time = input.nextDouble();
        double interest = (principal * rate * time) / 100;
        System.out.println("Simple interest: " + interest);
        input.close();
    }
}
