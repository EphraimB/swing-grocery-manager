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

    IconButton addRecipeButton, removeRecipeButton, editRecipeButton;

    public RecipeManagement() {
        // Add a button for adding a recipe
        addRecipeButton = new IconButton("../img/add.png");

        add(addRecipeButton);

        // Add a button for updating a recipe
        editRecipeButton = new IconButton("../img/edit.png");
        editRecipeButton.setEnabled(false);
        add(editRecipeButton);

        // Add a button for removing a recipe
        removeRecipeButton = new IconButton("../img/remove.png");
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
