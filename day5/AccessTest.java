package day5;

import day4.Account;

public class AccessTest {
    public static void main(String[] args) {
        Account a=new Account();
        System.out.println(a.owner);
        System.out.println(a.getPin());
        System.out.println(a.balance);
    }

}
