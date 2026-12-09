import javax.swing.*;
import java.awt.*;

public class InvoiceFrame extends JFrame {

    private JTextField nameField;
    private JTextField streetField;
    private JTextField cityField;
    private JTextField stateField;
    private JTextField zipField;

    private JTextField productField;
    private JTextField priceField;
    private JTextField quantityField;

    private JTextArea outputArea;

    public InvoiceFrame() {

        setTitle("Invoice");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(8, 2));

        inputPanel.add(new JLabel("Customer Name"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Street"));
        streetField = new JTextField();
        inputPanel.add(streetField);

        inputPanel.add(new JLabel("City"));
        cityField = new JTextField();
        inputPanel.add(cityField);

        inputPanel.add(new JLabel("State"));
        stateField = new JTextField();
        inputPanel.add(stateField);

        inputPanel.add(new JLabel("Zip"));
        zipField = new JTextField();
        inputPanel.add(zipField);

        inputPanel.add(new JLabel("Product"));
        productField = new JTextField();
        inputPanel.add(productField);

        inputPanel.add(new JLabel("Unit Price"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Quantity"));
        quantityField = new JTextField();
        inputPanel.add(quantityField);

        add(inputPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        JButton displayButton = new JButton("Display Invoice");

        displayButton.addActionListener(e -> displayInvoice());

        add(displayButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void displayInvoice() {

        Address address = new Address(
                streetField.getText(),
                cityField.getText(),
                stateField.getText(),
                zipField.getText());

        Customer customer = new Customer(
                nameField.getText(),
                address);

        Product product = new Product(
                productField.getText(),
                Double.parseDouble(priceField.getText()));

        LineItem item = new LineItem(
                product,
                Integer.parseInt(quantityField.getText()));

        Invoice invoice = new Invoice(
                "Invoice",
                customer);

        invoice.addLineItem(item);

        outputArea.setText(invoice.getInvoiceText());
    }
}