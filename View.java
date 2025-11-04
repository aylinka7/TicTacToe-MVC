import javax.swing.*;
import java.awt.*;

public class View extends JFrame {
    private JButton[][] buttons = new JButton[Model.SIZE][Model.SIZE];
    private ImageIcon iconX;
    private ImageIcon iconO;

    public View() {
        setTitle("TicTacToe");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(Model.SIZE, Model.SIZE));

        iconX = new ImageIcon(getClass().getResource("/images/cross_new.png"));
        iconO = new ImageIcon(getClass().getResource("/images/not_new.png"));

        iconX = new ImageIcon(iconX.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH));
        iconO = new ImageIcon(iconO.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH));

        for (int r = 0; r < Model.SIZE; r++) {
            for (int c = 0; c < Model.SIZE; c++) {
                JButton btn = new JButton();
                btn.setFont(new Font("Arial", Font.BOLD, 60));
                btn.setFocusPainted(false);
                btn.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
                buttons[r][c] = btn;
                add(btn);
            }
        }
    }

    public JButton getButton(int row, int col) {
        return buttons[row][col];
    }

    public void updateButton(int row, int col, int player) {
        if (player == 1) buttons[row][col].setIcon(iconX);
        else if (player == 2) buttons[row][col].setIcon(iconO);
        else buttons[row][col].setIcon(null);
    }

    public void resetButtons() {
        for (int r = 0; r < Model.SIZE; r++)
            for (int c = 0; c < Model.SIZE; c++)
                buttons[r][c].setIcon(null);
    }
}
