import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class TagExtractorFrame extends JFrame
{
    private JButton btnTextFile;
    private JButton btnStopWords;
    private JButton btnExtract;
    private JButton btnSave;

    private JLabel lblFileName;

    private JTextArea txtResults;

    private File textFile;
    private File stopWordFile;

    private TagProcessor processor;

    public TagExtractorFrame()
    {
        processor = new TagProcessor();

        setTitle("Tag Extractor");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel pnlTop = new JPanel();

        btnTextFile = new JButton("Choose Text File");
        btnStopWords = new JButton("Choose Stop Words");
        btnExtract = new JButton("Extract Tags");
        btnSave = new JButton("Save Output");

        pnlTop.add(btnTextFile);
        pnlTop.add(btnStopWords);
        pnlTop.add(btnExtract);
        pnlTop.add(btnSave);

        add(pnlTop, BorderLayout.NORTH);

        lblFileName = new JLabel("No file selected.");
        add(lblFileName, BorderLayout.SOUTH);

        txtResults = new JTextArea();

        JScrollPane scrollPane = new JScrollPane(txtResults);

        add(scrollPane, BorderLayout.CENTER);

        btnTextFile.addActionListener(e -> chooseTextFile());

        btnStopWords.addActionListener(e -> chooseStopWordFile());

        btnExtract.addActionListener(e -> extractTags());

        btnSave.addActionListener(e -> saveResults());

        setVisible(true);
    }

    private void chooseTextFile()
    {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            textFile = chooser.getSelectedFile();

            lblFileName.setText(
                    "Selected File: " + textFile.getName());
        }
    }

    private void chooseStopWordFile()
    {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            stopWordFile = chooser.getSelectedFile();
        }
    }

    private void extractTags()
    {
        if (textFile == null || stopWordFile == null)
        {
            JOptionPane.showMessageDialog(this,
                    "Please select both files first.");

            return;
        }

        try
        {
            processor.loadStopWords(stopWordFile);

            processor.processFile(textFile);

            txtResults.setText(
                    processor.getTagResults());
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }

    private void saveResults()
    {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            try
            {
                processor.saveResults(
                        chooser.getSelectedFile());

                JOptionPane.showMessageDialog(this,
                        "File saved successfully.");
            }
            catch (IOException ex)
            {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        }
    }
}