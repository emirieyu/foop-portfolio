import java.util.Scanner;

public class Chua{
    public static void main(String [] args){
        final int schoolDays = 5;
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weeklyAllowance = input.nextDouble();
        double dailyAllowance = weeklyAllowance / schoolDays;
        
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", weeklyAllowance);
        System.out.printf("Daily Allowance: P%.2f%n", dailyAllowance);
        input.close();
    }   
}