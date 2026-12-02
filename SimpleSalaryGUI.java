import java.awt.*;
import javax.swing.*;
     
public class SimpleSalaryGUI extends JFrame {

    public SimpleSalaryGUI() {
        setTitle("Simple Salary Calculator");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        // Components
        JLabel titleLabel = new JLabel("Payroll Calculator");    
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel nameLabel = new JLabel("Employee Name:");
        JTextField nameField = new JTextField(20);

        JLabel salaryLabel = new JLabel("Basic Salary (₹):");
        JTextField salaryField = new JTextField(20);

        JButton calculateButton = new JButton("Calculate Salary");
        
        JTextArea resultArea = new JTextArea(8, 30);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);

        // Button Action
        calculateButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double basic = Double.parseDouble(salaryField.getText().trim());

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter a name.");
                    return;
                }

                // Calculations
                double hra = basic * 0.20;
                double allowance = basic * 0.10;
                double bonus = basic * 0.05;
                double deduction = basic * 0.05;
                double gross = basic + hra + allowance + bonus;
                double net = gross - deduction;

                // Display result
                resultArea.setText(
                    "Employee: " + name + "\n" +
                    "------------------------------------\n" +
                    "Basic Salary : ₹" + basic + "\n" +
                    "HRA (20%)    : ₹" + hra + "\n" +
                    "Allowances   : ₹" + allowance + "\n" +
                    "Bonus        : ₹" + bonus + "\n" +
                    "Deductions   : ₹" + deduction + "\n" +
                    "------------------------------------\n" +
                    "Net Salary   : ₹" + net
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for salary.");
            }
        });

        // Add components to frame
        add(titleLabel);
        add(nameLabel);
        add(nameField);
        add(salaryLabel);
        add(salaryField);
        add(calculateButton);
        add(scrollPane);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SimpleSalaryGUI().setVisible(true);
        });
    }
}