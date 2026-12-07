public class CoopItem {
    private String item;
    private double price;
    private int stock;
    private double newPrice; 

public CoopItem(String item, double price, int stock){
    this.item = item;
    this.price = price;
    this.stock = stock;
}

public void showInfo(){
    System.out.printf("Item: %s%nPrice: P%.2f%nStock: %d%n", item, price, stock);
}

//Setters
    public void setItem(String item){
        this.item = item;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public void setStock(int stock){
        this.stock = stock; 
    }
    public void setNewPrice(double newPrice){
        this.newPrice = newPrice;
    }
        
//Getters
        public String getItem(){
        return item;
    }
        public double getPrice(){
        return price;
    }
        public int getStock(){
        return stock;
    }
}