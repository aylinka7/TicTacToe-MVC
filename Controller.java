import javax.swing.*;
import java.awt.event.*;

public class Controller {
    private Model model;
    private View view;

    public Controller() {
        model = new Model();
        view = new View();
        view.setVisible(true);

        for (int r = 0; r < Model.SIZE; r++) {
            for (int c = 0; c < Model.SIZE; c++) {
                final int row = r;
                final int col = c;
                view.getButton(r, c).addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (model.playerMove(row * Model.SIZE + col)) {
                            view.updateButton(row, col, 1);
                            checkGame();
                            if (model.computerMove()) {
                                updateView();
                                checkGame();
                            }
                        }
                    }
                });
            }
        }
    }

    private void updateView() {
        for (int r = 0; r < Model.SIZE; r++)
            for (int c = 0; c < Model.SIZE; c++)
                view.updateButton(r, c, model.getCell(r, c));
    }

    private void checkGame() {
        int winner = model.checkWinner();
        if (winner != 0) {
            if (winner == 1) JOptionPane.showMessageDialog(view, "Вы выиграли!");
            else if (winner == 2) JOptionPane.showMessageDialog(view, "Компьютер выиграл!");
            else JOptionPane.showMessageDialog(view, "Ничья!");
            model.reset();
            view.resetButtons();
        }
    }

    public static void main(String[] args) {
        new Controller();
    }
}
