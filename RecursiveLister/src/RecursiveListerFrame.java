import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveListerFrame extends JFrame {

    private JTextArea textArea;
    private JButton startButton;
    private JButton quitButton;

    public RecursiveListerFrame() {
        setTitle("Recursive File Lister");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Recursive File Lister", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        textArea = new JTextArea();
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);

        startButton = new JButton("Start");
        quitButton = new JButton("Quit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        startButton.addActionListener(e -> chooseDirectory());

        quitButton.addActionListener(e -> System.exit(0));
    }

    private void chooseDirectory() {
        JFileChooser chooser = new JFileChooser();

        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            textArea.setText("");

            File selectedDirectory = chooser.getSelectedFile();

            textArea.append("Directory Selected:\n");
            textArea.append(selectedDirectory.getAbsolutePath() + "\n\n");

            listFiles(selectedDirectory);
        }
    }

    private void listFiles(File file) {

        if (file.isFile()) {
            textArea.append(file.getAbsolutePath() + "\n");
            return;
        }

        File[] files = file.listFiles();

        if (files != null) {
            for (File f : files) {
                listFiles(f);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RecursiveListerFrame frame = new RecursiveListerFrame();
            frame.setVisible(true);
        });
    }
}