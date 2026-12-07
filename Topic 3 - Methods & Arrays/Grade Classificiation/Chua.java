import java.util.Scanner;

    public class Chua{
        public static void main(String [] args){
            Scanner input = new Scanner(System.in);
            int numberofGrades = input.nextInt();
            int pass = 0;
            int fail = 0;
            int grade;
            
            for (int i = 1; i <= numberofGrades; i++) {
               grade = input.nextInt();
                
                if (grade >= 75){
                    pass++;
                } else {
                    fail++;
                }
            }

            System.out.println("Results: ");
            System.out.println("Pass: " + pass );
            System.out.println("Fail: " + fail);
            
            
        }
    }