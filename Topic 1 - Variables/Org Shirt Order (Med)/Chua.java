import java.util.Scanner; 

public class Chua {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        int quantity = input.nextInt();
        System.out.print("");
        input.nextLine();
        String buyer = input.nextLine();
        System.out.print("");
        char size = input.next().charAt(0);
        System.out.print("");
        double paid = input.nextDouble();
        System.out.print("");
        
        double cost = 285; 
        int packs = quantity / 5;
        int loose = quantity % 5; 
        double total = quantity * cost;
        double balance = total - paid; 
        int percent = (int) ((paid * 100) / total); 
        boolean fullyPaid = paid >= total; 
        
        System.out.printf("Buyer: %s%n", buyer);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", quantity);
        System.out.printf("Packs of 5: %d%n", packs);
        System.out.printf("Loose Shirts: %d%n", loose);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percent);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
     
    }
}