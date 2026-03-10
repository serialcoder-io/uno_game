package controllers;

import views.SimpleView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleController {

    private final SimpleView view;

    public SimpleController(SimpleView view) {
        this.view = view;

        // on attaches le listener
        this.view.addButtonListener(new ButtonClickListener());
    }

    // listener interne
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // ici, on pourrait appeler le model
            // mais pour l'exemple, on change juste le label
            view.setLabelText("Bouton cliqué !");
        }
    }
}