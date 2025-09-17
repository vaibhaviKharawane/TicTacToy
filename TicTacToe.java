import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class TicTacToe {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Game());
    }
}

class Game extends JFrame {

    private String turn = "X";
    private final JButton[] buttons = new JButton[9];
    private final JButton restartButton;
    private final JLabel statusLabel;
    private int moveCount = 0;

    Game() {
        super("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 500);
        setResizable(false);
        setLocation(600, 200);

        Container c = getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#24211c"));

        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setBounds(10, 350, 300, 60);
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        c.add(statusLabel);

        JPanel panel = new JPanel();
        panel.setBounds(10, 50, 300, 300);
        panel.setLayout(new GridLayout(3, 3, 5, 5));
        panel.setBackground(Color.decode("#24211c"));
        c.add(panel);

        restartButton = new JButton("Restart");
        restartButton.setBackground(Color.decode("#660808"));
        restartButton.setForeground(Color.CYAN);
        restartButton.setFocusable(false);
        restartButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        restartButton.setBounds(325, 75, 100, 50);
        restartButton.addActionListener(e -> resetBoard());
        c.add(restartButton);

        Font btnFont = new Font("SansSerif", Font.BOLD, 40);
        for (int i = 0; i < 9; i++) {
            JButton b = new JButton("");
            b.setBackground(Color.decode("#f2de02"));
            b.setFocusable(false);
            b.setFont(btnFont);
            final int idx = i;
            b.addActionListener(e -> handleMove(idx));
            buttons[i] = b;
            panel.add(b);
        }

        setVisible(true);
    }

    private void handleMove(int idx) {
        JButton b = buttons[idx];
        if (!b.getText().isEmpty()) return;

        b.setText(turn);
        b.setEnabled(false);
        moveCount++;

        if (checkWin(turn)) {
            statusLabel.setText(turn + " wins the game");
            disableAll();
            return;
        }

        if (moveCount == 9) {
            statusLabel.setText("Game draw");
            return;
        }

        turn = turn.equals("X") ? "O" : "X";
        statusLabel.setText("Turn: " + turn);
    }

    private boolean checkWin(String p) {
        String[] v = new String[9];
        for (int i = 0; i < 9; i++) v[i] = buttons[i].getText();

        int[][] combos = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for (int[] c : combos) {
            if (p.equals(v[c[0]]) && p.equals(v[c[1]]) && p.equals(v[c[2]])) {
                return true;
            }
        }
        return false;
    }

    private void disableAll() {
        for (JButton b : buttons) b.setEnabled(false);
    }

    private void resetBoard() {
        for (JButton b : buttons) {
            b.setText("");
            b.setEnabled(true);
        }
        turn = "X";
        moveCount = 0;
        statusLabel.setText("");
    }

}

