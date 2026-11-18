
import com.mycompany.st10474705_prog6112_exam.Other_Calculations;
import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class GUI extends JFrame {

    private JTextField txtCustomer;
    private JTextField txtPrice;
    private JComboBox<String> cmbProducts;
    private JButton btnProcess;

    public GUI() {

        setTitle("Product App");
        setSize(520, 300);
        setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        createMenu();
        createComponents();
        setVisible(true);
    }
    
    

    private void createMenu() {

        JMenuBar  menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File ");
        JMenuItem itemExit = new JMenuItem("Exit");

        itemExit.addActionListener(e -> System.exit(0));

        menuFile.add(itemExit);

        JMenu menuTools = new JMenu("Tools");

        JMenuItem itemProcess = new JMenuItem("Process");
        JMenuItem itemClear = new JMenuItem("Clear");

        itemProcess.addActionListener(e -> processSale());
        itemClear.addActionListener(e -> clearFields());

        menuTools.add(itemProcess);
        menuTools.add(itemClear);

        menuBar.add(menuFile);
        menuBar.add(menuTools);

        setJMenuBar(menuBar);
    }

    private void createComponents() {

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 15));
        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel lblCustomer = new JLabel("Customer Name:");
        txtCustomer = new JTextField();

        JLabel lblProduct = new JLabel("Select Product:");

        String[] products = {
            "Cozy Nights Monarch",
            "Restonic Barbados",
            "Sealy Phuket"
        };

        cmbProducts = new JComboBox<>(products);

        JLabel lblPrice = new JLabel("Enter Price:");
        txtPrice = new JTextField();

        btnProcess = new JButton("PROCESS");

        btnProcess.addActionListener(e -> processSale());

        panel.add(lblCustomer);
        panel.add(txtCustomer);

        panel.add(lblProduct);
        panel.add(cmbProducts);

        panel.add(lblPrice);
        panel.add(txtPrice);

        panel.add(new JLabel(""));
        panel.add(btnProcess);

        add(panel, BorderLayout.CENTER);
    }

    private void processSale() {

        String customer = txtCustomer.getText().trim();

        String product =
                (String) cmbProducts.getSelectedItem();

        if (customer.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a customer name.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {

            double price =
                    Double.parseDouble(txtPrice.getText().trim());

            if (!Double.isFinite(price) || price < 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid non-negative price.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            Other_Calculations calculations =
                    new Other_Calculations(price);

            String report = String.format(
                "MATTRESS SALES REPORT%n" +
                "----------------------------%n" +
                "Customer Name: %s%n" +
                "Product Name: %s%n" +
                "Product Price: R%.2f%n" +
                "VAT Amount: R%.2f%n" +
                "Commission Amount: R%.2f%n" +
                "Total Sale Amount: R%.2f",
                customer,
                product,
                price,
                calculations.GetVat(),
                calculations.GetCommission(),
                calculations.GetTotal()
            );

            JOptionPane.showMessageDialog(
                this,
                report,
                "Sales Information",
                JOptionPane.INFORMATION_MESSAGE
            );

            saveSale(customer, product, calculations);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid numeric price.",
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void saveSale(
            String customer,
            String product,
            Other_Calculations calculations) {

        try (PrintWriter writer = new PrintWriter(
                new FileWriter("sales.txt", true))) {

            writer.printf(
                "Customer: %s | Product: %s | " +
                "VAT: R%.2f | Commission: R%.2f | " +
                "Total: R%.2f%n",
                customer,
                product,
                calculations.GetVat(),
                calculations.GetCommission(),
                calculations.GetTotal()
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to save the sale: " + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearFields() {

        txtCustomer.setText("");
        txtPrice.setText("");
        cmbProducts.setSelectedIndex(0);

        txtCustomer.requestFocus();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            
        });
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables

