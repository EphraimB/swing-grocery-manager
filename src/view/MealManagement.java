package view;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 *
 * MealManagement.java
 *
 * Author: Ephraim Becker
 *
 * Buttons to manage the meals
 */
public class MealManagement extends JPanel {

    // Class fields
    IconButton addMealButton, removeMealButton, editMealButton;

    public MealManagement() {
        // Add a button for adding a meal
        addMealButton = new IconButton("../img/add.png");

        add(addMealButton);

        // Add a button for updating a meal with it disabled initially
        editMealButton = new IconButton("../img/edit.png");

        editMealButton.setEnabled(false);
        add(editMealButton);

        // Add a button for removing a meal with it disabled initially
        removeMealButton = new IconButton("../img/remove.png");
        removeMealButton.setEnabled(false);
        add(removeMealButton);
    }

    // Expose the buttons
    public JButton getAddMealButton() {
        return addMealButton;
    }

    public JButton getRemoveMealButton() {
        return removeMealButton;
    }

    public JButton getEditMealButton() {
        return editMealButton;
    }
}
