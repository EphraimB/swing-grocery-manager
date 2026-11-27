package view;

import java.awt.BorderLayout;
import java.util.ArrayList;

import javax.swing.JFrame;

import controller.RecipeController;
import model.RecipeListModel;

/**
 *
 * Frame.java
 *
 * Author: Ephraim Becker
 *
 * The JFrame window
 */
public class Frame extends JFrame {

    public Frame() {
        // Sets the window title
        super("Grocery manager");

        // Adds the header
        Header header = new Header();
        add(header, BorderLayout.NORTH);

        // Adds the stepper
        Stepper stepper = new Stepper();
        add(stepper);

        // Program exits on close
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Sets window size to fit the content
        pack();

        // Centers the window
        setLocationRelativeTo(null);
    }
}
