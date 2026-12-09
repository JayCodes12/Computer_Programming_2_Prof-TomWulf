import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeFrame extends JFrame {

    private TicTacToeButton[][] buttons;
    private char[][] board;

    private char currentPlayer = 'X';

    public TicTacToeFrame() {
        board = new char[3][3];
        buttons = new TicTacToeButton[3][3];

        setTitle("Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3));

        ButtonListener listener = new ButtonListener();

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c] = new TicTacToeButton(r, c);
                buttons[r][c].setFont(new Font("Arial", Font.BOLD, 40));
                buttons[r][c].addActionListener(listener);

                boardPanel.add(buttons[r][c]);

                board[r][c] = ' ';
            }
        }

        JButton quitButton = new JButton("Quit");

        quitButton.addActionListener(e ->
        {
            JOptionPane.showMessageDialog(null,
                    "Game Ended");
            System.exit(0);
        });

        add(boardPanel, BorderLayout.CENTER);
        add(quitButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private class ButtonListener implements ActionListener
    {
        @Override
        public void actionPerformed(ActionEvent e) {
            TicTacToeButton button =
                    (TicTacToeButton) e.getSource();

            int row = button.getRow();
            int col = button.getCol();

            if (board[row][col] != ' ') {
                JOptionPane.showMessageDialog(
                        null,
                        "Illegal Move!"
                );
                return;
            }

            board[row][col] = currentPlayer;

            button.setText(
                    String.valueOf(currentPlayer)
            );

            if (checkWinner()) {
                JOptionPane.showMessageDialog(
                        null,
                        currentPlayer + " Wins!"
                );

                playAgain();
                return;
            }

            if (checkTie()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Tie Game!"
                );

                playAgain();
                return;
            }

            currentPlayer =
                    (currentPlayer == 'X') ? 'O' : 'X';
        }
    }
    private boolean checkWinner() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                    board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2])
                return true;

            if (board[0][i] != ' ' &&
                    board[0][i] == board[1][i] &&
                    board[1][i] == board[2][i])
                return true;
        }

        if (board[0][0] != ' ' &&
                board[0][0] == board[1][1] &&
                board[1][1] == board[2][2])
            return true;

        if (board[0][2] != ' ' &&
                board[0][2] == board[1][1] &&
                board[1][1] == board[2][0])
            return true;

        return false;
    }
    private boolean checkTie()
    {
        for(int r = 0; r < 3; r++)
        {
            for(int c = 0; c < 3; c++)
            {
                if(board[r][c] == ' ')
                    return false;
            }
        }

        return true;
    }
    private void playAgain()
    {
        int choice = JOptionPane.showConfirmDialog(
                null,
                "Play Again?",
                "New Game",
                JOptionPane.YES_NO_OPTION
        );

        if(choice == JOptionPane.YES_OPTION)
        {
            resetBoard();
        }
        else
        {
            System.exit(0);
        }
    }
    private void resetBoard()
    {
        currentPlayer = 'X';

        for(int r = 0; r < 3; r++)
        {
            for(int c = 0; c < 3; c++)
            {
                board[r][c] = ' ';
                buttons[r][c].setText("");
            }
        }
    }

}