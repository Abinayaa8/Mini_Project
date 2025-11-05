package mini_project;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main extends JFrame {
	private ExpenseManager manager = new ExpenseManager();

    private JTextField nameField;
    private JTextField amountField;

    private DefaultTableModel tableModel;

    public Main() {
        setTitle("Shared Expense Splitter");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------------- Top Input Panel ----------------
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(new Color(225, 240, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();
        nameField.setPreferredSize(new Dimension(160, 28));

        JLabel amountLabel = new JLabel("Amount:");
        amountField = new JTextField();
        amountField.setPreferredSize(new Dimension(160, 28));

        JButton addPersonButton = new JButton("Add Person");
        addPersonButton.setBackground(new Color(100, 150, 255));

        JButton addExpenseButton = new JButton("Add Expense");
        addExpenseButton.setBackground(new Color(255, 170, 120));

        JButton showReportButton = new JButton("Show Report");
        showReportButton.setBackground(new Color(150, 255, 150));

        // Layout positions
        gbc.gridx = 0; gbc.gridy = 0; inputPanel.add(nameLabel, gbc);
        gbc.gridx = 1; inputPanel.add(nameField, gbc);
        gbc.gridx = 2; inputPanel.add(addPersonButton, gbc);

        gbc.gridx = 0; gbc.gridy = 1; inputPanel.add(amountLabel, gbc);
        gbc.gridx = 1; inputPanel.add(amountField, gbc);
        gbc.gridx = 2; inputPanel.add(addExpenseButton, gbc);

        gbc.gridx = 1; gbc.gridy = 2; inputPanel.add(showReportButton, gbc);

        add(inputPanel, BorderLayout.NORTH);

        // ---------------- Table Section ----------------
        String[] columns = {"Name", "Paid", "Share", "Balance"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(table);
        add(tableScroll, BorderLayout.CENTER);

        // ---------------- Button Actions ----------------

        addPersonButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (!name.isEmpty()) {
                manager.addPerson(name);
                nameField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Enter a name!");
            }
        });

        addExpenseButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double amount = Double.parseDouble(amountField.getText().trim());

                if (manager.personExists(name)) {
                    manager.addExpense(name, amount);
                    amountField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Person not found!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid amount!");
            }
        });

        showReportButton.addActionListener(e -> refreshTable());
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        manager.calculateShares().forEach(p ->
            tableModel.addRow(new Object[]{
                p.getName(),
                String.format("%.2f", p.getPaid()),
                String.format("%.2f", p.getShare()),
                String.format("%.2f", p.getBalance())
            })
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
