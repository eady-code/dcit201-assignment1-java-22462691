// Name: Elim Abeiku Aduayaw
// Student ID: 22462691
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Deposit 0: " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 500 with wrong PIN: " + ama.withdraw(500, "0000"));
        System.out.println("Withdraw 500 with correct PIN: " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw 0: " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw 9000 (more than balance): " + ama.withdraw(9000, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));

        // Ama has used 1500 of the 5000 limit, so only 3500 is left for today
        System.out.println("--- Daily limit ---");
        System.out.println("Balance before: " + ama.getBalance());
        System.out.println("Withdraw 4000 (breaks daily limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Withdraw 3500 (reaches the limit exactly): " + ama.withdraw(3500, "1234"));

        System.out.println("--- PIN change ---");
        System.out.println("Change PIN with wrong old PIN: " + kofi.changePin("1111", "5678"));
        System.out.println("Change PIN to 56 (not 4 digits): " + kofi.changePin("4321", "56"));
        System.out.println("Change PIN to 5678: " + kofi.changePin("4321", "5678"));
        System.out.println("Withdraw 100 with old PIN: " + kofi.withdraw(100, "4321"));
        System.out.println("Withdraw 100 with new PIN: " + kofi.withdraw(100, "5678"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Yaw Owusu", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw Owusu", "0201112223", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | Transactions: " + kofi.getTransactionCount());
    }
}
