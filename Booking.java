import java.util.*;

public class Booking{
    private String customers;
    private int seats;
    public Booking(String customers,int seats){
        this.customers=customers;
        this.seats=seats;
    }
    public String getCustomer() {
        return customers;
    }
    public int getSeat(){
        return seats;
    }
    public int cost(int price){
        return seats*price;
    }
    public static void main(String[] args) {
        Booking b1 = new Booking("Girish", 2);
        Booking b2 = new Booking("Asha", 4);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the price of a seat");
        int price = sc.nextInt();
        sc.close();

        System.out.println(b1.getCustomer() + " pays " + b1.cost(price));
        System.out.println(b2.getCustomer() + " pays " + b2.cost(price));
    }
}