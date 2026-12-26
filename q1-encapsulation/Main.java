// Henry Ofosuhene 22490019 q1-encapsulation
public class Main {

    public static void main(String[] args) {
        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("John Mensah", "0559876543", "5678");

        System.out.println("Deposit GHS 3000: " + wallet1.deposit(3000));
        System.out.println("Deposit GHS 2000: " + wallet1.deposit(2000));
        System.out.println("Withdraw GHS 500: "
                + wallet1.withdraw(500, "1234"));
        System.out.println("Transfer GHS 1000: "
                + wallet1.transfer(wallet2, 1000, "1234"));
        System.out.println("Change PIN: "
                + wallet1.changePin("1234", "4321"));

        System.out.println();
        System.out.println("WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println();
        System.out.println("TRANSACTION COUNTS");
        System.out.println("Ama: " + wallet1.getTransactionCount());
        System.out.println("John: " + wallet2.getTransactionCount());

        System.out.println();
        System.out.println("ADDITIONAL VALIDATION TESTS");
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(100, "0000"));
        System.out.println("Zero deposit: " + wallet1.deposit(0));
        System.out.println("Transfer to same wallet: "
                + wallet1.transfer(wallet1, 100, "4321"));
        System.out.println("Withdrawal above daily limit: "
                + wallet1.withdraw(5000, "4321"));
    }
}
