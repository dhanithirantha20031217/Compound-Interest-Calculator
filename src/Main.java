import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        double principle;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter the Principle amount: ");
        principle = scan.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate = scan.nextDouble()/100;

        System.out.print("Enter the # of thime compounded per year: ");
        timesCompounded = scan.nextInt();

        System.out.print("Enter the # of years: ");
        years = scan.nextInt();

        amount = principle * Math.pow(1+rate / timesCompounded , timesCompounded * years);

        System.out.printf("The amount after %d years is $%.2f\n", years, amount);

        scan.close();

    }
}