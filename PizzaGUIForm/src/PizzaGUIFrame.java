import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PizzaGUIFrame extends JFrame
{
    private JRadioButton thinButton;
    private JRadioButton regularButton;
    private JRadioButton deepDishButton;

    private JComboBox<String> sizeComboBox;

    private JCheckBox pepperoniBox;
    private JCheckBox sausageBox;
    private JCheckBox mushroomBox;
    private JCheckBox baconBox;
    private JCheckBox cheeseBox;
    private JCheckBox peppersBox;

    private JTextArea receiptArea;

    private JButton orderButton;
    private JButton clearButton;
    private JButton quitButton;

    private ButtonGroup crustGroup;

    public PizzaGUIFrame()
    {
        setTitle("Pizza Order Form");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //----------------------
        // Crust Panel
        //----------------------
        JPanel crustPanel = new JPanel();
        crustPanel.setBorder(new TitledBorder("Crust Type"));

        thinButton = new JRadioButton("Thin");
        regularButton = new JRadioButton("Regular");
        deepDishButton = new JRadioButton("Deep Dish");

        crustGroup = new ButtonGroup();
        crustGroup.add(thinButton);
        crustGroup.add(regularButton);
        crustGroup.add(deepDishButton);

        crustPanel.add(thinButton);
        crustPanel.add(regularButton);
        crustPanel.add(deepDishButton);

        //----------------------
        // Size Panel
        //----------------------
        JPanel sizePanel = new JPanel();
        sizePanel.setBorder(new TitledBorder("Pizza Size"));

        String[] sizes =
                {
                        "Small",
                        "Medium",
                        "Large",
                        "Super"
                };

        sizeComboBox = new JComboBox<>(sizes);

        sizePanel.add(sizeComboBox);

        //----------------------
        // Toppings Panel
        //----------------------
        JPanel toppingsPanel = new JPanel(new GridLayout(3, 2));
        toppingsPanel.setBorder(new TitledBorder("Toppings"));

        pepperoniBox = new JCheckBox("Pepperoni");
        sausageBox = new JCheckBox("Sausage");
        mushroomBox = new JCheckBox("Mushrooms");
        baconBox = new JCheckBox("Bacon");
        cheeseBox = new JCheckBox("Extra Cheese");
        peppersBox = new JCheckBox("Green Peppers");

        toppingsPanel.add(pepperoniBox);
        toppingsPanel.add(sausageBox);
        toppingsPanel.add(mushroomBox);
        toppingsPanel.add(baconBox);
        toppingsPanel.add(cheeseBox);
        toppingsPanel.add(peppersBox);

        //----------------------
        // Top Section
        //----------------------
        JPanel topPanel = new JPanel(new GridLayout(1, 3));

        topPanel.add(crustPanel);
        topPanel.add(sizePanel);
        topPanel.add(toppingsPanel);

        add(topPanel, BorderLayout.NORTH);

        //----------------------
        // Receipt Area
        //----------------------
        receiptArea = new JTextArea(15, 40);
        receiptArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(receiptArea);
        scrollPane.setBorder(new TitledBorder("Receipt"));

        add(scrollPane, BorderLayout.CENTER);

        //----------------------
        // Button Panel
        //----------------------
        JPanel buttonPanel = new JPanel();

        orderButton = new JButton("Order");
        clearButton = new JButton("Clear");
        quitButton = new JButton("Quit");

        buttonPanel.add(orderButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(quitButton);

        add(buttonPanel, BorderLayout.SOUTH);

        //----------------------
        // Button Listeners
        //----------------------
        orderButton.addActionListener(new OrderButtonListener());
        clearButton.addActionListener(new ClearButtonListener());
        quitButton.addActionListener(new QuitButtonListener());

        setVisible(true);
    }

    private class OrderButtonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            String crust = "";

            if (thinButton.isSelected())
                crust = "Thin";
            else if (regularButton.isSelected())
                crust = "Regular";
            else if (deepDishButton.isSelected())
                crust = "Deep Dish";
            else
            {
                JOptionPane.showMessageDialog(null,
                        "Please select a crust type.");
                return;
            }

            double sizePrice = 0;

            String size =
                    (String) sizeComboBox.getSelectedItem();

            switch (size)
            {
                case "Small":
                    sizePrice = 8.00;
                    break;
                case "Medium":
                    sizePrice = 12.00;
                    break;
                case "Large":
                    sizePrice = 16.00;
                    break;
                case "Super":
                    sizePrice = 20.00;
                    break;
            }

            String toppingsText = "";
            int toppingCount = 0;
            double toppingCost = 0;

            if (pepperoniBox.isSelected())
            {
                toppingsText += "Pepperoni\t\t$1.00\n";
                toppingCount++;
            }

            if (sausageBox.isSelected())
            {
                toppingsText += "Sausage\t\t\t$1.00\n";
                toppingCount++;
            }

            if (mushroomBox.isSelected())
            {
                toppingsText += "Mushrooms\t\t$1.00\n";
                toppingCount++;
            }

            if (baconBox.isSelected())
            {
                toppingsText += "Bacon\t\t\t$1.00\n";
                toppingCount++;
            }

            if (cheeseBox.isSelected())
            {
                toppingsText += "Extra Cheese\t\t$1.00\n";
                toppingCount++;
            }

            if (peppersBox.isSelected())
            {
                toppingsText += "Green Peppers\t\t$1.00\n";
                toppingCount++;
            }

            if (toppingCount == 0)
            {
                JOptionPane.showMessageDialog(null,
                        "Select at least one topping.");
                return;
            }

            toppingCost = toppingCount;

            double subtotal = sizePrice + toppingCost;
            double tax = subtotal * 0.07;
            double total = subtotal + tax;

            String receipt =
                    "=========================================\n" +
                            "Crust & Size\t\tPrice\n\n" +
                            crust + " - " + size + "\t\t$" +
                            String.format("%.2f", sizePrice) + "\n\n" +

                            "Ingredients\t\tPrice\n\n" +
                            toppingsText + "\n" +

                            "-----------------------------------------\n" +
                            "Sub-total:\t\t$" +
                            String.format("%.2f", subtotal) + "\n" +

                            "Tax:\t\t\t$" +
                            String.format("%.2f", tax) + "\n" +

                            "-----------------------------------------\n" +

                            "Total:\t\t\t$" +
                            String.format("%.2f", total) + "\n" +

                            "=========================================";

            receiptArea.setText(receipt);
        }
    }

    private class ClearButtonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            crustGroup.clearSelection();

            sizeComboBox.setSelectedIndex(0);

            pepperoniBox.setSelected(false);
            sausageBox.setSelected(false);
            mushroomBox.setSelected(false);
            baconBox.setSelected(false);
            cheeseBox.setSelected(false);
            peppersBox.setSelected(false);

            receiptArea.setText("");
        }
    }

    private class QuitButtonListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            int answer =
                    JOptionPane.showConfirmDialog(
                            null,
                            "Are you sure you want to quit?",
                            "Quit Program",
                            JOptionPane.YES_NO_OPTION);

            if (answer == JOptionPane.YES_OPTION)
            {
                System.exit(0);
            }
        }
    }
}