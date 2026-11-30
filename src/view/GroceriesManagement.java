package view;

import javax.swing.JButton;
import javax.swing.JPanel;

public class GroceriesManagement extends JPanel {

    IconButton addGroceriesButton, removeGroceriesButton;

    public GroceriesManagement() {
        // Add a button for adding a recipe
        addGroceriesButton = new IconButton("../img/add.png");
        add(addGroceriesButton);

        // Add a button for removing a recipe
        removeGroceriesButton = new IconButton("../img/remove.png");
        removeGroceriesButton.setEnabled(false);
        add(removeGroceriesButton);
    }

    // Expose the JButtons
    public JButton getAddGroceriesButton() {
        return addGroceriesButton;
    }

    public JButton getRemoveGroceriesButton() {
        return removeGroceriesButton;
    }
}
