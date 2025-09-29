/* Name: Mya Vargas
 Course: CNT 4714 – Fall 2025
 Assignment title: Project 1 – An Event-driven Enterprise Simulation
 Date: Sunday September 7, 2025
*/

public class storeItems {

    String ID;
    String name;
    boolean stock;
    int quantity;
    double price;
    double discount;
    double totalPrice;

    public storeItems (String id, String name, int quantity, double price)
    {
        this.ID = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;

        if(quantity <= 5 && quantity >= 9)
        {
            discount = 0.1;
            totalPrice = (price - (price * discount)) * quantity;
        }
        else if (quantity <= 10 && quantity >= 14)
        {
            discount = 0.15;
            totalPrice = (price - (price * discount)) * quantity;
        }
        else if (quantity >= 15)
        {
            discount = 0.2;
            totalPrice = (price - (price * discount)) * quantity;
        }
        else
        {
            totalPrice = price * quantity;
        }
    }

    public String getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
    
}