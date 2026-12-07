import java.util.Scanner; 

    public class Chua{
        public static void main(String [] args){
            
            final double price = 15.00;
            final int soldOut = 120;
            Scanner input = new Scanner(System.in);
            int days = input.nextInt();
            
            int totalPieces = 0;
            int soldoutDays = 0;
            int day = 1;
            while (day <= days) {
                int pieces = input.nextInt();
                System.out.println("Day " + days + ": " + pieces + " pieces");
                totalPieces += pieces;
                if (pieces >= soldOut){
                    soldoutDays++;
                }
                day++;
            }
                double sales = totalPieces * price;
                double average = (double) totalPieces / days;
                System.out.println("Total Pieces: " + totalPieces);
                System.out.printf("Total Sales: P%.2f%n", sales);
                System.out.printf("Average per Day: %.2f%n", average);
                System.out.println("Sold-Out Days: " + soldoutDays);
                input.close();
            
        }
    }