// Name: Nsiah Priscilla Owusuwaa | Student ID: 22450985 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0557654321", "5678");

        System.out.println("Valid deposit: " + ama.deposit(7000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 1000, "1234"));
        System.out.println("Withdrawal above balance: " + kojo.withdraw(10000, "5678"));

        // Ama has withdrawn GHS 1,500 so far. This request would take her
        // daily total above GHS 5,000.
        System.out.println("Withdrawal breaking daily limit: "
                + ama.withdraw(4000, "1234"));

        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Invalid User", "12345", "1111");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid phone caught: " + exception.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kojo);
    }
}
