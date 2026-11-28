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
        // Initialize the panels
        SplitPane splitPane = new SplitPane();
        MealsPanel mealsPanel = new MealsPanel();

        // Adds a recipes tab with the master-detail split view displaying the recipes and its ingredients
        addTab("Recipes", splitPane);

        // Adds a meals tab
        addTab("Meals", mealsPanel);
    }
}
