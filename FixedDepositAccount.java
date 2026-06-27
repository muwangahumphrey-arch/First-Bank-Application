public class FixedDepositAccount extends Account {
    public FixedDepositAccount(String f, String l, String n, String e, String p, String d, String b) {
        super(f, l, n, e, p, d, b);
    }
    @Override
    public double getMinimumOpeningDeposit() {
        return 1000000;
    }
}