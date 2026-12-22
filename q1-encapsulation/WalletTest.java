// Name: Ackah Anthony Yamekeh
// Student ID: 22472709
// Question 2: Inheritance


public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0551234567", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(-100));

        System.out.println("Wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(1000, "1234"));

        System.out.println("Transfer: " + ama.transfer(kojo, 500, "1234"));
        System.out.println("Ama balance after transfer: " + ama.getBalance());
        System.out.println("Kojo balance after transfer: " + kojo.getBalance());
        System.out.println("More than balance: " + ama.withdraw(8000, "1234"));

        // Ama has enough balance, but has already withdrawn 1500 today.
        System.out.println("Over daily limit: " + ama.withdraw(4000, "1234"));

        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "4321"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "4321"));
        System.out.println("PIN change with wrong old PIN: " + ama.changePin("0000", "1111"));
        System.out.println("Withdrawal with old PIN: " + ama.withdraw(100, "1234"));
        System.out.println("Withdrawal with new PIN: " + ama.withdraw(100, "4321"));

        try {
            MoMoWallet invalid = new MoMoWallet("Test", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kojo);
    }
}
