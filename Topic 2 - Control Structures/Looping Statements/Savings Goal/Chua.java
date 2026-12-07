import java.util.Scanner; 

    public class Chua{
        public static void main(String [] args){
            Scanner input = new Scanner(System.in);
            
            String itemName = input.nextLine();
            double itemPrice = input.nextDouble();
            double weeklySavings = input.nextDouble();
            
            double totalSaved = 0;
            int weeks = 0;
            
            while(totalSaved < itemPrice){
                weeks++;
                totalSaved += weeklySavings;
                System.out.printf("Week %d: P%.2f%n", weeks, totalSaved);
            }
            
            double money = totalSaved - itemPrice;
            
            System.out.println("Item: " + itemName);
            System.out.println("Weeks Needed: " + weeks);
            System.out.printf("Extra Money: P%.2f%n", money);
            
            input.close();
            
            
        }
    }