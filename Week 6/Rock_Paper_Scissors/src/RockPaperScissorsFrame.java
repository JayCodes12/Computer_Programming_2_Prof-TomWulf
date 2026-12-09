import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.Random;

public class RockPaperScissorsFrame extends JFrame
{
    private JTextArea resultsArea;

    private JTextField playerWinsField;
    private JTextField computerWinsField;
    private JTextField tiesField;

    private int playerWins = 0;
    private int computerWins = 0;
    private int ties = 0;

    private int rockCount = 0;
    private int paperCount = 0;
    private int scissorsCount = 0;

    private String lastPlayerMove = "R";

    private Random random = new Random();

    private Strategy cheatStrategy = new Cheat();
    private Strategy randomStrategy = new RandomStrategy();

    public RockPaperScissorsFrame()
    {
        setTitle("Rock Paper Scissors Game");
        setSize(900, 700);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        createButtonPanel();
        createStatsPanel();
        createResultsPanel();
    }

    private void createButtonPanel()
    {
        ImageIcon rockIcon =
                new ImageIcon("src/icons/rock.png");

        ImageIcon paperIcon =
                new ImageIcon("src/icons/paper.png");

        ImageIcon scissorsIcon =
                new ImageIcon("src/icons/scissors.png");

        ImageIcon quitIcon =
                new ImageIcon("src/icons/quit.png");

        JPanel buttonPanel = new JPanel();

        buttonPanel.setLayout(new GridLayout(1, 4));

        JButton rockButton =
                new JButton("Rock", rockIcon);

        JButton paperButton =
                new JButton("Paper", paperIcon);

        JButton scissorsButton =
                new JButton("Scissors", scissorsIcon);

        JButton quitButton =
                new JButton("Quit", quitIcon);

        rockButton.addActionListener(e -> playGame("R"));
        paperButton.addActionListener(e -> playGame("P"));
        scissorsButton.addActionListener(e -> playGame("S"));
        quitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(rockButton);
        buttonPanel.add(paperButton);
        buttonPanel.add(scissorsButton);
        buttonPanel.add(quitButton);

        add(buttonPanel, BorderLayout.NORTH);

    }

    private void createStatsPanel()
    {
        JPanel statsPanel = new JPanel(new GridLayout(3,2));

        statsPanel.setBorder(
                new TitledBorder("Statistics"));

        playerWinsField = new JTextField("0");
        computerWinsField = new JTextField("0");
        tiesField = new JTextField("0");

        playerWinsField.setEditable(false);
        computerWinsField.setEditable(false);
        tiesField.setEditable(false);

        statsPanel.add(new JLabel("Player Wins"));
        statsPanel.add(playerWinsField);

        statsPanel.add(new JLabel("Computer Wins"));
        statsPanel.add(computerWinsField);

        statsPanel.add(new JLabel("Ties"));
        statsPanel.add(tiesField);

        add(statsPanel, BorderLayout.WEST);
    }

    private void createResultsPanel()
    {
        resultsArea = new JTextArea();

        resultsArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(resultsArea);

        scrollPane.setBorder(
                new TitledBorder("Game Results"));

        add(scrollPane, BorderLayout.CENTER);
    }

    private void playGame(String playerMove)
    {
        updatePlayerCounts(playerMove);

        Strategy strategyUsed;
        String strategyName;

        int probability = random.nextInt(100) + 1;

        if(probability <= 10)
        {
            strategyUsed = cheatStrategy;
            strategyName = "Cheat";
        }
        else if(probability <= 30)
        {
            strategyUsed = new LeastUsed();
            strategyName = "Least Used";
        }
        else if(probability <= 50)
        {
            strategyUsed = new MostUsed();
            strategyName = "Most Used";
        }
        else if(probability <= 70)
        {
            strategyUsed = new LastUsed();
            strategyName = "Last Used";
        }
        else
        {
            strategyUsed = randomStrategy;
            strategyName = "Random";
        }

        String computerMove =
                strategyUsed.getMove(playerMove);

        String result =
                determineWinner(playerMove,
                        computerMove);

        resultsArea.append(
                result +
                        " (Computer: " +
                        strategyName +
                        ")\n");

        updateStatistics();

        lastPlayerMove = playerMove;
    }

    private void updatePlayerCounts(String move)
    {
        switch(move)
        {
            case "R":
                rockCount++;
                break;

            case "P":
                paperCount++;
                break;

            case "S":
                scissorsCount++;
                break;
        }
    }

    private String determineWinner(
            String playerMove,
            String computerMove)
    {
        if(playerMove.equals(computerMove))
        {
            ties++;

            return convert(playerMove)
                    + " equals "
                    + convert(computerMove)
                    + " (Tie)";
        }

        if(playerMove.equals("R")
                && computerMove.equals("S"))
        {
            playerWins++;
            return "Rock breaks Scissors (Player Wins)";
        }

        if(playerMove.equals("P")
                && computerMove.equals("R"))
        {
            playerWins++;
            return "Paper covers Rock (Player Wins)";
        }

        if(playerMove.equals("S")
                && computerMove.equals("P"))
        {
            playerWins++;
            return "Scissors cuts Paper (Player Wins)";
        }

        computerWins++;

        if(computerMove.equals("R"))
        {
            return "Rock breaks Scissors (Computer Wins)";
        }

        if(computerMove.equals("P"))
        {
            return "Paper covers Rock (Computer Wins)";
        }

        return "Scissors cuts Paper (Computer Wins)";
    }

    private void updateStatistics()
    {
        playerWinsField.setText(
                String.valueOf(playerWins));

        computerWinsField.setText(
                String.valueOf(computerWins));

        tiesField.setText(
                String.valueOf(ties));
    }

    private String convert(String move)
    {
        switch(move)
        {
            case "R":
                return "Rock";

            case "P":
                return "Paper";

            default:
                return "Scissors";
        }
    }

    private class LeastUsed implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            if(rockCount <= paperCount
                    && rockCount <= scissorsCount)
            {
                return "P";
            }

            if(paperCount <= rockCount
                    && paperCount <= scissorsCount)
            {
                return "S";
            }

            return "R";
        }
    }

    private class MostUsed implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            if(rockCount >= paperCount
                    && rockCount >= scissorsCount)
            {
                return "P";
            }

            if(paperCount >= rockCount
                    && paperCount >= scissorsCount)
            {
                return "S";
            }

            return "R";
        }
    }

    private class LastUsed implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            switch(lastPlayerMove)
            {
                case "R":
                    return "P";

                case "P":
                    return "S";

                default:
                    return "R";
            }
        }
    }
}