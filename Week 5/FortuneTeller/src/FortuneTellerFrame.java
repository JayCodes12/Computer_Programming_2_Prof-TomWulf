import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FortuneTellerFrame extends JFrame
{
    private JTextArea fortuneArea;
    private Random random = new Random();

    private int previousIndex = -1;

    private String[] fortunes =
            {
                    "You will finally understand your Java assignment.",
                    "A bug will disappear when you stop looking for it.",
                    "Your next compile will succeed unexpectedly.",
                    "Coffee will solve at least one problem today.",
                    "You will become friends with a semicolon.",
                    "Someone will ask you for programming help.",
                    "The answer is simpler than you think.",
                    "A lucky keyboard shortcut is in your future.",
                    "Your code will work on the first try... almost.",
                    "You will discover a useful IntelliJ feature.",
                    "A passing grade is approaching rapidly.",
                    "You will debug successfully after taking a break."
            };

    public FortuneTellerFrame()
    {
        setTitle("Fortune Teller");

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();

        setSize(
                screenSize.width * 3 / 4,
                screenSize.height * 3 / 4);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        createTopPanel();
        createMiddlePanel();
        createBottomPanel();
    }

    private void createTopPanel()
    {
        JPanel topPanel = new JPanel();

        ImageIcon icon = new ImageIcon("fortune.png");

        JLabel titleLabel =
                new JLabel("Fortune Teller", icon, JLabel.CENTER);

        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);

        Font titleFont =
                new Font("Serif", Font.BOLD, 40);

        titleLabel.setFont(titleFont);

        topPanel.add(titleLabel);

        add(topPanel, BorderLayout.NORTH);
    }

    private void createMiddlePanel()
    {
        fortuneArea = new JTextArea();

        Font textFont =
                new Font("SansSerif", Font.PLAIN, 20);

        fortuneArea.setFont(textFont);

        fortuneArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(fortuneArea);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void createBottomPanel()
    {
        JPanel buttonPanel = new JPanel();

        JButton fortuneButton =
                new JButton("Read My Fortune!");

        JButton quitButton =
                new JButton("Quit");

        Font buttonFont =
                new Font("SansSerif", Font.BOLD, 18);

        fortuneButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);

        fortuneButton.addActionListener(e ->
        {
            int newIndex;

            do
            {
                newIndex = random.nextInt(fortunes.length);
            }
            while (newIndex == previousIndex);

            previousIndex = newIndex;

            fortuneArea.append(fortunes[newIndex] + "\n");
        });

        quitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(fortuneButton);
        buttonPanel.add(quitButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }
}