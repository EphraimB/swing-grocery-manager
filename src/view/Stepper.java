package view;

import javax.swing.JTabbedPane;

/**
 *
 * Stepper.java
 *
 * Author: Ephraim Becker
 *
 * The tabs
 */
public class Stepper extends JTabbedPane {

    public Stepper() {
        // Adds a recipes tab with the recipes panel
        addTab("Recipes", new RecipePanel());
    }
}
