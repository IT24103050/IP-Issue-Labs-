import java.util.Scanner;

public class IT24103050Lab3Q2 {
    public static void main(String[] args) {
        Scanner salary = new Scanner(System.in);

      
        System.out.print("Enter Monthly Salary: ");
        double monthlySalary = salary.nextDouble();

        System.out.print("Enter OT Hours: ");
        double otHours = salary.nextDouble();

        System.out.print("Enter OT Hourly Rate: ");
        double otRate = salary.nextDouble();

       double otAmount = otHours * otRate;

       double totalSalary = monthlySalary + otAmount;

       System.out.println("Total Salary including OT = " + totalSalary);

        
    }
}