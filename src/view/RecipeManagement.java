package view;

import javax.swing.JButton;
import javax.swing.JPanel;

public class RecipeManagement extends JPanel {

    JButton addRecipeButton, removeRecipeButton;

    public RecipeManagement() {
        // Add a button for adding a recipe
        addRecipeButton = new JButton("+");
        add(addRecipeButton);

        // Add a button for removing a recipe
        removeRecipeButton = new JButton("-");
        removeRecipeButton.setEnabled(false);
        add(removeRecipeButton);
    }

    public JButton getAddRecipeButton() {
        return addRecipeButton;
    }

    public JButton getRemoveRecipeButton() {
        return removeRecipeButton;
    }
}
