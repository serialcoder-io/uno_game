package views;

import javax.swing.*;
import java.awt.event.ActionListener;

public class SimpleView extends JFrame {

    private final JButton button;
    private final JLabel label;

    public SimpleView() {
        button = new JButton("Clique-moi !");
        label = new JLabel("Pas encore cliqué");

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(300, 150);
        this.setLayout(new java.awt.FlowLayout());

        this.add(button);
        this.add(label);
    }

    // méthode pour que le controller écoute le bouton
    public void addButtonListener(ActionListener listener) {
        button.addActionListener(listener);
    }

    // méthode pour mettre à jour le label
    public void setLabelText(String text) {
        label.setText(text);
    }
}