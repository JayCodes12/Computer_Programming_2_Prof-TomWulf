import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;

public class RandProductSearch extends JFrame
{
    private JTextField txtSearch;
    private JTextArea txtResults;

    public RandProductSearch()
    {
        setTitle("Product Search");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel top = new JPanel();

        top.add(new JLabel("Product Name:"));

        txtSearch = new JTextField(20);
        top.add(txtSearch);

        JButton btnSearch = new JButton("Search");
        JButton btnQuit = new JButton("Quit");

        top.add(btnSearch);
        top.add(btnQuit);

        add(top, BorderLayout.NORTH);

        txtResults = new JTextArea();
        add(new JScrollPane(txtResults), BorderLayout.CENTER);

        btnSearch.addActionListener(e -> searchProducts());

        btnQuit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void searchProducts()
    {
        txtResults.setText("");

        String search =
                txtSearch.getText().trim().toLowerCase();

        try
        {
            RandomAccessFile raf =
                    new RandomAccessFile("products.dat", "r");

            while(raf.getFilePointer() < raf.length())
            {
                StringBuilder name = new StringBuilder();
                for(int i = 0; i < 35; i++)
                {
                    name.append(raf.readChar());
                }

                StringBuilder description =
                        new StringBuilder();

                for(int i = 0; i < 75; i++)
                {
                    description.append(raf.readChar());
                }

                StringBuilder id =
                        new StringBuilder();

                for(int i = 0; i < 6; i++)
                {
                    id.append(raf.readChar());
                }

                double cost = raf.readDouble();

                String productName =
                        name.toString().trim();

                if(productName.toLowerCase()
                        .contains(search))
                {
                    txtResults.append(
                            "Name: " + productName +
                                    "\nDescription: " +
                                    description.toString().trim() +
                                    "\nID: " +
                                    id.toString().trim() +
                                    "\nCost: $" + cost +
                                    "\n\n");
                }
            }

            raf.close();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }

    public static void main(String[] args)
    {
        new RandProductSearch();
    }
}