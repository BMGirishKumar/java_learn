import java.util.*;

import day3.String;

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
        Booking b3 = new PremiumBooking("Ravi", 3);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the price of a seat");
        int price = sc.nextInt();
        sc.close();
        Booking[] all = { b1, b2, b3 };
        for (Booking b : all) {
            System.out.println(b.getCustomer() + " pays " + b.cost(price));
        }
    }
}

class PremiumBooking extends Booking{
    public PremiumBooking(String customers,int seats){
        super(customers,seats);
    }
    @Override 
    public int cost(int price){
        int total=super.cost(price);
        return total-total/10;
    }
}