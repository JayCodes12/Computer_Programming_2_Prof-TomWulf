import javax.swing.*;
import java.awt.*;

public class BattleshipFrame extends JFrame
{
    private BattleshipGame game;

    private JButton[][] buttons;

    private JLabel missLabel;
    private JLabel strikeLabel;
    private JLabel totalMissLabel;
    private JLabel totalHitLabel;

    private JButton playAgainButton;
    private JButton quitButton;

    public BattleshipFrame()
    {
        game = new BattleshipGame();

        setTitle("Battleship");
        setSize(800, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        buttons = new JButton[10][10];

        JPanel boardPanel = new JPanel(new GridLayout(10, 10));

        for (int row = 0; row < 10; row++)
        {
            for (int col = 0; col < 10; col++)
            {
                JButton button = new JButton("~");

                final int r = row;
                final int c = col;

                button.addActionListener(e -> handleShot(r, c));

                buttons[row][col] = button;
                boardPanel.add(button);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        JPanel infoPanel = new JPanel(new GridLayout(2, 2));

        missLabel = new JLabel("Miss Streak: 0");
        strikeLabel = new JLabel("Strikes: 0");
        totalMissLabel = new JLabel("Total Misses: 0");
        totalHitLabel = new JLabel("Total Hits: 0");

        infoPanel.add(missLabel);
        infoPanel.add(strikeLabel);
        infoPanel.add(totalMissLabel);
        infoPanel.add(totalHitLabel);

        add(infoPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();

        playAgainButton = new JButton("Play Again");
        quitButton = new JButton("Quit");

        playAgainButton.addActionListener(e -> playAgain());
        quitButton.addActionListener(e -> quitGame());

        buttonPanel.add(playAgainButton);
        buttonPanel.add(quitButton);

        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void handleShot(int row, int col)
    {
        boolean hit = game.fireAt(row, col);

        JButton button = buttons[row][col];

        if (hit)
        {
            button.setText("X");
            button.setForeground(Color.RED);
        }
        else
        {
            button.setText("M");
            button.setForeground(Color.YELLOW);
        }

        button.setEnabled(false);

        updateLabels();

        if (game.hasWon())
        {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "You Win! Play Again?",
                    "Victory",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION)
            {
                resetGame();
            }
        }

        if (game.hasLost())
        {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "You Lose! Play Again?",
                    "Game Over",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION)
            {
                resetGame();
            }
        }
    }

    private void updateLabels()
    {
        missLabel.setText(
                "Miss Streak: " + game.getMissCount());

        strikeLabel.setText(
                "Strikes: " + game.getStrikeCount());

        totalMissLabel.setText(
                "Total Misses: " + game.getTotalMisses());

        totalHitLabel.setText(
                "Total Hits: " + game.getTotalHits());
    }

    private void playAgain()
    {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Start a new game?",
                "Play Again",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION)
        {
            resetGame();
        }
    }

    private void resetGame()
    {
        game.startNewGame();

        for (int row = 0; row < 10; row++)
        {
            for (int col = 0; col < 10; col++)
            {
                buttons[row][col].setText("~");
                buttons[row][col].setEnabled(true);
                buttons[row][col].setForeground(Color.BLACK);
            }
        }

        updateLabels();
    }

    private void quitGame()
    {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to quit?",
                "Quit",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }
}