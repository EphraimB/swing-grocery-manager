package view;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 *
 * IngredientsManagement.java
 *
 * Author: Ephraim Becker
 *
 * Buttons to manage the ingredients
 */
public class IngredientsManagement extends JPanel {

    // Class fields
    IconButton addIngredientsButton, removeIngredientsButton;

    public IngredientsManagement() {
        // Add a button for adding a recipe
        addIngredientsButton = new IconButton("../img/add.png");
        add(addIngredientsButton);

        // Add a button for removing a recipe
        removeIngredientsButton = new IconButton("../img/remove.png");
        removeIngredientsButton.setEnabled(false);
        add(removeIngredientsButton);
    }

    // Expose the buttons
    public JButton getAddIngredientsButton() {
        return addIngredientsButton;
    }

    public JButton getRemoveIngredientsButton() {
        return removeIngredientsButton;
    }
}
