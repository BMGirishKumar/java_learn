public class Pay {
    public static void main(String[] args) {
        Checkout c = new Checkout();
        c.pay(new Upi(), 100);
        c.pay(new Card(), 1000);
        c.pay(new Wallet(), 300);
    }
}

interface PaymentMethod {
    void pay(int amount);
}

class Upi implements PaymentMethod {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " by UPI");
    }
}

class Card implements PaymentMethod {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " by card");
    }
}

class Wallet implements PaymentMethod {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " by wallet");
    }
}

class Checkout {
    void pay(PaymentMethod method, int amount) {
        method.pay(amount);
    }
}