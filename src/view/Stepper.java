package view;

import javax.swing.JPanel;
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

    private String recipes = "Recipes";

    public Stepper() {
        // Initialize the panels
        SplitPane splitPane = new SplitPane(this);
        MealsPanel mealsPanel = new MealsPanel();

        // Adds a recipes tab with the master-detail split view displaying the recipes and its ingredients
        addTab(recipes, splitPane);

        // Adds a meals tab with a list
        addTab("Meals", mealsPanel);

        // Adds a meal plan tab which contains a JTable
        addTab("Meal Plan", new JPanel());
    }

    public void setRecipeBadge(int recipeCount) {
        if (recipeCount > 0) {
            recipes = "Recipes (" + recipeCount + ")";
        } else {
            recipes = "Recipes";
        }

        setTitleAt(0, recipes);
    }
}
