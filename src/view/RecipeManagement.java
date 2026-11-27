package view;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 *
 * RecipeManagement.java
 *
 * Author: Ephraim Becker
 *
 * Buttons to manage the recipes
 */
public class RecipeManagement extends JPanel {

    JButton addRecipeButton, removeRecipeButton, editRecipeButton;

    public RecipeManagement() {
        // Add a button for adding a recipe
        addRecipeButton = new JButton("+");
        add(addRecipeButton);

        // Add a button for updating a recipe
        editRecipeButton = new JButton("|");
        editRecipeButton.setEnabled(false);
        add(editRecipeButton);

        // Add a button for removing a recipe
        removeRecipeButton = new JButton("-");
        removeRecipeButton.setEnabled(false);
        add(removeRecipeButton);
    }

    // Expose the buttons
    public JButton getAddRecipeButton() {
        return addRecipeButton;
    }

    public JButton getRemoveRecipeButton() {
        return removeRecipeButton;
    }

    public JButton getEditRecipeButton() {
        return editRecipeButton;
    }
}
