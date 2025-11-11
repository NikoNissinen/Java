
public class YourFirstAccount {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // Write your program here
        Account testAccount = new Account("test", 100.00);
        testAccount.deposit(20.0);
        
        System.out.println(testAccount);
    }
}
