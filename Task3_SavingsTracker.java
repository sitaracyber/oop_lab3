package Lab3_oop;

import java.util.Scanner;

public class Task3_SavingsTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your monthly salary: ");
        double salary = sc.nextDouble();
        System.out.print("How much to save each month? (e.g., 0.1 for 10%): ");
        double portion_saved = sc.nextDouble();
        System.out.print("Enter the cost of your dream goal: ");
        double total_cost = sc.nextDouble();

        double portion_down_payment = 0.25;
        double down_payment_needed = portion_down_payment * total_cost;

        double current_savings = 0.0;
        int months = 0;
        double annual_return_rate = 0.04;

        while (current_savings < down_payment_needed) {
            current_savings += current_savings * (annual_return_rate / 12);
            current_savings += salary * portion_saved;
            months++;
        }

        System.out.println("Number of months: " + months);
        sc.close();
    }
}