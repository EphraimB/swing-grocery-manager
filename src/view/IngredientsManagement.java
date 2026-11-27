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

    JButton addIngredientsButton, removeIngredientsButton;

    public IngredientsManagement() {
        // Add a button for adding a recipe
        addIngredientsButton = new JButton("+");
        add(addIngredientsButton);

        // Add a button for removing a recipe
        removeIngredientsButton = new JButton("-");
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
