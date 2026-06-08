import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

class XO_Battle { // Naya Naam: XO Battle
  static boolean playerTurn = true; // True for X, False for O
  static JFrame frame = new JFrame("XO Battle: Player vs Computer");
  static JButton[] buttons = new JButton[9];
  static Random rand = new Random();

  public static void main(String arg[]) {
    frame.setSize(400, 500);
    frame.setLayout(null);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Buttons initialize karna
    for (int i = 0; i < 9; i++) {
      buttons[i] = new JButton("");
      int row = i / 3;
      int col = i % 3;
      buttons[i].setBounds(50 + (col * 100), 40 + (row * 100), 80, 80);
      buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
      frame.add(buttons[i]);

      final int index = i;
      buttons[i].addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (buttons[index].getText().equals("") && playerTurn) {
            buttons[index].setText("X");
            buttons[index].setEnabled(false);
            if (!checkWin()) {
              playerTurn = false;
              computerMove(); // Computer ki bari
            }
          }
        }
      });
    }
    frame.setVisible(true);
  }

  // Computer ki logic (Random khali jagah dhondna)
  public static void computerMove() {
    boolean moved = false;
    // Check karein ke koi jagah khali hai ya nahi
    boolean full = true;
    for (JButton b : buttons)
      if (b.getText().equals(""))
        full = false;

    if (full)
      return;

    while (!moved) {
      int n = rand.nextInt(9);
      if (buttons[n].getText().equals("")) {
        buttons[n].setText("0");
        buttons[n].setEnabled(false);
        moved = true;
        playerTurn = true;
        checkWin();
      }
    }
  }

  public static boolean checkWin() {
    String[][] board = new String[3][3];
    int k = 0;
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        board[i][j] = buttons[k++].getText();
      }
    }

    // Winning Combinations Check
    String winner = "";
    for (int i = 0; i < 3; i++) {
      // Rows
      if (!board[i][0].equals("") && board[i][0].equals(board[i][1]) && board[i][0].equals(board[i][2]))
        winner = board[i][0];
      // Columns
      if (!board[0][i].equals("") && board[0][i].equals(board[1][i]) && board[0][i].equals(board[2][i]))
        winner = board[0][i];
    }
    // Diagonals
    if (!board[0][0].equals("") && board[0][0].equals(board[1][1]) && board[0][0].equals(board[2][2]))
      winner = board[0][0];
    if (!board[0][2].equals("") && board[0][2].equals(board[1][1]) && board[0][2].equals(board[2][0]))
      winner = board[0][2];

    if (!winner.equals("")) {
      JOptionPane.showMessageDialog(frame, winner + " Wins the Game!");
      resetGame();
      return true;
    }
    return false;
  }

  public static void resetGame() {
    for (JButton b : buttons) {
      b.setText("");
      b.setEnabled(true);
    }
    playerTurn = true;
  }
}