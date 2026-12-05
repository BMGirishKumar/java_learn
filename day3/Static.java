public class Static {
    static int totalAccounts = 0;
    String owner;
    int balance;

    Static(String owner, int balance) {
        this.owner = owner;
        this.balance = balance;
        totalAccounts++;
    }

    static void showTotal() {
        System.out.println("Total accounts: " + totalAccounts);
    }

    public static void main(String[] args) {
        Static a = new Static("Girish", 1000);
        Static b = new Static("Asha", 500);

        a.balance = a.balance + 200;
        System.out.println(a.balance);
        System.out.println(b.balance);

        Static.showTotal();

        int local = 5;
        System.out.println(local);

        Static c = null;
        System.out.println(c.balance);
    }
}