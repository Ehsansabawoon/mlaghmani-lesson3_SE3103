package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;
import javax.swing.JTextField;

import model.GameaState;
import model.NumberGuessGame;

public class NumberEnterListener implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent e) {
        JTextField numberField = (JTextField) e.getSource();
        var str = numberField.getText();
        int guess;
        try{
            guess = Integer.parseInt(str);
            if (guess < 0 || guess > NumberGuessGame.MAX_KEY){
                JOptionPane.showMessageDialog(App.win,
                "Out of Range: valid range is 0 ~ " + NumberGuessGame.MAX_KEY);
                return;
            }
        } catch ( NumberFormatException exception){
            JOptionPane.showMessageDialog(App.win, "Enter Intger Only");
            return;
        }

        App.game.play(guess);

        if (guess == App.game.getKey()){
            App.game.setState(GameaState.OVER);
        }
        numberField.setText("");
        App.win.updateWindow();
    }
    
}
