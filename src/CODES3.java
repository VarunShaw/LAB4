import java.util.Scanner;

interface Salary {
    double earnings(double basic);
    double deductions(double basic);
    double bonus(double basic);
}

abstract class Manager implements Salary {

    public double earnings(double basic) {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        return basic + da + hra;
    }

    public double deductions(double basic) {
        return 0.12 * basic;
    }
}

class Substaff extends Manager {

    public double bonus(double basic) {
        return 0.50 * basic;
    }
}

public class CODES3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic salary: ");
        double basic = sc.nextDouble();

        Substaff obj = new Substaff();

        System.out.println("Earnings - " + (int)obj.earnings(basic));
        System.out.println("Deduction - " + (int)obj.deductions(basic));
        System.out.println("Bonus - " + (int)obj.bonus(basic));
    }
}