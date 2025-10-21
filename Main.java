package com;

import com.controller.TurneroController;
import com.model.TurneroModel;
import com.view.TurneroView;

import javax.swing.*;

/**
 * Clase principal: inicializa MVC.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TurneroModel modelo = new TurneroModel();
            TurneroView vista = new TurneroView();
            new TurneroController(modelo, vista);
            vista.setVisible(true);
        });
    }
}
