import java.util.Scanner; 

public class Chua{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        System.out.print("Enter your name: ");
        double WW = input.nextDouble();
        System.out.print("Enter your WW: ");
        double PT = input.nextDouble();
        System.out.print("Enter your PT: ");
        
       
        final double beforeExam = (WW * 0.20) + (PT * 0.50);
        final double exam = (75 - beforeExam) / 0.30;
        final double finalGrade = (100 * 0.30) + beforeExam;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", WW);
        System.out.printf("Performance Task: %.2f%n", PT);
        System.out.printf("Grade Before Exam: %.2f%n", beforeExam); 
        System.out.printf("Exam Score Needed: %.2f%n", exam);
        System.out.printf("Highest Possible Grade: %.2f%n", finalGrade);
        
    }
}