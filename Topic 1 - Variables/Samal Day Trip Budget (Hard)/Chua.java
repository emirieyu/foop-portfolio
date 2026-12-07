import java.util.Scanner; 

public class Chua{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double fare = 30.00;
        double entrance = 150.00;
        double cottage = 1500.00;
        
        String leader = input.nextLine();
        System.out.print("");
        int people = input.nextInt();
        System.out.print("");
        int travelTime = input.nextInt();
        System.out.print("");
        double budget = input.nextDouble();
        System.out.print("");
        
        double boatfare = (fare * 2 * people);
        double entranceFee = entrance * people; 
        double total = boatfare + entranceFee + cottage;
        double perPerson = total / people;
        int hours = travelTime / 60;
        int minutes = travelTime % 60;
        boolean withbudget = perPerson <= budget;
        
        String amount = "Amount (P)";
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader:%s%n", leader);
        System.out.printf("Group Size: %d%n", people);
        
        System.out.printf("%-14s", "Item");
        System.out.printf("%14s%n", "Amount (P)");
        System.out.printf("%-14s%12.2f%n","Boat Fare", boatfare);
        System.out.printf("%-14s%12.2f%n","Entrance Fee", entranceFee);
        System.out.printf("%-14s%12.2f%n","Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n","Per Person", perPerson);
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min ");
        System.out.printf("Within Budget: %b", withbudget);
        
    }   
    
}