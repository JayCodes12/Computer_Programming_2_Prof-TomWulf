import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DataStreamsFrame extends JFrame
{
    private JTextArea originalTextArea;
    private JTextArea filteredTextArea;
    private JTextField searchField;

    private Path currentFile;

    public DataStreamsFrame()
    {
        setTitle("Java Data Streams Search");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Search Panel
        JPanel topPanel = new JPanel();

        JLabel searchLabel = new JLabel("Search String:");
        searchField = new JTextField(20);

        JButton searchButton = new JButton("Search File");

        topPanel.add(searchLabel);
        topPanel.add(searchField);
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);

        // Text Areas
        originalTextArea = new JTextArea();
        filteredTextArea = new JTextArea();

        originalTextArea.setEditable(false);
        filteredTextArea.setEditable(false);

        JScrollPane leftScroll =
                new JScrollPane(originalTextArea);

        JScrollPane rightScroll =
                new JScrollPane(filteredTextArea);

        JSplitPane splitPane =
                new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                        leftScroll,
                        rightScroll);

        splitPane.setDividerLocation(450);

        add(splitPane, BorderLayout.CENTER);

        // Buttons
        JPanel bottomPanel = new JPanel();

        JButton loadButton = new JButton("Load File");
        JButton quitButton = new JButton("Quit");

        bottomPanel.add(loadButton);
        bottomPanel.add(quitButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Event Handlers
        loadButton.addActionListener(e -> loadFile());

        searchButton.addActionListener(e -> searchFile());

        quitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void loadFile()
    {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            currentFile = chooser.getSelectedFile().toPath();

            try
            {
                List<String> lines =
                        Files.readAllLines(currentFile);

                originalTextArea.setText("");

                for (String line : lines)
                {
                    originalTextArea.append(line + "\n");
                }

                filteredTextArea.setText("");
            }
            catch (IOException ex)
            {
                JOptionPane.showMessageDialog(
                        this,
                        "Error loading file.",
                        "File Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchFile()
    {
        if (currentFile == null)
        {
            JOptionPane.showMessageDialog(
                    this,
                    "Load a file first.");
            return;
        }

        String searchText = searchField.getText();

        if (searchText.isEmpty())
        {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter a search string.");
            return;
        }

        try (Stream<String> lines =
                     Files.lines(currentFile))
        {
            List<String> filteredLines =
                    lines.filter(line ->
                                    line.contains(searchText))
                            .collect(Collectors.toList());

            filteredTextArea.setText("");

            for (String line : filteredLines)
            {
                filteredTextArea.append(line + "\n");
            }
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(
                    this,
                    "Search failed.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}