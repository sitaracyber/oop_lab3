package Lab3_oop;

import java.util.Scanner;

class Time {
    private double h, m, s;

    public void set_h(double h) { this.h = h; }
    public double get_h() { return this.h; }
    public void set_m(double m) { this.m = m; }
    public double get_m() { return this.m; }
    public void set_s(double s) { this.s = s; }
    public double get_s() { return this.s; }

    public void calculate_time(double seconds_till_noon) {
        double total_seconds_at_noon = 12 * 3600;
        double target_seconds = total_seconds_at_noon - seconds_till_noon;

        this.h = (int)(target_seconds / 3600);
        double remainder = target_seconds % 3600;
        this.m = (int)(remainder / 60);
        this.s = remainder % 60;
    }
}

public class Task2_TimeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Time t = new Time();

        System.out.print("Enter seconds until noon: ");
        double seconds = sc.nextDouble();
        t.calculate_time(seconds);

        System.out.println("Time is: " + (int)t.get_h() + ":" + (int)t.get_m() + ":" + (int)t.get_s());
        sc.close();
    }
}