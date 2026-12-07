import java.util.Scanner; 

public class Chua{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        String item = input.nextLine();
        double price = input.nextDouble();
        int stock = input.nextInt();
        double newprice = input.nextDouble();
        
        CoopItem stud = new CoopItem(item, price, stock);
        
        stud.getItem();
        stud.getPrice();
        stud.getStock();
        stud.showInfo();
        stud.getNewPrice();
        stud.showInfo();

    }
}

