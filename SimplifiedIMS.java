import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.io.Serializable;

public class SimplifiedIMS extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable productsTable;
    private JTable suppliersTable;
    private JTable customersTable;
    
    private DefaultTableModel productsModel;
    private DefaultTableModel suppliersModel;
    private DefaultTableModel customersModel;
    
    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<Supplier> suppliers = new ArrayList<>();
    private ArrayList<Customer> customers = new ArrayList<>();

    public SimplifiedIMS() {
        setTitle("Inventory Management System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        loadData();
        initUI();
    }

    private void initUI() {
        tabbedPane = new JTabbedPane();
        
        // Products Tab
        JPanel productsPanel = createProductsPanel();
        tabbedPane.addTab("Products", productsPanel);
        
        // Suppliers Tab
        JPanel suppliersPanel = createSuppliersPanel();
        tabbedPane.addTab("Suppliers", suppliersPanel);
        
        // Customers Tab
        JPanel customersPanel = createCustomersPanel();
        tabbedPane.addTab("Customers", customersPanel);
        
        // Stocks Tab
        JPanel stocksPanel = createStocksPanel();
        tabbedPane.addTab("Current Stocks", stocksPanel);
        
        add(tabbedPane);
        setVisible(true);
    }

    private JPanel createProductsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"Product Code", "Product Name", "Cost Price", "Selling Price", "Brand"};
        productsModel = new DefaultTableModel(columns, 0);
        productsTable = new JTable(productsModel);
        
        refreshProductsTable();
        
        JScrollPane scrollPane = new JScrollPane(productsTable);
        
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add Product");
        JButton editBtn = new JButton("Edit Product");
        JButton deleteBtn = new JButton("Delete Product");
        
        addBtn.addActionListener(e -> addProduct());
        editBtn.addActionListener(e -> editProduct());
        deleteBtn.addActionListener(e -> deleteProduct());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    private JPanel createSuppliersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"Supplier Code", "Full Name", "Email", "Phone"};
        suppliersModel = new DefaultTableModel(columns, 0);
        suppliersTable = new JTable(suppliersModel);
        
        refreshSuppliersTable();
        
        JScrollPane scrollPane = new JScrollPane(suppliersTable);
        
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add Supplier");
        JButton editBtn = new JButton("Edit Supplier");
        JButton deleteBtn = new JButton("Delete Supplier");
        
        addBtn.addActionListener(e -> addSupplier());
        editBtn.addActionListener(e -> editSupplier());
        deleteBtn.addActionListener(e -> deleteSupplier());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    private JPanel createCustomersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"Customer Code", "Full Name", "Email", "Phone"};
        customersModel = new DefaultTableModel(columns, 0);
        customersTable = new JTable(customersModel);
        
        refreshCustomersTable();
        
        JScrollPane scrollPane = new JScrollPane(customersTable);
        
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add Customer");
        JButton editBtn = new JButton("Edit Customer");
        JButton deleteBtn = new JButton("Delete Customer");
        
        addBtn.addActionListener(e -> addCustomer());
        editBtn.addActionListener(e -> editCustomer());
        deleteBtn.addActionListener(e -> deleteCustomer());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    private JPanel createStocksPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JTextArea stocksArea = new JTextArea();
        stocksArea.setEditable(false);
        
        StringBuilder stockInfo = new StringBuilder();
        stockInfo.append("CURRENT STOCKS REPORT\n");
        stockInfo.append("====================\n\n");
        
        for (Product p : products) {
            stockInfo.append("Product: ").append(p.productName).append("\n");
            stockInfo.append("  Code: ").append(p.productCode).append("\n");
            stockInfo.append("  Quantity: ").append(p.quantity).append("\n");
            stockInfo.append("  Cost Price: ").append(p.costPrice).append("\n");
            stockInfo.append("  Selling Price: ").append(p.sellingPrice).append("\n\n");
        }
        
        stocksArea.setText(stockInfo.toString());
        
        JScrollPane scrollPane = new JScrollPane(stocksArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private void addProduct() {
        JDialog dialog = new JDialog(this, "Add Product", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField codeField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField costField = new JTextField();
        JTextField sellingField = new JTextField();
        JTextField brandField = new JTextField();
        JTextField quantityField = new JTextField();
        
        panel.add(new JLabel("Product Code:"));
        panel.add(codeField);
        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Cost Price:"));
        panel.add(costField);
        panel.add(new JLabel("Selling Price:"));
        panel.add(sellingField);
        panel.add(new JLabel("Brand:"));
        panel.add(brandField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);
        
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> {
            try {
                Product p = new Product();
                p.productCode = codeField.getText();
                p.productName = nameField.getText();
                p.costPrice = Double.parseDouble(costField.getText());
                p.sellingPrice = Double.parseDouble(sellingField.getText());
                p.brand = brandField.getText();
                p.quantity = Integer.parseInt(quantityField.getText());
                
                products.add(p);
                saveData();
                refreshProductsTable();
                dialog.dispose();
                saveProductsNotification();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        panel.add(saveBtn);
        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void editProduct() {
        int row = productsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a product to edit");
            return;
        }
        
        Product p = products.get(row);
        JDialog dialog = new JDialog(this, "Edit Product", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField codeField = new JTextField(p.productCode);
        JTextField nameField = new JTextField(p.productName);
        JTextField costField = new JTextField(String.valueOf(p.costPrice));
        JTextField sellingField = new JTextField(String.valueOf(p.sellingPrice));
        JTextField brandField = new JTextField(p.brand);
        JTextField quantityField = new JTextField(String.valueOf(p.quantity));
        
        panel.add(new JLabel("Product Code:"));
        panel.add(codeField);
        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Cost Price:"));
        panel.add(costField);
        panel.add(new JLabel("Selling Price:"));
        panel.add(sellingField);
        panel.add(new JLabel("Brand:"));
        panel.add(brandField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);
        
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> {
            try {
                p.productCode = codeField.getText();
                p.productName = nameField.getText();
                p.costPrice = Double.parseDouble(costField.getText());
                p.sellingPrice = Double.parseDouble(sellingField.getText());
                p.brand = brandField.getText();
                p.quantity = Integer.parseInt(quantityField.getText());
                
                saveData();
                refreshProductsTable();
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        panel.add(saveBtn);
        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void deleteProduct() {
        int row = productsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this product?");
        if (confirm == JOptionPane.YES_OPTION) {
            products.remove(row);
            saveData();
            refreshProductsTable();
        }
    }

    private void addSupplier() {
        JDialog dialog = new JDialog(this, "Add Supplier", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField codeField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        
        panel.add(new JLabel("Supplier Code:"));
        panel.add(codeField);
        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> {
            try {
                Supplier s = new Supplier();
                s.supplierCode = codeField.getText();
                s.fullName = nameField.getText();
                s.email = emailField.getText();
                s.phone = phoneField.getText();
                
                suppliers.add(s);
                saveData();
                refreshSuppliersTable();
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        panel.add(saveBtn);
        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void editSupplier() {
        int row = suppliersTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a supplier to edit");
            return;
        }
        
        Supplier s = suppliers.get(row);
        JDialog dialog = new JDialog(this, "Edit Supplier", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField codeField = new JTextField(s.supplierCode);
        JTextField nameField = new JTextField(s.fullName);
        JTextField emailField = new JTextField(s.email);
        JTextField phoneField = new JTextField(s.phone);
        
        panel.add(new JLabel("Supplier Code:"));
        panel.add(codeField);
        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> {
            s.supplierCode = codeField.getText();
            s.fullName = nameField.getText();
            s.email = emailField.getText();
            s.phone = phoneField.getText();
            
            saveData();
            refreshSuppliersTable();
            dialog.dispose();
        });
        
        panel.add(saveBtn);
        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void deleteSupplier() {
        int row = suppliersTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a supplier to delete");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this supplier?");
        if (confirm == JOptionPane.YES_OPTION) {
            suppliers.remove(row);
            saveData();
            refreshSuppliersTable();
        }
    }

    private void addCustomer() {
        JDialog dialog = new JDialog(this, "Add Customer", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField codeField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        
        panel.add(new JLabel("Customer Code:"));
        panel.add(codeField);
        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> {
            try {
                Customer c = new Customer();
                c.customerCode = codeField.getText();
                c.fullName = nameField.getText();
                c.email = emailField.getText();
                c.phone = phoneField.getText();
                
                customers.add(c);
                saveData();
                refreshCustomersTable();
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        panel.add(saveBtn);
        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void editCustomer() {
        int row = customersTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer to edit");
            return;
        }
        
        Customer c = customers.get(row);
        JDialog dialog = new JDialog(this, "Edit Customer", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField codeField = new JTextField(c.customerCode);
        JTextField nameField = new JTextField(c.fullName);
        JTextField emailField = new JTextField(c.email);
        JTextField phoneField = new JTextField(c.phone);
        
        panel.add(new JLabel("Customer Code:"));
        panel.add(codeField);
        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> {
            c.customerCode = codeField.getText();
            c.fullName = nameField.getText();
            c.email = emailField.getText();
            c.phone = phoneField.getText();
            
            saveData();
            refreshCustomersTable();
            dialog.dispose();
        });
        
        panel.add(saveBtn);
        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void deleteCustomer() {
        int row = customersTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer to delete");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this customer?");
        if (confirm == JOptionPane.YES_OPTION) {
            customers.remove(row);
            saveData();
            refreshCustomersTable();
        }
    }

    private void refreshProductsTable() {
        productsModel.setRowCount(0);
        for (Product p : products) {
            productsModel.addRow(new Object[]{p.productCode, p.productName, p.costPrice, p.sellingPrice, p.brand});
        }
    }

    private void refreshSuppliersTable() {
        suppliersModel.setRowCount(0);
        for (Supplier s : suppliers) {
            suppliersModel.addRow(new Object[]{s.supplierCode, s.fullName, s.email, s.phone});
        }
    }

    private void refreshCustomersTable() {
        customersModel.setRowCount(0);
        for (Customer c : customers) {
            customersModel.addRow(new Object[]{c.customerCode, c.fullName, c.email, c.phone});
        }
    }

    private void saveData() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("inventory.dat"));
            oos.writeObject(products);
            oos.writeObject(suppliers);
            oos.writeObject(customers);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadData() {
        try {
            File f = new File("inventory.dat");
            if (f.exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                products = (ArrayList<Product>) ois.readObject();
                suppliers = (ArrayList<Supplier>) ois.readObject();
                customers = (ArrayList<Customer>) ois.readObject();
                ois.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveProductsNotification() {
        JOptionPane.showMessageDialog(this, "Product saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new SimplifiedIMS();
            }
        });
    }

    static class Product implements Serializable {
        private static final long serialVersionUID = 1L;
        String productCode;
        String productName;
        double costPrice;
        double sellingPrice;
        String brand;
        int quantity;
    }

    static class Supplier implements Serializable {
        private static final long serialVersionUID = 1L;
        String supplierCode;
        String fullName;
        String email;
        String phone;
    }

    static class Customer implements Serializable {
        private static final long serialVersionUID = 1L;
        String customerCode;
        String fullName;
        String email;
        String phone;
    }
}
