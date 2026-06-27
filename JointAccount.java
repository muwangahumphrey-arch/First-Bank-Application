public class JointAccount extends Account {
    private String secondNin;
    
    public JointAccount(String f, String l, String n, String e, String p, String d, String b, String secondNin) {
        super(f, l, n, e, p, d, b);
        this.secondNin = secondNin;
    }
    @Override
    public double getMinimumOpeningDeposit() {
        return 100000;
    }
    public String getSecondNin() {
        return secondNin;
    }
}