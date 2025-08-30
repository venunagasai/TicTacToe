package TicTacToeGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class TicTacToeGUI extends JFrame {
    private JButton[][] buttons = new JButton[3][3];
    private Player p1 = new HumanPlayer("Bob", 'X');
    private Player p2 = new AIPlayer("Tap AI", 'O');
    private Player currentPlayer = p1;

    public TicTacToeGUI() {
        super("Tic Tac Toe 🎮");
        TicTacToe t = new TicTacToe();
        setLayout(new GridLayout(3, 3));
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Create buttons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                JButton btn = new JButton("");
                btn.setFont(new Font("Arial", Font.BOLD, 80));
                btn.setFocusPainted(false);
                btn.setBackground(Color.WHITE);
                final int row = i;
                final int col = j;

                btn.addActionListener(e -> {
                    if (TicTacToe.board[row][col] == ' ' && currentPlayer == p1) {
                        TicTacToe.placeMark(row, col, p1.mark);
                        updateButton(btn, p1.mark);
                        if (!checkGame()) {
                            currentPlayer = p2;
                            aiMove();
                        }
                    }
                });

                buttons[i][j] = btn;
                add(btn);
            }
        }
        setVisible(true);
    }

    private void updateButton(JButton btn, char mark) {
        btn.setText(String.valueOf(mark));
        if (mark == 'X') btn.setForeground(Color.RED);
        else if (mark == 'O') btn.setForeground(Color.BLUE);
    }

    private void aiMove() {
        SwingUtilities.invokeLater(() -> {
            p2.makeMove(); // AI logic
            updateBoard();
            checkGame();
            currentPlayer = p1;
        });
    }

    private void updateBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                updateButton(buttons[i][j], TicTacToe.board[i][j]);
    }

    private boolean checkGame() {
        boolean win = TicTacToe.checkRowWin() || TicTacToe.checkColumnWin() || TicTacToe.checkDiagonalWin();
        if (win) {
            highlightWinningLine();
            JOptionPane.showMessageDialog(this, currentPlayer.name + " wins! 🏆");
            resetBoard();
            return true;
        } else if (TicTacToe.checkDraw()) {
            JOptionPane.showMessageDialog(this, "It's a draw! 🤝");
            resetBoard();
            return true;
        }
        return false;
    }

    private void highlightWinningLine() {
        // Highlight the winning line in green
        for (int i = 0; i < 3; i++) {
            // Row check
            if (TicTacToe.board[i][0] != ' ' &&
                TicTacToe.board[i][0] == TicTacToe.board[i][1] &&
                TicTacToe.board[i][1] == TicTacToe.board[i][2]) {
                buttons[i][0].setBackground(Color.GREEN);
                buttons[i][1].setBackground(Color.GREEN);
                buttons[i][2].setBackground(Color.GREEN);
            }
            // Column check
            if (TicTacToe.board[0][i] != ' ' &&
                TicTacToe.board[0][i] == TicTacToe.board[1][i] &&
                TicTacToe.board[1][i] == TicTacToe.board[2][i]) {
                buttons[0][i].setBackground(Color.GREEN);
                buttons[1][i].setBackground(Color.GREEN);
                buttons[2][i].setBackground(Color.GREEN);
            }
        }
        // Diagonal check
        if (TicTacToe.board[0][0] != ' ' &&
            TicTacToe.board[0][0] == TicTacToe.board[1][1] &&
            TicTacToe.board[1][1] == TicTacToe.board[2][2]) {
            buttons[0][0].setBackground(Color.GREEN);
            buttons[1][1].setBackground(Color.GREEN);
            buttons[2][2].setBackground(Color.GREEN);
        }
        if (TicTacToe.board[0][2] != ' ' &&
            TicTacToe.board[0][2] == TicTacToe.board[1][1] &&
            TicTacToe.board[1][1] == TicTacToe.board[2][0]) {
            buttons[0][2].setBackground(Color.GREEN);
            buttons[1][1].setBackground(Color.GREEN);
            buttons[2][0].setBackground(Color.GREEN);
        }
    }

    private void resetBoard() {
        TicTacToe t = new TicTacToe(); // Reset backend board
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
                buttons[i][j].setBackground(Color.WHITE);
            }
        currentPlayer = p1;
    }

    public static void main(String[] args) {
        new TicTacToeGUI();
    }
}
