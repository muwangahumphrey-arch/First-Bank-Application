import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class BankForm extends JFrame {

    private JLabel lblTitle, lblFirstName, lblLastName, lblNIN, lblSecondNIN, lblEmail, lblConfirmEmail, lblPhone, lblDeposit, lblPin, lblConfirmPin, lblDOB, lblAccountType, lblBranch;
    private JTextField txtFirstName, txtLastName, txtNIN, txtSecondNIN, txtEmail, txtConfirmEmail, txtPhone, txtDeposit, txtPin, txtConfirmPin;
    private JComboBox<String> cmbYear, cmbMonth, cmbDay, cmbAccountType, cmbBranch;
    private JButton btnSubmit, btnReset;
    private JTextArea txtSummaryArea;
    private JScrollPane scrollPane;

    public BankForm() {
        createFormComponents();
        populateComboBoxes();
        updateDaysDropdown();
    }

    private void createFormComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("First Bank Uganda Account Management System");
        setSize(750, 700);
        setLayout(null);
        setLocationRelativeTo(null);

        lblTitle = new JLabel("FIRST BANK UGANDA - NEW ACCOUNT APPLICATION");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setBounds(20, 20, 700, 30);
        add(lblTitle);

        lblFirstName = new JLabel("First Name:");
        lblFirstName.setBounds(40, 80, 120, 25);
        add(lblFirstName);

        txtFirstName = new JTextField();
        txtFirstName.setBounds(160, 80, 180, 25);
        add(txtFirstName);

        lblLastName = new JLabel("Last Name:");
        lblLastName.setBounds(380, 80, 120, 25);
        add(lblLastName);

        txtLastName = new JTextField();
        txtLastName.setBounds(500, 80, 180, 25);
        add(txtLastName);

        lblNIN = new JLabel("National ID (NIN):");
        lblNIN.setBounds(40, 120, 120, 25);
        add(lblNIN);

        txtNIN = new JTextField();
        txtNIN.setBounds(160, 120, 180, 25);
        add(txtNIN);

        lblSecondNIN = new JLabel("Second NIN (Joint):");
        lblSecondNIN.setBounds(380, 120, 120, 25);
        add(lblSecondNIN);

        txtSecondNIN = new JTextField();
        txtSecondNIN.setBounds(500, 120, 180, 25);
        add(txtSecondNIN);

        lblEmail = new JLabel("Email Address:");
        lblEmail.setBounds(40, 160, 120, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(160, 160, 180, 25);
        add(txtEmail);

        lblConfirmEmail = new JLabel("Confirm Email:");
        lblConfirmEmail.setBounds(380, 160, 120, 25);
        add(lblConfirmEmail);

        txtConfirmEmail = new JTextField();
        txtConfirmEmail.setBounds(500, 160, 180, 25);
        add(txtConfirmEmail);

        lblPhone = new JLabel("Phone (+256...):");
        lblPhone.setBounds(40, 200, 120, 25);
        add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(160, 200, 180, 25);
        add(txtPhone);

        lblDeposit = new JLabel("Opening Deposit:");
        lblDeposit.setBounds(380, 200, 120, 25);
        add(lblDeposit);

        txtDeposit = new JTextField();
        txtDeposit.setBounds(500, 200, 180, 25);
        add(txtDeposit);

        lblPin = new JLabel("Account PIN:");
        lblPin.setBounds(40, 240, 120, 25);
        add(lblPin);

        txtPin = new JTextField();
        txtPin.setBounds(160, 240, 180, 25);
        add(txtPin);

        lblConfirmPin = new JLabel("Confirm PIN:");
        lblConfirmPin.setBounds(380, 240, 120, 25);
        add(lblConfirmPin);

        txtConfirmPin = new JTextField();
        txtConfirmPin.setBounds(500, 240, 180, 25);
        add(txtConfirmPin);

        lblDOB = new JLabel("Date of Birth:");
        lblDOB.setBounds(40, 290, 120, 25);
        add(lblDOB);

        cmbYear = new JComboBox<>();
        cmbYear.setBounds(160, 290, 80, 25);
        cmbYear.addActionListener(evt -> updateDaysDropdown());
        add(cmbYear);

        cmbMonth = new JComboBox<>();
        cmbMonth.setBounds(250, 290, 60, 25);
        cmbMonth.addActionListener(evt -> updateDaysDropdown());
        add(cmbMonth);

        cmbDay = new JComboBox<>();
        cmbDay.setBounds(320, 290, 60, 25);
        add(cmbDay);

        lblAccountType = new JLabel("Account Type:");
        lblAccountType.setBounds(40, 340, 120, 25);
        add(lblAccountType);

        cmbAccountType = new JComboBox<>();
        cmbAccountType.setBounds(160, 340, 180, 25);
        add(cmbAccountType);

        lblBranch = new JLabel("Select Branch:");
        lblBranch.setBounds(380, 340, 120, 25);
        add(lblBranch);

        cmbBranch = new JComboBox<>();
        cmbBranch.setBounds(500, 340, 180, 25);
        add(cmbBranch);

        btnSubmit = new JButton("Submit Application");
        btnSubmit.setBounds(200, 400, 160, 35);
        btnSubmit.setFont(new Font("Arial", Font.BOLD, 12));
        btnSubmit.addActionListener(evt -> processFormSubmission());
        add(btnSubmit);

        btnReset = new JButton("Reset Fields");
        btnReset.setBounds(390, 400, 140, 35);
        btnReset.addActionListener(evt -> resetFormFields());
        add(btnReset);

        txtSummaryArea = new JTextArea();
        txtSummaryArea.setEditable(false);
        txtSummaryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtSummaryArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        scrollPane = new JScrollPane(txtSummaryArea);
        scrollPane.setBounds(40, 470, 640, 140);
        add(scrollPane);
    }

    private void populateComboBoxes() {
        cmbYear.removeAllItems();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = currentYear; i >= currentYear - 100; i--) {
            cmbYear.addItem(String.valueOf(i));
        }

        cmbMonth.removeAllItems();
        for (int i = 1; i <= 12; i++) {
            cmbMonth.addItem(String.format("%02d", i));
        }

        cmbAccountType.removeAllItems();
        cmbAccountType.addItem("Savings");
        cmbAccountType.addItem("Current");
        cmbAccountType.addItem("Fixed Deposit");
        cmbAccountType.addItem("Student");
        cmbAccountType.addItem("Joint");

        cmbBranch.removeAllItems();
        cmbBranch.addItem("Kampala");
        cmbBranch.addItem("Gulu");
        cmbBranch.addItem("Mbarara");
        cmbBranch.addItem("Jinja");
        cmbBranch.addItem("Mbale");
    }

    private void updateDaysDropdown() {
        if (cmbYear.getSelectedItem() == null || cmbMonth.getSelectedItem() == null) {
            return;
        }
        int year = Integer.parseInt(cmbYear.getSelectedItem().toString());
        int month = Integer.parseInt(cmbMonth.getSelectedItem().toString());

        int days = 31;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        } else if (month == 2) {
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                days = 29;
            } else {
                days = 28;
            }
        }

        Object currentSelected = cmbDay.getSelectedItem();
        cmbDay.removeAllItems();
        for (int i = 1; i <= days; i++) {
            cmbDay.addItem(String.format("%02d", i));
        }
        if (currentSelected != null) {
            cmbDay.setSelectedItem(currentSelected);
        }
    }

    private void resetFormFields() {
        txtFirstName.setText("");
        txtLastName.setText("");
        txtNIN.setText("");
        txtSecondNIN.setText("");
        txtEmail.setText("");
        txtConfirmEmail.setText("");
        txtPhone.setText("");
        txtDeposit.setText("");
        txtPin.setText("");
        txtConfirmPin.setText("");
        txtSummaryArea.setText("");
        cmbYear.setSelectedIndex(0);
        cmbMonth.setSelectedIndex(0);
        cmbAccountType.setSelectedIndex(0);
        cmbBranch.setSelectedIndex(0);
        updateDaysDropdown();
    }

    private void processFormSubmission() {
        StringBuilder errors = new StringBuilder();

        String fName = txtFirstName.getText().trim();
        String lName = txtLastName.getText().trim();
        String nin = txtNIN.getText().trim();
        String secondNin = txtSecondNIN.getText().trim();
        String email = txtEmail.getText().trim();
        String confEmail = txtConfirmEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String depositStr = txtDeposit.getText().trim();
        String pin = txtPin.getText().trim();
        String confPin = txtConfirmPin.getText().trim();

        if (!fName.matches("[a-zA-Z]{2,30}")) errors.append("- Invalid First Name (letters only, 2-30 chars).\n");
        if (!lName.matches("[a-zA-Z]{2,30}")) errors.append("- Invalid Last Name (letters only, 2-30 chars).\n");
        if (!nin.matches("[A-Z0-9]{14}")) errors.append("- NIN must be exactly 14 Alphanumeric Chars.\n");
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) errors.append("- Format error in Email.\n");
        if (!email.equalsIgnoreCase(confEmail)) errors.append("- Confirmation email field mismatch.\n");
        if (!phone.matches("\\+256\\d{9}")) errors.append("- Phone must be formatted: +256XXXXXXXXX.\n");
        if (!pin.matches("\\d{4,6}")) errors.append("- PIN must be between 4 to 6 numeric digits.\n");
        if (!pin.equals(confPin)) errors.append("- Confirmation PIN field mismatch.\n");
        if (pin.equals("0000") || pin.equals("1111") || pin.equals("2222") || pin.equals("3333") || pin.equals("4444") || pin.equals("5555") || pin.equals("6666") || pin.equals("7777") || pin.equals("8888") || pin.equals("9999")) {
            errors.append("- PIN contains sequential repeating entries.\n");
        }

        String dobStr = cmbYear.getSelectedItem().toString() + "-" + cmbMonth.getSelectedItem().toString() + "-" + cmbDay.getSelectedItem().toString();
        int yearSelected = Integer.parseInt(cmbYear.getSelectedItem().toString());
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        int age = currentYear - yearSelected;

        if (age < 18 || age > 75) {
            errors.append("- Account holder age scale restrictions out of bounds (18-75).\n");
        }

        String typeSelected = cmbAccountType.getSelectedItem().toString();
        String branchSelected = cmbBranch.getSelectedItem().toString();

        if (typeSelected.equals("Student") && (age < 18 || age > 25)) {
            errors.append("- Student Accounts require age brackets between 18-25.\n");
        }
        if (typeSelected.equals("Joint") && !secondNin.matches("[A-Z0-9]{14}")) {
            errors.append("- Joint Accounts require a valid secondary 14-char alphanumeric NIN.\n");
        }

        double depositValue = 0;
        try {
            depositValue = Double.parseDouble(depositStr);
        } catch (NumberFormatException e) {
            errors.append("- Opening Deposit must contain valid numeric format value parameters.\n");
        }

        Account accountObject = null;
        if (typeSelected.equals("Savings")) {
            accountObject = new SavingsAccount(fName, lName, nin, email, phone, dobStr, branchSelected);
        } else if (typeSelected.equals("Current")) {
            accountObject = new CurrentAccount(fName, lName, nin, email, phone, dobStr, branchSelected);
        } else if (typeSelected.equals("Fixed Deposit")) {
            accountObject = new FixedDepositAccount(fName, lName, nin, email, phone, dobStr, branchSelected);
        } else if (typeSelected.equals("Student")) {
            accountObject = new StudentAccount(fName, lName, nin, email, phone, dobStr, branchSelected);
        } else if (typeSelected.equals("Joint")) {
            accountObject = new JointAccount(fName, lName, nin, email, phone, dobStr, branchSelected, secondNin);
        }

        if (accountObject != null && depositValue < accountObject.getMinimumOpeningDeposit()) {
            errors.append("- Insufficient Opening Deposit for selected profile tier structure. Minimum is: " + accountObject.getMinimumOpeningDeposit() + "\n");
        }

        if (errors.length() > 0) {
            JOptionPane.showMessageDialog(this, errors.toString(), "Input Validation Discrepancy Found", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String bCode = branchSelected.substring(0, 3).toUpperCase();
        int runningCounter = 1;

        String runningDir = System.getProperty("user.dir");
String dbUrl = "jdbc:ucanaccess://" + runningDir + "/FirstBankDB.accdb";
        Connection conn = null;
        PreparedStatement psCount = null;
        PreparedStatement psInsert = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(dbUrl);
            String countQuery = "SELECT COUNT(*) FROM Accounts WHERE Branch = ? AND AccountNumber LIKE ?";
            psCount = conn.prepareStatement(countQuery);
            psCount.setString(1, branchSelected);
            psCount.setString(2, bCode + "-" + currentYear + "-%");
            rs = psCount.executeQuery();
            if (rs.next()) {
                runningCounter = rs.getInt(1) + 1;
            }

            String accNo = String.format("%s-%d-%06d", bCode, currentYear, runningCounter);

            String insertQuery = "INSERT INTO Accounts (AccountNumber, FirstName, LastName, NIN, Email, PhoneNumber, DOB, AccountType, Branch, OpeningDeposit) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            psInsert = conn.prepareStatement(insertQuery);
            psInsert.setString(1, accNo);
            psInsert.setString(2, accountObject.getFirstName());
            psInsert.setString(3, accountObject.getLastName());
            psInsert.setString(4, accountObject.getNin());
            psInsert.setString(5, accountObject.getEmail());
            psInsert.setString(6, accountObject.getPhoneNumber());
            psInsert.setString(7, accountObject.getDob());
            psInsert.setString(8, typeSelected);
            psInsert.setString(9, accountObject.getBranch());
            psInsert.setDouble(10, depositValue);
            psInsert.executeUpdate();

            String displaySummary = String.format("ACC: %s | %s %s | %s | %s | DOB %s | %s | Deposit %,.0f | %s",
                    accNo, accountObject.getFirstName(), accountObject.getLastName(), typeSelected, branchSelected, accountObject.getDob(), accountObject.getPhoneNumber(), depositValue, accountObject.getEmail());
            txtSummaryArea.setText(displaySummary);
            JOptionPane.showMessageDialog(this, "Account Record Saved and Registered Successfully.");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Engine Connector Error: " + ex.getMessage(), "System Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (psCount != null) psCount.close(); } catch (Exception e) {}
            try { if (psInsert != null) psInsert.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new BankForm().setVisible(true));
    }
}