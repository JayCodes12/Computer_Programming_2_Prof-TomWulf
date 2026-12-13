import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame
{
    private JTextField txtRecord;
    private JTextField txtName;
    private JTextField txtDescription;
    private JTextField txtID;
    private JTextField txtCost;

    private int recordCount = 1;

    public RandProductMaker()
    {
        setTitle("Random Product Maker");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("Record #"));
        txtRecord = new JTextField("1");
        txtRecord.setEditable(false);
        add(txtRecord);

        add(new JLabel("Name"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Description"));
        txtDescription = new JTextField();
        add(txtDescription);

        add(new JLabel("ID"));
        txtID = new JTextField();
        add(txtID);

        add(new JLabel("Cost"));
        txtCost = new JTextField();
        add(txtCost);

        JButton btnAdd = new JButton("Add");
        JButton btnQuit = new JButton("Quit");

        add(btnAdd);
        add(btnQuit);

        btnAdd.addActionListener(e -> saveProduct());

        btnQuit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void saveProduct()
    {
        String name = txtName.getText().trim();
        String description = txtDescription.getText().trim();
        String id = txtID.getText().trim();
        String costText = txtCost.getText().trim();

        if(name.isEmpty() ||
                description.isEmpty() ||
                id.isEmpty() ||
                costText.isEmpty())
        {
            JOptionPane.showMessageDialog(this,
                    "All fields are required.");
            return;
        }

        double cost;

        try
        {
            cost = Double.parseDouble(costText);

            if(cost < 0)
            {
                JOptionPane.showMessageDialog(this,
                        "Cost cannot be negative.");
                return;
            }
        }
        catch(NumberFormatException ex)
        {
            JOptionPane.showMessageDialog(this,
                    "Cost must be numeric.");
            return;
        }

        Product product =
                new Product(name, description, id, cost);

        try
        {
            RandomAccessFile raf =
                    new RandomAccessFile("products.dat", "rw");

            raf.seek(raf.length());

            raf.writeChars(product.getPaddedName());
            raf.writeChars(product.getPaddedDescription());
            raf.writeChars(product.getPaddedID());
            raf.writeDouble(product.getCost());

            raf.close();

            JOptionPane.showMessageDialog(this,
                    "Product Saved");

            txtName.setText("");
            txtDescription.setText("");
            txtID.setText("");
            txtCost.setText("");

            recordCount++;
            txtRecord.setText(String.valueOf(recordCount));
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }

    public static void main(String[] args)
    {
        new RandProductMaker();
    }
}