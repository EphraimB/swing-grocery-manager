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
        SplitPane splitPane = new SplitPane();

        // Adds a recipes tab with the master-detail split view displaying the recipes and its ingredients
        addTab("Recipes", splitPane);
    }
}
