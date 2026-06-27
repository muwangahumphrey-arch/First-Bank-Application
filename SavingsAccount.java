public class SavingsAccount extends Account {
    public SavingsAccount(String f, String l, String n, String e, String p, String d, String b) {
        super(f, l, n, e, p, d, b);
    }
    @Override
    public double getMinimumOpeningDeposit() {
        return 50000;
    }
}