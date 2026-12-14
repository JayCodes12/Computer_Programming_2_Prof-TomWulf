import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {

    private SortedList sortedList;

    private JTextField inputField;
    private JButton addButton;
    private JButton searchButton;
    private JTextArea outputArea;

    public SortedListGUI() {

        sortedList = new SortedList();

        setTitle("Sorted List");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inputField = new JTextField(15);
        addButton = new JButton("Add");
        searchButton = new JButton("Search");
        outputArea = new JTextArea();

        outputArea.setEditable(false);

        JPanel topPanel = new JPanel();

        topPanel.add(new JLabel("Enter String:"));
        topPanel.add(inputField);
        topPanel.add(addButton);
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> addString());

        searchButton.addActionListener(e -> searchString());

        setVisible(true);
    }

    private void addString() {

        String value = inputField.getText().trim();

        if (value.isEmpty()) {
            return;
        }

        sortedList.add(value);

        outputArea.append("Added: " + value + "\n\n");

        outputArea.append("Current List:\n");
        outputArea.append(sortedList.displayList());
        outputArea.append("\n");

        inputField.setText("");
    }

    private void searchString() {

        String value = inputField.getText().trim();

        if (value.isEmpty()) {
            return;
        }

        int result = sortedList.binarySearch(value);

        if (result >= 0) {
            outputArea.append(
                    "Found \"" + value +
                            "\" at index " + result + "\n\n");
        } else {

            int insertionPoint = -(result + 1);

            outputArea.append(
                    "\"" + value +
                            "\" not found. Would be inserted at index "
                            + insertionPoint + "\n\n");
        }

        inputField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new SortedListGUI());
    }
}