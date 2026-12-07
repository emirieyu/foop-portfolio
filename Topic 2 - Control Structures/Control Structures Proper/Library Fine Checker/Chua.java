import java.util.Scanner; 

public class Chua{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        String borrower = input.nextLine();
        char type = input.next().charAt(0);
        int overdue = input.nextInt();
        
        System.out.println("Borrower: "+ borrower);
        System.out.println("Days overdue: "+ overdue);
        
        double ratePerDay; 
        
        if (type == 'R'){
            ratePerDay = 20.00;
        } 
        else if (type == 'F'){
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        double fine = (overdue * ratePerDay);
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100){
            System.out.println("Borrowing: Suspended");
        }
        else {
            System.out.println("Borrowing: Allowed");
        }
    }
}