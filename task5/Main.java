package task5;


public class Main {
    public static void main(String[] args) {
        Account account = new Account(1234, "Kanan Hajiyev", 1135.0);

        try {
            account.withdraw(1500.0);
        } catch (InvalidAmountException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }

        System.out.println("Current balance: " + account.getBalance());
    }
}
