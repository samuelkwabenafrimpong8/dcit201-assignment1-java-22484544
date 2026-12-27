public class WalletTest {
    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Nanah", "0543765898", "1834");
        MoMoWallet wallet2 = new MoMoWallet("Kay", "0542818703", "9568");

        // Deposit tests
        System.out.println(wallet1.deposit(2000));
        System.out.println(wallet2.deposit(-100));
        System.out.println();

        // Withdrawal tests
        System.out.println(wallet1.withdraw(300, "1634"));
        System.out.println(wallet1.withdraw(400, "1834"));
        System.out.println();

        // Transfer tests
        System.out.println(wallet1.transfer(wallet2, 200, "1834"));
        System.out.println(wallet2.transfer(wallet1, 200, "9568"));
        System.out.println();

        // Withdrawal exceeding balance
        System.out.println(wallet1.withdraw(3000, "1834"));

        // Test PIN change
        System.out.println("PIN change test:");
        System.out.println(wallet1.changePin("1834", "4321"));
        System.out.println(wallet1.withdraw(100, "1834")); // Old PIN: false
        System.out.println(wallet1.withdraw(100, "4321")); // New PIN: true

        // Test invalid phone number
        System.out.println("Invalid phone number test:");

        try {
            MoMoWallet invalidWallet = new MoMoWallet("John", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(wallet1.transfer(wallet1, 100, "4321"));
        System.out.println(wallet1.transfer(null, 100, "4321"));

        // Display final wallet details
        System.out.println("Final wallet details:");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Nanah's transaction count: " + wallet1.getTransactionCount());
        System.out.println("Kay's transaction count: " + wallet2.getTransactionCount());

        // Daily withdrawal limit test
        MoMoWallet wallet3 = new MoMoWallet("John", "0241234567", "1111");
        System.out.println("Daily limit test:");
        System.out.println(wallet3.deposit(6000));
        System.out.println(wallet3.withdraw(4000, "1111"));
        System.out.println(wallet3.withdraw(1500, "1111"));
        System.out.println(wallet3);

    }
}