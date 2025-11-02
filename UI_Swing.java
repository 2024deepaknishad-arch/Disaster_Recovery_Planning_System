import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;

public class UI_Swing extends JFrame {
    private Connection conn;
    private JTabbedPane tabs;
    private String[] tableNames = {
            "business_process", "resource", "recovery_site", "data_backup", "incident", "plan"
    };

    public UI_Swing() {
        conn = DBConnection.getConnection();
        setTitle("Business Continuity and Disaster Recovery Management System");
        setSize(1200, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(173, 216, 230));

        JLabel title = new JLabel("Business Continuity and Disaster Recovery Management System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setOpaque(true);
        title.setBackground(new Color(240, 248, 255));
        add(title, BorderLayout.NORTH);

        tabs = new JTabbedPane();
        for (String tableName : tableNames) {
            tabs.addTab(tableName.toUpperCase(), createTablePanel(tableName));
        }

        JButton refreshButton = new JButton("🔄 Refresh All Tabs");
        refreshButton.setBackground(new Color(70, 130, 180));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshButton.addActionListener(e -> refreshAllTabs());

        add(tabs, BorderLayout.CENTER);
        add(refreshButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createTablePanel(String tableName) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Dynamic field creation
        JPanel crudPanel = new JPanel(new FlowLayout());
        ArrayList<JTextField> fields = new ArrayList<>();
        ArrayList<String> columnNames = new ArrayList<>();

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName + " LIMIT 1");
            ResultSetMetaData rsmd = rs.getMetaData();
            int cols = rsmd.getColumnCount();

            for (int i = 1; i <= cols; i++) {
                String colName = rsmd.getColumnName(i);
                columnNames.add(colName);
                crudPanel.add(new JLabel(colName + ":"));
                JTextField tf = new JTextField(10);
                fields.add(tf);
                crudPanel.add(tf);
            }

        } catch (SQLException e) {
            crudPanel.add(new JLabel("Error loading fields."));
        }

        JButton insertBtn = new JButton("➕ Insert");
        JButton deleteBtn = new JButton("❌ Delete Selected");

        crudPanel.add(insertBtn);
        crudPanel.add(deleteBtn);

        panel.add(crudPanel, BorderLayout.SOUTH);

        loadTableData(model, tableName);

        // Insert record
        insertBtn.addActionListener(e -> {
            try {
                StringBuilder query = new StringBuilder("INSERT INTO " + tableName + " VALUES (");
                query.append("?,".repeat(columnNames.size()));
                query.deleteCharAt(query.length() - 1);
                query.append(")");

                PreparedStatement ps = conn.prepareStatement(query.toString());
                for (int i = 0; i < fields.size(); i++) {
                    ps.setString(i + 1, fields.get(i).getText());
                }
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Inserted successfully!");
                loadTableData(model, tableName);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // Delete selected row
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a row to delete.");
                return;
            }

            String keyCol = columnNames.get(0);
            Object keyValue = model.getValueAt(selectedRow, 0);

            try {
                String query = "DELETE FROM " + tableName + " WHERE " + keyCol + " = ?";
                PreparedStatement ps = conn.prepareStatement(query);
                ps.setObject(1, keyValue);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Selected record deleted!");
                loadTableData(model, tableName);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        return panel;
    }

    private void loadTableData(DefaultTableModel model, String tableName) {
        try {
            model.setRowCount(0);
            model.setColumnCount(0);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName + " LIMIT 10");

            ResultSetMetaData rsmd = rs.getMetaData();
            int cols = rsmd.getColumnCount();
            for (int i = 1; i <= cols; i++) model.addColumn(rsmd.getColumnName(i));

            while (rs.next()) {
                Object[] row = new Object[cols];
                for (int i = 1; i <= cols; i++) row[i - 1] = rs.getString(i);
                model.addRow(row);
            }
        } catch (SQLException e) {
            model.addColumn("Error");
            model.addRow(new Object[]{"No data or wrong table name"});
        }
    }

    private void refreshAllTabs() {
        for (int i = 0; i < tabs.getTabCount(); i++) {
            JPanel panel = (JPanel) tabs.getComponentAt(i);
            JScrollPane scroll = (JScrollPane) panel.getComponent(0);
            JTable table = (JTable) scroll.getViewport().getView();
            loadTableData((DefaultTableModel) table.getModel(), tableNames[i]);
        }
        JOptionPane.showMessageDialog(this, "All tabs refreshed!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UI_Swing::new);
    }
}
